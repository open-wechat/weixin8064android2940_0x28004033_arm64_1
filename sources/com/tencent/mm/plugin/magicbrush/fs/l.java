package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.appstorage.FileStructStat;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.m1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.appstorage.w1;
import com.tencent.mm.plugin.appbrand.appstorage.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public abstract class l implements t1 {

    /* renamed from: f */
    public final t1 f139253f = new x0();

    /* renamed from: d */
    public final CopyOnWriteArrayList f139251d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final ConcurrentHashMap f139252e = new ConcurrentHashMap();

    public t1 a(String str) {
        String strD = d(str);
        if (x8.K0(strD)) {
            return this.f139253f;
        }
        Iterator it = e().iterator();
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            if (t1Var.accept(strD)) {
                return t1Var;
            }
        }
        synchronized (this.f139252e) {
            for (t1 t1Var2 : c().values()) {
                if (t1Var2.accept(strD)) {
                    return t1Var2;
                }
            }
            return this.f139253f;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        String[] strArr = {"file://", "http://", "https://"};
        for (int i16 = 0; i16 < 3; i16++) {
            if (ue.a0.d(f(str), strArr[i16])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) {
        return a(str).access(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 allocTempFile(String str) {
        return ((m1) b(m1.class)).allocTempFile(str);
    }

    public t1 b(Class cls) {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            if (cls.isInstance(t1Var)) {
                return t1Var;
            }
        }
        return null;
    }

    public synchronized ConcurrentHashMap c() {
        ConcurrentHashMap concurrentHashMap;
        synchronized (this.f139252e) {
            concurrentHashMap = this.f139252e;
        }
        return concurrentHashMap;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean canRenameFile(String str) {
        String strF = f(str);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            if (t1Var.accept(strF) && t1Var.canRenameFile(strF)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean canSaveToLocal(String str) {
        String strF = f(str);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            t1 t1Var = (t1) it.next();
            if (t1Var.accept(strF) && !t1Var.canSaveToLocal(strF)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 copyTo(String str, r6 r6Var, boolean z16) {
        return a(str).copyTo(f(str), r6Var, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 createTempFileFrom(r6 r6Var, String str, boolean z16, zc1.e0 e0Var) {
        i1 i1Var;
        i1 i1VarCreateTempFileFrom;
        Iterator it = e().iterator();
        do {
            boolean zHasNext = it.hasNext();
            i1Var = i1.ERR_NOT_SUPPORTED;
            if (!zHasNext) {
                return i1Var;
            }
            i1VarCreateTempFileFrom = ((t1) it.next()).createTempFileFrom(r6Var, str, z16, e0Var);
        } while (i1VarCreateTempFileFrom == i1Var);
        return i1VarCreateTempFileFrom;
    }

    public String d(String str) {
        if (!x8.K0(str)) {
            try {
                return URLDecoder.decode(str, rv.f32703b);
            } catch (UnsupportedEncodingException e16) {
                m2.n("MicroMsg.MagicBrushFileSystemRegistry", e16, "getDecodePath exception", new Object[0]);
            }
        }
        return str;
    }

    public synchronized CopyOnWriteArrayList e() {
        return this.f139251d;
    }

    public String f(String str) {
        return d(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 getAbsoluteFile(String str) {
        return getAbsoluteFile(f(str), false);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 getPrivateAbsoluteFile(String str) {
        return a(str).getPrivateAbsoluteFile(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public List getSavedFileList() {
        return ((m1) b(m1.class)).getSavedFileList();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public w1 getStorageSpaceStatistics() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 getTempDirectory(zc1.e0 e0Var) {
        i1 i1Var;
        i1 tempDirectory;
        Iterator it = e().iterator();
        do {
            boolean zHasNext = it.hasNext();
            i1Var = i1.ERR_NOT_SUPPORTED;
            if (!zHasNext) {
                return i1Var;
            }
            tempDirectory = ((t1) it.next()).getTempDirectory(e0Var);
        } while (tempDirectory == i1Var);
        return tempDirectory;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((t1) it.next()).initialize();
        }
        this.f139253f.getClass();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean isSavedFile(String str) {
        return ((m1) b(m1.class)).isSavedFile(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 isdir(String str) {
        return a(str).isdir(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 mkdir(String str, boolean z16) {
        return a(str).mkdir(f(str), z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readDir(String str, zc1.e0 e0Var) {
        return a(str).readDir(f(str), e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, zc1.e0 e0Var) {
        return a(str).readFile(f(str), e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public final InputStream readStream(String str) {
        return a(str).readStream(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readZipEntry(String str, zc1.e0 e0Var, String str2, long j16, long j17) {
        return a(str).readZipEntry(f(str), e0Var, str2, j16, j17);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((t1) it.next()).release();
        }
        this.f139253f.getClass();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean removeSavedFile(String str) {
        return ((m1) b(m1.class)).removeSavedFile(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 resolvePath(String str) {
        return a(str).resolvePath(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 rmdir(String str, boolean z16) {
        return a(str).rmdir(f(str), z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 saveFile(r6 r6Var, String str, zc1.e0 e0Var) {
        i1 i1Var;
        i1 i1VarSaveFile;
        String strF = f(str);
        Iterator it = e().iterator();
        do {
            boolean zHasNext = it.hasNext();
            i1Var = i1.ERR_NOT_SUPPORTED;
            if (!zHasNext) {
                return i1Var;
            }
            i1VarSaveFile = ((t1) it.next()).saveFile(r6Var, strF, e0Var);
        } while (i1VarSaveFile == i1Var);
        return i1VarSaveFile;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) {
        return a(str).stat(f(str), fileStructStat);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 statDir(String str, List list) {
        return a(str).statDir(f(str), list);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 unlink(String str) {
        return a(str).unlink(f(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 unzip(String str, r6 r6Var) {
        return a(str).unzip(f(str), r6Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 writeFile(String str, InputStream inputStream, boolean z16) {
        return a(str).writeFile(f(str), inputStream, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public r6 getAbsoluteFile(String str, boolean z16) {
        return a(str).getAbsoluteFile(f(str), z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) {
        return a(str).readFile(f(str), j16, j17, e0Var);
    }
}
