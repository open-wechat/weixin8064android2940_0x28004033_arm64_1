package com.tencent.mm.plugin.appbrand.appcache;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.FileStructStat;
import com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing;
import com.tencent.wcdb.core.Database;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class o8 extends com.tencent.mm.plugin.appbrand.appstorage.x0 implements IWxaFileSystemWithModularizing {

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f71310d;

    /* renamed from: e, reason: collision with root package name */
    public final a4[] f71311e = {null};

    /* renamed from: f, reason: collision with root package name */
    public final Map f71312f = new HashMap();

    public o8(AppBrandRuntime appBrandRuntime) {
        this.f71310d = appBrandRuntime;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        try {
            b().k(str);
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.plugin.appbrand.appstorage.i1 access(String str) {
        boolean zD = b().d(str);
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.RET_NOT_EXISTS;
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var2 = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var3 = !zD ? i1Var : i1Var2;
        if (i1Var3 == i1Var) {
            if (str.length() == 0) {
                return i1Var;
            }
            String strB = com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true);
            if (!strB.substring(strB.length() - 1).equals("/")) {
                strB = strB.concat("/");
            }
            List<String> listE = b().e();
            if (listE == null) {
                listE = Collections.emptyList();
            }
            Iterator<String> it = listE.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    next = "";
                }
                if (next.startsWith(strB)) {
                    return i1Var2;
                }
            }
        }
        return i1Var3;
    }

    public final a4 b() {
        a4[] a4VarArr = this.f71311e;
        a4 a4Var = a4VarArr[0];
        if (a4Var == null || z3.f71687a == a4Var) {
            synchronized (a4VarArr) {
                a4[] a4VarArr2 = this.f71311e;
                a4 a4Var2 = a4VarArr2[0];
                if (a4Var2 == null || z3.f71687a == a4Var2) {
                    a4VarArr2[0] = u9.o(this.f71310d, false);
                }
            }
        }
        return this.f71311e[0];
    }

    public final void c(String str) {
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (str.contains("\\") || str.trim().isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.WxaPkgFileSystemWithModularizingNewImpl", "updateDirAccessTimeRecord: path = [%s] is illegal", str);
            return;
        }
        while (!str.equals("")) {
            if (str.endsWith("/")) {
                com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.WxaPkgFileSystemWithModularizingNewImpl", "updateDirAccessTimeRecord: path = [%s] is illegal", str);
                return;
            }
            str = str.substring(0, str.lastIndexOf("/"));
            boolean zEquals = str.equals("");
            Map map = this.f71312f;
            if (zEquals) {
                ((HashMap) map).put("/", Long.valueOf(System.currentTimeMillis() / 1000));
            } else {
                ((HashMap) map).put(str.concat("/"), Long.valueOf(System.currentTimeMillis() / 1000));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.vfs.r6 getAbsoluteFile(String str, boolean z16) {
        if (!z16) {
            if (isdir(str) == com.tencent.mm.plugin.appbrand.appstorage.i1.OK) {
                return null;
            }
        }
        x3 x3VarOpenReadPartialInfo = b().openReadPartialInfo(str);
        if (x3VarOpenReadPartialInfo == null) {
            return null;
        }
        String strA = k5.a(x3VarOpenReadPartialInfo.f71639d, x3VarOpenReadPartialInfo.f71641f);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new com.tencent.mm.vfs.r6(strA);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.plugin.appbrand.appstorage.i1 isdir(String str) {
        return readDir(str, new zc1.e0());
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public WxaPkg$Info openReadPartialInfo(String str) {
        x3 x3VarOpenReadPartialInfo = b().openReadPartialInfo(str);
        if (x3VarOpenReadPartialInfo != null) {
            return new WxaPkg$Info(x3VarOpenReadPartialInfo.f71640e, x3VarOpenReadPartialInfo.f71641f, x3VarOpenReadPartialInfo.f71642g, x3VarOpenReadPartialInfo.f71643h);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.plugin.appbrand.appstorage.i1 readDir(String str, zc1.e0 e0Var) {
        boolean zD = b().d(str);
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.RET_NOT_EXISTS;
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var2 = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
        if ((!zD ? i1Var : i1Var2) == i1Var2) {
            return com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_IS_FILE;
        }
        String strB = com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true);
        List<String> listE = b().e();
        if (listE == null) {
            return i1Var;
        }
        String strQuote = Pattern.quote(strB);
        Iterator<String> it = listE.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if ((next == null ? "" : next).startsWith(strB)) {
                String strReplaceFirst = next.replaceFirst(strQuote, "");
                if (strReplaceFirst.split("/").length <= 1) {
                    com.tencent.mm.plugin.appbrand.appstorage.g1 g1Var = new com.tencent.mm.plugin.appbrand.appstorage.g1();
                    g1Var.f71785a = strReplaceFirst;
                    e0Var.f443487a = e0Var.f443487a == null ? new LinkedList() : (List) e0Var.f443487a;
                    ((List) e0Var.f443487a).add(g1Var);
                }
            }
        }
        return e0Var.f443487a == null ? i1Var : i1Var2;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public com.tencent.mm.plugin.appbrand.appstorage.i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) {
        long jAvailable;
        ByteBuffer byteBufferAllocateDirect;
        InputStream inputStreamI = b().i(str);
        if (inputStreamI == null) {
            return com.tencent.mm.plugin.appbrand.appstorage.i1.RET_NOT_EXISTS;
        }
        try {
            if (j17 == Database.DictDefaultMatchValue) {
                try {
                    jAvailable = inputStreamI.available() - j16;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("Luggage.WXA.WxaPkgFileSystemWithModularizingNewImpl", e16, "readFile", new Object[0]);
                    com.tencent.mm.sdk.platformtools.x8.v1(inputStreamI);
                    return com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_OP_FAIL;
                }
            } else {
                jAvailable = j17;
            }
            com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarA = a(j16, jAvailable, inputStreamI.available());
            com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
            if (i1VarA != i1Var) {
                return i1VarA;
            }
            if ((j16 == 0 && jAvailable == ((long) inputStreamI.available())) && (inputStreamI instanceof ue.a)) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(inputStreamI.available());
                byteBufferAllocateDirect.put(((ue.a) inputStreamI).f372511d);
            } else {
                byte[] bArrC = zc1.h.c(inputStreamI, j16, jAvailable);
                ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(bArrC.length);
                byteBufferAllocateDirect2.put(ByteBuffer.wrap(bArrC));
                byteBufferAllocateDirect = byteBufferAllocateDirect2;
            }
            byteBufferAllocateDirect.rewind();
            e0Var.f443487a = byteBufferAllocateDirect;
            c(str);
            return i1Var;
        } finally {
            com.tencent.mm.sdk.platformtools.x8.v1(inputStreamI);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.plugin.appbrand.appstorage.i1 readZipEntry(String str, zc1.e0 e0Var, String str2, long j16, long j17) {
        return com.tencent.mm.plugin.appbrand.appstorage.k1.e(getAbsoluteFile(str, false).o(), e0Var, str2, j16, j17);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        a4[] a4VarArr = this.f71311e;
        a4 a4Var = a4VarArr[0];
        if (a4Var == null || z3.f71687a == a4Var) {
            synchronized (a4VarArr) {
                a4 a4Var2 = this.f71311e[0];
                if (a4Var2 != null && z3.f71687a != a4Var2) {
                }
                return;
            }
        }
        this.f71311e[0].close();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.plugin.appbrand.appstorage.i1 stat(String str, FileStructStat fileStructStat) {
        h8 h8VarL;
        x3 x3VarOpenReadPartialInfo = b().openReadPartialInfo(str);
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
        if (x3VarOpenReadPartialInfo != null) {
            x3VarOpenReadPartialInfo.f71639d.t().fillAnother(fileStructStat);
            fileStructStat.st_size = x3VarOpenReadPartialInfo.f71643h;
            return i1Var;
        }
        if (!str.endsWith("/")) {
            str = str.concat("/");
        }
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        boolean zD = b().d(str);
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var2 = com.tencent.mm.plugin.appbrand.appstorage.i1.RET_NOT_EXISTS;
        if ((!zD ? i1Var2 : i1Var) != i1Var2 || (h8VarL = b().l(str)) == null) {
            return i1Var2;
        }
        h8VarL.t().fillAnother(fileStructStat);
        fileStructStat.makeItIsDir();
        fileStructStat.st_size = 0L;
        Long l16 = (Long) ((HashMap) this.f71312f).get(str);
        if (l16 == null) {
            return i1Var;
        }
        fileStructStat.st_atime = l16.longValue();
        return i1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.plugin.appbrand.appstorage.i1 statDir(String str, List list) {
        if (!str.endsWith("/")) {
            str = str.concat("/");
        }
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        if (str.contains("\\") || str.trim().isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.WxaPkgFileSystemWithModularizingNewImpl", "statDir: path = [%s] is illegal", str);
            return com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_PERMISSION_DENIED;
        }
        for (String str2 : b().e()) {
            if (str2 != null && str2.startsWith(str)) {
                com.tencent.mm.plugin.appbrand.appstorage.g2 g2Var = new com.tencent.mm.plugin.appbrand.appstorage.g2(str2);
                String strName = stat(str2, g2Var).name();
                if (strName.equals("OK")) {
                    list.add(g2Var);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("Luggage.WXA.WxaPkgFileSystemWithModularizingNewImpl", "statDir: stat [%s] fail:[%s]", str2, strName);
                }
            }
        }
        return com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public com.tencent.mm.plugin.appbrand.appstorage.i1 readFile(String str, zc1.e0 e0Var) {
        InputStream inputStreamI = b().i(str);
        if (inputStreamI == null) {
            return com.tencent.mm.plugin.appbrand.appstorage.i1.RET_NOT_EXISTS;
        }
        try {
            try {
                int iAvailable = inputStreamI.available();
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamI);
                return readFile(str, 0L, iAvailable, e0Var);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Luggage.WXA.WxaPkgFileSystemWithModularizingNewImpl", e16, "readFile", new Object[0]);
                com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_OP_FAIL;
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamI);
                return i1Var;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.x8.v1(inputStreamI);
            throw th6;
        }
    }
}
