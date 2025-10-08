package com.tencent.mm.plugin.magicbrush.fs;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.k5;
import com.tencent.mm.plugin.appbrand.appstorage.FileStructStat;
import com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing;
import com.tencent.mm.plugin.appbrand.appstorage.g1;
import com.tencent.mm.plugin.appbrand.appstorage.g2;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.appstorage.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class d extends x0 implements IWxaFileSystemWithModularizing {

    /* renamed from: d */
    public final String f139227d;

    /* renamed from: e */
    public final b[] f139228e = {null};

    /* renamed from: f */
    public final Map f139229f = new HashMap();

    public d(String str, String pkgPath) {
        this.f139227d = str;
        s sVar = (s) c();
        sVar.getClass();
        kotlin.jvm.internal.o.g(pkgPath, "pkgPath");
        if (sVar.f139266d) {
            return;
        }
        sVar.c(new q(sVar, pkgPath));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) {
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
        s sVar = (s) c();
        sVar.getClass();
        List<String> listEmptyList = (List) sVar.b(new p(sVar));
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        for (String str2 : listEmptyList) {
            if (str2 == null) {
                str2 = "";
            }
            if (str2.startsWith(strB)) {
                return i1.OK;
            }
        }
        return i1VarB;
    }

    public final i1 b(String str) {
        return !(((s) c()).a(str) != null) ? i1.RET_NOT_EXISTS : i1.OK;
    }

    public final b c() {
        b[] bVarArr = this.f139228e;
        if (bVarArr[0] == null) {
            synchronized (bVarArr) {
                b[] bVarArr2 = this.f139228e;
                if (bVarArr2[0] == null) {
                    bVarArr2[0] = new s(this.f139227d);
                }
            }
        }
        return this.f139228e[0];
    }

    public final void d(String str) {
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (str.contains("\\") || str.trim().isEmpty()) {
            m2.e("MicroMsg.MBPkgFileSystemWithModularizingNewImpl", "updateDirAccessTimeRecord: path = [%s] is illegal", str);
            return;
        }
        while (!str.equals("")) {
            if (str.endsWith("/")) {
                m2.e("MicroMsg.MBPkgFileSystemWithModularizingNewImpl", "updateDirAccessTimeRecord: path = [%s] is illegal", str);
                return;
            }
            str = str.substring(0, str.lastIndexOf("/"));
            boolean zEquals = str.equals("");
            Map map = this.f139229f;
            if (zEquals) {
                ((HashMap) map).put("/", Long.valueOf(System.currentTimeMillis() / 1000));
            } else {
                ((HashMap) map).put(str.concat("/"), Long.valueOf(System.currentTimeMillis() / 1000));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public r6 getAbsoluteFile(String str, boolean z16) {
        if (!z16) {
            if (isdir(str) == i1.OK) {
                return null;
            }
        }
        a aVarA = ((s) c()).a(k1.b(str, true));
        if (aVarA == null) {
            return null;
        }
        String strA = k5.a(aVarA.f139214a, aVarA.f139216c);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new r6(strA);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 isdir(String str) {
        return readDir(str, new zc1.e0());
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public WxaPkg$Info openReadPartialInfo(String str) {
        a aVarA = ((s) c()).a(k1.b(str, true));
        if (aVarA != null) {
            return new WxaPkg$Info(aVarA.f139215b, aVarA.f139216c, aVarA.f139217d, aVarA.f139218e);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readDir(String str, zc1.e0 e0Var) {
        i1 i1VarB = b(str);
        i1 i1Var = i1.OK;
        if (i1VarB == i1Var) {
            return i1.ERR_IS_FILE;
        }
        String strB = k1.b(str, true);
        s sVar = (s) c();
        sVar.getClass();
        List<String> list = (List) sVar.b(new p(sVar));
        i1 i1Var2 = i1.RET_NOT_EXISTS;
        if (list == null) {
            return i1Var2;
        }
        String strQuote = Pattern.quote(strB);
        for (String str2 : list) {
            if ((str2 == null ? "" : str2).startsWith(strB)) {
                String strReplaceFirst = str2.replaceFirst(strQuote, "");
                if (strReplaceFirst.split("/").length <= 1) {
                    g1 g1Var = new g1();
                    g1Var.f71785a = strReplaceFirst;
                    e0Var.f443487a = e0Var.f443487a == null ? new LinkedList() : (List) e0Var.f443487a;
                    ((List) e0Var.f443487a).add(g1Var);
                }
            }
        }
        return e0Var.f443487a == null ? i1Var2 : i1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) throws Throwable {
        long jAvailable;
        ByteBuffer byteBufferAllocateDirect;
        boolean z16 = true;
        String strB = k1.b(str, true);
        a aVarA = ((s) c()).a(strB);
        InputStream inputStreamC = aVarA != null ? aVarA.f139214a.c(aVarA.f139216c) : null;
        if (inputStreamC == null) {
            return i1.RET_NOT_EXISTS;
        }
        if (j17 == Database.DictDefaultMatchValue) {
            try {
                jAvailable = inputStreamC.available() - j16;
            } catch (Exception e16) {
                e = e16;
                m2.n("MicroMsg.MBPkgFileSystemWithModularizingNewImpl", e, "readFile", new Object[0]);
                x8.v1(inputStreamC);
                return i1.ERR_OP_FAIL;
            } catch (Throwable th6) {
                th = th6;
                x8.v1(inputStreamC);
                throw th;
            }
        } else {
            jAvailable = j17;
        }
        i1 i1VarA = a(j16, jAvailable, inputStreamC.available());
        i1 i1Var = i1.OK;
        if (i1VarA != i1Var) {
            x8.v1(inputStreamC);
            return i1VarA;
        }
        if (j16 != 0 || jAvailable != inputStreamC.available()) {
            z16 = false;
        }
        if (z16 && (inputStreamC instanceof ue.a)) {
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
        try {
            try {
                d(strB);
                x8.v1(inputStreamC);
                return i1Var;
            } catch (Throwable th7) {
                th = th7;
                x8.v1(inputStreamC);
                throw th;
            }
        } catch (Exception e17) {
            e = e17;
            m2.n("MicroMsg.MBPkgFileSystemWithModularizingNewImpl", e, "readFile", new Object[0]);
            x8.v1(inputStreamC);
            return i1.ERR_OP_FAIL;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readZipEntry(String str, zc1.e0 e0Var, String str2, long j16, long j17) {
        return k1.e(getAbsoluteFile(str, false).o(), e0Var, str2, j16, j17);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        b[] bVarArr = this.f139228e;
        if (bVarArr[0] == null) {
            synchronized (bVarArr) {
                if (this.f139228e[0] == null) {
                    return;
                }
            }
        }
        s sVar = (s) this.f139228e[0];
        m2.j("MicroMsg.MagicBrushPkgMergeDirReader", "close, customName:" + sVar.f139263a + ", hash:" + sVar.hashCode(), null);
        sVar.c(new m(sVar));
        sVar.f139266d = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) {
        boolean z16 = true;
        String strB = k1.b(str, true);
        a aVarA = ((s) c()).a(strB);
        i1 i1Var = i1.OK;
        if (aVarA != null) {
            aVarA.f139214a.t().fillAnother(fileStructStat);
            fileStructStat.st_size = aVarA.f139218e;
            return i1Var;
        }
        if (!strB.endsWith("/")) {
            strB = strB.concat("/");
        }
        if (!strB.startsWith("/")) {
            strB = "/".concat(strB);
        }
        i1 i1VarB = b(strB);
        i1 i1Var2 = i1.RET_NOT_EXISTS;
        if (i1VarB == i1Var2) {
            String strB2 = k1.b(strB, true);
            s sVar = (s) c();
            sVar.getClass();
            if (strB2 != null && strB2.length() != 0) {
                z16 = false;
            }
            h8 h8Var = z16 ? null : (h8) sVar.b(new n(sVar, strB2));
            if (h8Var != null) {
                h8Var.t().fillAnother(fileStructStat);
                fileStructStat.makeItIsDir();
                fileStructStat.st_size = 0L;
                Long l16 = (Long) ((HashMap) this.f139229f).get(strB2);
                if (l16 == null) {
                    return i1Var;
                }
                fileStructStat.st_atime = l16.longValue();
                return i1Var;
            }
        }
        return i1Var2;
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
            m2.e("MicroMsg.MBPkgFileSystemWithModularizingNewImpl", "statDir: path = [%s] is illegal", str);
            return i1.ERR_PERMISSION_DENIED;
        }
        s sVar = (s) c();
        sVar.getClass();
        for (String str2 : (List) sVar.b(new p(sVar))) {
            if (str2 != null && str2.startsWith(str)) {
                g2 g2Var = new g2(str2);
                String strName = stat(str2, g2Var).name();
                if (strName.equals("OK")) {
                    list.add(g2Var);
                } else {
                    m2.s("MicroMsg.MBPkgFileSystemWithModularizingNewImpl", "statDir: stat [%s] fail:[%s]", str2, strName);
                }
            }
        }
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, zc1.e0 e0Var) {
        String strB = k1.b(str, true);
        a aVarA = ((s) c()).a(strB);
        InputStream inputStreamC = aVarA != null ? aVarA.f139214a.c(aVarA.f139216c) : null;
        try {
            if (inputStreamC == null) {
                return i1.RET_NOT_EXISTS;
            }
            try {
                int iAvailable = inputStreamC.available();
                x8.v1(inputStreamC);
                return readFile(strB, 0L, iAvailable, e0Var);
            } catch (IOException e16) {
                m2.n("MicroMsg.MBPkgFileSystemWithModularizingNewImpl", e16, "readFile", new Object[0]);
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
