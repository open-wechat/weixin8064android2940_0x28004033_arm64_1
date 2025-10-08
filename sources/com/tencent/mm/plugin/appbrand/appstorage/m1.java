package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.core.Database;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class m1 extends x0 {

    /* renamed from: e */
    public final String f71865e;

    /* renamed from: f */
    public final String f71866f;

    /* renamed from: g */
    public final LuggageLocalFileObjectManager f71867g;

    /* renamed from: d */
    public volatile boolean f71864d = false;

    /* renamed from: h */
    public w1 f71868h = null;

    /* renamed from: i */
    public volatile long f71869i = -1;

    public m1(String str, String str2, String str3) {
        String strO = new r6(z7.a(str)).o();
        this.f71865e = strO;
        this.f71866f = str3;
        this.f71867g = new LuggageLocalFileObjectManager(strO, str2, str3);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.startsWith(this.f71866f);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) {
        h2 h2VarE = this.f71867g.e(str);
        return (h2VarE == null || !w6.k(h2VarE.f71793e)) ? i1.RET_NOT_EXISTS : i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 allocTempFile(String str) {
        String str2 = this.f71865e;
        w6.v(str2);
        return new r6(str2 + "/" + str);
    }

    public void b() {
        w6.h(this.f71865e + "/dir.lock");
    }

    public void c() {
        w6.T(this.f71865e + "/dir.lock", new byte[1], 0, 1);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 createTempFileFrom(r6 r6Var, String str, boolean z16, zc1.e0 e0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Luggage.FlattenFileSystem", "createTempFileFrom src[%s] suffix[%s] deleteSrc[%b] released[%b]", r6Var, str, Boolean.valueOf(z16), Boolean.valueOf(this.f71864d));
        if (this.f71864d) {
            return i1.ERR_FS_NOT_MOUNTED;
        }
        h2 h2VarC = this.f71867g.c(r6Var.o(), str, z16);
        if (h2VarC == null) {
            return i1.ERR_OP_FAIL;
        }
        w1 w1Var = this.f71868h;
        if (w1Var != null) {
            ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var).h(this.f71865e, h2VarC.f71793e, h2VarC.f71795g, "FlattenFileSystem#createTempFileFrom");
        }
        e0Var.f443487a = h2VarC.f71792d;
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public r6 getAbsoluteFile(String str, boolean z16) {
        return getAbsoluteFile(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public List getSavedFileList() {
        return this.f71867g.i();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public w1 getStorageSpaceStatistics() {
        return this.f71868h;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 getTempDirectory(zc1.e0 e0Var) {
        e0Var.f443487a = this.f71865e;
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
        if (w6.v(this.f71865e)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Luggage.FlattenFileSystem", "Initialization Failed", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean isSavedFile(String str) {
        h2 h2VarE = this.f71867g.e(str);
        return h2VarE != null && h2VarE.f71794f;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readDir(String str, zc1.e0 e0Var) {
        LinkedList<h2> linkedList = new LinkedList();
        ue.c.b(linkedList, this.f71867g.i());
        LuggageLocalFileObjectManager luggageLocalFileObjectManager = this.f71867g;
        r6 r6Var = new r6(luggageLocalFileObjectManager.f());
        LinkedList linkedList2 = null;
        r6[] r6VarArrF = (r6Var.m() && r6Var.w()) ? r6Var.F(new k2(luggageLocalFileObjectManager)) : null;
        if (r6VarArrF != null && r6VarArrF.length > 0) {
            linkedList2 = new LinkedList();
            for (r6 r6Var2 : r6VarArrF) {
                h2 h2VarD = luggageLocalFileObjectManager.d(r6Var2.getName());
                if (h2VarD != null) {
                    linkedList2.add(h2VarD);
                }
            }
        }
        ue.c.b(linkedList, linkedList2);
        LinkedList linkedList3 = new LinkedList();
        for (h2 h2Var : linkedList) {
            g1 g1Var = new g1();
            g1Var.f71785a = h2Var.f71792d;
            linkedList3.add(g1Var);
        }
        e0Var.f443487a = linkedList3;
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, zc1.e0 e0Var) {
        h2 h2VarE = this.f71867g.e(str);
        if (h2VarE == null || !w6.k(h2VarE.f71793e)) {
            return i1.RET_NOT_EXISTS;
        }
        e0Var.f443487a = k1.d(new r6(h2VarE.f71793e), 0L, -1L);
        return i1.OK;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public final InputStream readStream(String str) {
        h2 h2VarE = this.f71867g.e(str);
        if (h2VarE != null && w6.k(h2VarE.f71793e)) {
            try {
                return w6.F(h2VarE.f71793e);
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readZipEntry(String str, zc1.e0 e0Var, String str2, long j16, long j17) {
        h2 h2VarE = this.f71867g.e(str);
        return (h2VarE == null || !w6.k(h2VarE.f71793e)) ? i1.RET_NOT_EXISTS : k1.e(h2VarE.f71793e, e0Var, str2, j16, j17);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        this.f71864d = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean removeSavedFile(String str) {
        h2 h2VarE = this.f71867g.e(str);
        boolean z16 = false;
        if (h2VarE != null && h2VarE.f71794f) {
            z7 z7VarA = z7.a(h2VarE.f71793e);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)) {
                z16 = true;
            }
            w1 w1Var = this.f71868h;
            if (w1Var != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var).g(h2VarE.f71793e, -h2VarE.f71795g, "FlattenFileSystem#removeSavedFile");
            }
        }
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x009e  */
    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.appstorage.i1 saveFile(com.tencent.mm.vfs.r6 r22, java.lang.String r23, zc1.e0 r24) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.m1.saveFile(com.tencent.mm.vfs.r6, java.lang.String, zc1.e0):com.tencent.mm.plugin.appbrand.appstorage.i1");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) {
        h2 h2VarE = this.f71867g.e(str);
        if (h2VarE == null || !w6.k(h2VarE.f71793e)) {
            return i1.RET_NOT_EXISTS;
        }
        i1 i1Var = i1.ERR_OP_FAIL;
        return (fileStructStat != null && FileStat.vfsStat(h2VarE.f71793e, fileStructStat) == 0) ? i1.OK : i1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 unlink(String str) {
        return i1.ERR_PERMISSION_DENIED;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 getAbsoluteFile(String str) {
        h2 h2VarE = this.f71867g.e(str);
        if (h2VarE == null) {
            return null;
        }
        return new r6(h2VarE.f71793e);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) {
        h2 h2VarE = this.f71867g.e(str);
        if (h2VarE != null && w6.k(h2VarE.f71793e)) {
            r6 r6Var = new r6(h2VarE.f71793e);
            if (j17 == Database.DictDefaultMatchValue) {
                j17 = r6Var.z() - j16;
            }
            i1 i1VarA = a(j16, j17, r6Var.z());
            i1 i1Var = i1.OK;
            if (i1VarA != i1Var) {
                return i1VarA;
            }
            e0Var.f443487a = k1.d(r6Var, j16, j17);
            return i1Var;
        }
        return i1.RET_NOT_EXISTS;
    }
}
