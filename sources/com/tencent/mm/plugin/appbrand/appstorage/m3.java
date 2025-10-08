package com.tencent.mm.plugin.appbrand.appstorage;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.k5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class m3 extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public final h8 f71871d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f71872e = new HashMap();

    public m3(h8 h8Var) {
        this.f71871d = h8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) throws Throwable {
        i1 i1VarB = b(str);
        i1 i1Var = i1.RET_NOT_EXISTS;
        if (i1VarB != i1Var) {
            return i1VarB;
        }
        if (str.length() == 0) {
            return i1Var;
        }
        String strB = k1.b(str, true);
        if (!strB.substring(strB.length() - 1).equals("/")) {
            strB = strB.concat("/");
        }
        Iterator it = this.f71871d.j().iterator();
        while (it.hasNext()) {
            if (((WxaPkg$Info) it.next()).f71029e.startsWith(strB)) {
                return i1.OK;
            }
        }
        return i1VarB;
    }

    public final i1 b(String str) throws Throwable {
        InputStream inputStreamC = this.f71871d.c(str);
        if (inputStreamC == null) {
            return i1.RET_NOT_EXISTS;
        }
        x8.v1(inputStreamC);
        return i1.OK;
    }

    public final void c(String str) {
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (str.contains("\\") || str.trim().isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgFileSystem", "updateDirAccessTimeRecord: path = [%s] is illegal", str);
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (!str.equals("")) {
                if (str.endsWith("/")) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgFileSystem", "updateDirAccessTimeRecord: file = [%s] is illegal", str);
                    break;
                }
                str = str.substring(0, str.lastIndexOf("/"));
                if (str.equals("")) {
                    arrayList.add("/");
                } else {
                    arrayList.add(str.concat("/"));
                }
            } else {
                break;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            ((HashMap) this.f71872e).put(str2, Long.valueOf(System.currentTimeMillis() / 1000));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public r6 getAbsoluteFile(String str, boolean z16) {
        if (!z16) {
            if (isdir(str) == i1.OK) {
                return null;
            }
        }
        String strA = k5.a(this.f71871d, str);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new r6(strA);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
        this.f71871d.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 isdir(String str) {
        return readDir(str, new zc1.e0());
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readDir(String str, zc1.e0 e0Var) throws Throwable {
        i1 i1VarB = b(str);
        i1 i1Var = i1.OK;
        if (i1VarB == i1Var) {
            return i1.ERR_IS_FILE;
        }
        String strB = k1.b(str, true);
        List<WxaPkg$Info> listJ = this.f71871d.j();
        String strQuote = Pattern.quote(strB);
        for (WxaPkg$Info wxaPkg$Info : listJ) {
            if (wxaPkg$Info.f71029e.startsWith(strB)) {
                String strReplaceFirst = wxaPkg$Info.f71029e.replaceFirst(strQuote, "");
                if (strReplaceFirst.split("/").length <= 1) {
                    g1 g1Var = new g1();
                    g1Var.f71785a = strReplaceFirst;
                    e0Var.f443487a = e0Var.f443487a == null ? new LinkedList() : (List) e0Var.f443487a;
                    ((List) e0Var.f443487a).add(g1Var);
                }
            }
        }
        return e0Var.f443487a == null ? i1.RET_NOT_EXISTS : i1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) throws Throwable {
        long jAvailable;
        ByteBuffer byteBufferAllocateDirect;
        InputStream inputStreamC = this.f71871d.c(str);
        if (inputStreamC == null) {
            return i1.RET_NOT_EXISTS;
        }
        try {
            if (j17 == Database.DictDefaultMatchValue) {
                try {
                    jAvailable = inputStreamC.available() - j16;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaPkgFileSystem", e16, "readFile", new Object[0]);
                    x8.v1(inputStreamC);
                    return i1.ERR_OP_FAIL;
                }
            } else {
                jAvailable = j17;
            }
            i1 i1VarA = a(j16, jAvailable, inputStreamC.available());
            i1 i1Var = i1.OK;
            if (i1VarA != i1Var) {
                return i1VarA;
            }
            if ((j16 == 0 && jAvailable == ((long) inputStreamC.available())) && (inputStreamC instanceof ue.a)) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(inputStreamC.available());
                byteBufferAllocateDirect.put(((ue.a) inputStreamC).f372511d);
            } else {
                byte[] bArrC = zc1.h.c(inputStreamC, j16, jAvailable);
                ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(bArrC.length);
                byteBufferAllocateDirect2.put(ByteBuffer.wrap(bArrC));
                byteBufferAllocateDirect = byteBufferAllocateDirect2;
            }
            byteBufferAllocateDirect.rewind();
            e0Var.f443487a = byteBufferAllocateDirect;
            c(str);
            return i1Var;
        } finally {
            x8.v1(inputStreamC);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        this.f71871d.close();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) throws Throwable {
        h8 h8Var = this.f71871d;
        InputStream inputStreamC = h8Var.c(str);
        i1 i1Var = i1.OK;
        if (inputStreamC != null) {
            h8Var.t().fillAnother(fileStructStat);
            try {
                fileStructStat.st_size = inputStreamC.available();
                x8.v1(inputStreamC);
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgFileSystem", "stat(), %s stream.available fail", str);
            }
            return i1Var;
        }
        if (!str.endsWith("/")) {
            str = str.concat("/");
        }
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        i1 i1VarB = b(str);
        i1 i1Var2 = i1.RET_NOT_EXISTS;
        if (i1VarB != i1Var2 || access(str) != i1Var) {
            return i1Var2;
        }
        h8Var.t().fillAnother(fileStructStat);
        fileStructStat.makeItIsDir();
        fileStructStat.st_size = 0L;
        Long l16 = (Long) ((HashMap) this.f71872e).get(str);
        if (l16 == null) {
            return i1Var;
        }
        fileStructStat.st_atime = l16.longValue();
        return i1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 statDir(String str, List list) {
        if (!str.endsWith("/")) {
            str = str.concat("/");
        }
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (str.contains("\\") || str.trim().isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgFileSystem", "statDir: path = [%s] is illegal", str);
            return i1.ERR_PERMISSION_DENIED;
        }
        h8 h8Var = this.f71871d;
        h8Var.getClass();
        for (String str2 : new LinkedList(h8Var.f71183h.keySet())) {
            if (str2.startsWith(str)) {
                g2 g2Var = new g2(str2);
                String strName = stat(str2, g2Var).name();
                if (strName.equals("OK")) {
                    list.add(g2Var);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WxaPkgFileSystem", "statDir: stat [%s] fail:[%s]", str2, strName);
                }
            }
        }
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, zc1.e0 e0Var) throws Throwable {
        InputStream inputStreamC = this.f71871d.c(str);
        if (inputStreamC == null) {
            return i1.RET_NOT_EXISTS;
        }
        try {
            try {
                int iAvailable = inputStreamC.available();
                x8.v1(inputStreamC);
                return readFile(str, 0L, iAvailable, e0Var);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaPkgFileSystem", e16, "readFile", new Object[0]);
                i1 i1Var = i1.ERR_OP_FAIL;
                x8.v1(inputStreamC);
                return i1Var;
            }
        } catch (Throwable th6) {
            x8.v1(inputStreamC);
            throw th6;
        }
    }
}
