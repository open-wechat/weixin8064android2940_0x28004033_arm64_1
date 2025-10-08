package com.tencent.mm.plugin.appbrand.appstorage;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class i3 extends x0 {

    /* renamed from: d */
    public final String f71817d;

    /* renamed from: e */
    public final String f71818e;

    /* renamed from: f */
    public volatile long f71819f = -1;

    /* renamed from: g */
    public w1 f71820g = null;

    /* renamed from: h */
    public final h3 f71821h = new w2(this);

    /* renamed from: i */
    public final h3 f71822i = new x2(this);

    /* renamed from: m */
    public final g3 f71823m = new y2(this);

    /* renamed from: n */
    public final g3 f71824n = new z2(this);

    /* renamed from: o */
    public final g3 f71825o = new b3(this);

    /* renamed from: p */
    public final g3 f71826p = new c3(this);

    /* renamed from: q */
    public final g3 f71827q = new d3(this);

    /* renamed from: r */
    public final g3 f71828r = new e3(this);

    /* renamed from: s */
    public final h3 f71829s = new f3(this);

    /* renamed from: t */
    public final g3 f71830t = new o2(this);

    /* renamed from: u */
    public final g3 f71831u = new q2(this);

    /* renamed from: v */
    public final g3 f71832v = new r2(this);

    /* renamed from: w */
    public final g3 f71833w = new s2(this);

    /* renamed from: x */
    public final g3 f71834x = new t2(this);

    /* renamed from: y */
    public final g3 f71835y = new v2(this);

    public i3(String str, String str2) {
        this.f71817d = str;
        this.f71818e = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageNonFlattenedFileSystem", "mRootPath:%s mPathPrefix:%s", str, str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.startsWith(this.f71818e);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) {
        return d(str, this.f71821h, false, new Object[0]);
    }

    public final r6 b() throws IOException {
        z7 z7VarA;
        com.tencent.mm.vfs.z2 z2VarO;
        String str = this.f71817d;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        r6 r6Var = new r6(str);
        if (r6Var.m() && r6Var.x()) {
            r6Var.l();
        }
        r6Var.H();
        try {
            z7VarA = z7.a(r6Var.t() + "/.nomedia");
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        } catch (Exception unused) {
        }
        if (!z2VarO.a()) {
            throw new FileNotFoundException("Cannot resolve path or URI: " + z7VarA);
        }
        com.tencent.mm.vfs.q2 q2Var = z2VarO.f199952a;
        String str3 = z2VarO.f199953b;
        if (!q2Var.B(str3)) {
            q2Var.c(str3, false).close();
        }
        return r6Var;
    }

    public final long c() {
        return k1.c(new r6(this.f71817d));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0
    public void cleanupDirectory() {
        r6 r6Var = new r6(this.f71817d);
        k1.f(r6Var);
        if (r6Var.m()) {
            r6Var.l();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 copyTo(String str, r6 r6Var, boolean z16) {
        return d(str, this.f71832v, false, r6Var, Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 createTempFileFrom(r6 r6Var, String str, boolean z16, zc1.e0 e0Var) {
        return i1.ERR_NOT_SUPPORTED;
    }

    public final i1 d(String str, g3 g3Var, boolean z16, Object... objArr) throws IOException {
        String str2;
        boolean z17;
        boolean zK0 = x8.K0(str);
        i1 i1Var = i1.ERR_PERMISSION_DENIED;
        if (zK0) {
            return i1Var;
        }
        String str3 = this.f71818e;
        if (str3.endsWith("/")) {
            str2 = str3;
        } else {
            str2 = str3 + "/";
        }
        if (str.equals(str3)) {
            str = str2;
        } else if (!str.startsWith(str2)) {
            return i1Var;
        }
        String strReplace = k1.h(str.replaceFirst(Pattern.quote(str3), "")).replace("\u0000", "");
        r6 r6VarB = b();
        if (r6VarB == null) {
            return i1.ERR_FS_NOT_MOUNTED;
        }
        String strA = wm5.c.a(r6VarB.o(), strReplace);
        if (x8.K0(strA)) {
            return i1Var;
        }
        r6 r6Var = new r6(strA);
        r6 r6VarB2 = b();
        boolean z18 = false;
        if (r6VarB2 != null) {
            r6 r6VarR = r6Var;
            while (true) {
                if (r6VarR == null) {
                    z17 = false;
                    break;
                }
                if (r6VarB2.equals(r6VarR)) {
                    z17 = true;
                    break;
                }
                r6VarR = r6VarR.r();
            }
            if (z17) {
                z18 = true;
            }
        }
        return !z18 ? i1Var : (z16 || r6Var.r().m()) ? g3Var.a(r6Var, objArr) : i1.ERR_PARENT_DIR_NOT_EXISTS;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public r6 getAbsoluteFile(String str, boolean z16) throws IOException {
        zc1.e0 e0Var = new zc1.e0();
        d(str, this.f71833w, false, e0Var);
        r6 r6Var = (r6) e0Var.f443487a;
        if (r6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "getAbsoluteFile with path(%s), get null file", str);
            return null;
        }
        if (!r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "getAbsoluteFile with path(%s), file not exists", str);
            return null;
        }
        if (!z16 && !r6Var.x()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "getAbsoluteFile with path(%s), not a file", str);
            return null;
        }
        if (!k1.a(r6Var)) {
            return r6Var;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "getAbsoluteFile with path(%s), symlink file", str);
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public List getSavedFileList() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public w1 getStorageSpaceStatistics() {
        return this.f71820g;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 getTempDirectory(zc1.e0 e0Var) {
        return i1.ERR_NOT_SUPPORTED;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() throws IOException {
        r6 r6VarB = b();
        if (r6VarB == null || !r6VarB.m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "Initialization Failed", null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 isdir(String str) {
        return d(str, this.f71822i, false, new Object[0]);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 mkdir(String str, boolean z16) {
        return d(str, this.f71823m, z16, Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readDir(String str, zc1.e0 e0Var) {
        return d(str, this.f71825o, false, e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, zc1.e0 e0Var) {
        return d(str, this.f71826p, false, e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public final InputStream readStream(String str) throws IOException {
        zc1.e0 e0Var = new zc1.e0();
        if (i1.OK == d(str, this.f71835y, false, e0Var)) {
            return (InputStream) e0Var.f443487a;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readZipEntry(String str, zc1.e0 e0Var, String str2, long j16, long j17) {
        return d(str, this.f71827q, false, e0Var, str2, Long.valueOf(j16), Long.valueOf(j17));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 resolvePath(String str) throws IOException {
        zc1.e0 e0Var = new zc1.e0();
        d(str, this.f71833w, false, e0Var);
        r6 r6Var = (r6) e0Var.f443487a;
        if (r6Var != null) {
            return r6Var;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "getAbsoluteFile with path(%s), get null file", str);
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 rmdir(String str, boolean z16) {
        return d(str, this.f71824n, z16, Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 saveFile(r6 r6Var, String str, zc1.e0 e0Var) {
        long jC;
        long jZ;
        long jC2;
        boolean zAccept = accept(str);
        i1 i1Var = i1.ERR_NOT_SUPPORTED;
        if (!zAccept) {
            return i1Var;
        }
        i1 i1Var2 = i1.ERR_OP_FAIL;
        if (r6Var != null && r6Var.m()) {
            if (TextUtils.isEmpty(str)) {
                return i1Var;
            }
            w1 w1Var = this.f71820g;
            try {
                if (w1Var != null) {
                    jC2 = ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var).c(this.f71817d, r6Var.o()) + r6Var.z();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageNonFlattenedFileSystem", "saveFile: WxaStorageSpaceStatisticsService getDirTotalSize=" + (jC2 - r6Var.z()), null);
                    if (jC2 == -1) {
                        jC = c();
                        jZ = r6Var.z();
                    }
                    if (this.f71819f > 0 || jC2 <= this.f71819f) {
                        i1 i1VarIsdir = isdir(str);
                        return (i1VarIsdir != i1.RET_NOT_EXISTS || i1VarIsdir == i1.ERR_IS_FILE) ? d(str, new u2(this, r6Var, e0Var, str), false, new Object[0]) : i1VarIsdir;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageNonFlattenedFileSystem", "saveFile exceed directory max size, MAX_SIZE[%d MB], TOTAL_SIZE[%d MB]", Long.valueOf(this.f71819f / 1048576), Long.valueOf(jC2 / 1048576));
                    return i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
                }
                jC = c();
                jZ = r6Var.z();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuggageNonFlattenedFileSystem", e16, "saveFile() error", new Object[0]);
            }
            jC2 = jC + jZ;
            if (this.f71819f > 0) {
            }
            i1 i1VarIsdir2 = isdir(str);
            if (i1VarIsdir2 != i1.RET_NOT_EXISTS) {
            }
        }
        return i1Var2;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) {
        return d(str, this.f71830t, false, fileStructStat);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 statDir(String str, List list) {
        return d(str, this.f71831u, false, list);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 unlink(String str) {
        return d(str, this.f71829s, false, new Object[0]);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 unzip(String str, r6 r6Var) {
        return d(str, this.f71834x, false, r6Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 writeFile(String str, InputStream inputStream, boolean z16) {
        return inputStream == null ? i1.ERR_OP_FAIL : d(str, this.f71828r, false, inputStream, Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) {
        return d(str, this.f71826p, false, e0Var, Long.valueOf(j16), Long.valueOf(j17));
    }
}
