package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.appstorage.m1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import j23.k0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import wk5.n0;

/* loaded from: classes8.dex */
public abstract class j extends l {

    /* renamed from: g */
    public final String f139240g;

    /* renamed from: h */
    public final r6 f139241h;

    /* renamed from: i */
    public final oh5.g f139242i;

    /* renamed from: m */
    public final oh5.g f139243m;

    /* renamed from: n */
    public final oh5.g f139244n;

    /* renamed from: o */
    public final oh5.g f139245o;

    /* renamed from: p */
    public final HashMap f139246p;

    /* renamed from: q */
    public long f139247q;

    public j(String instanceName) throws IOException {
        String lowerCase;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        this.f139242i = oh5.h.a(new h(instanceName));
        this.f139243m = oh5.h.a(new f(instanceName));
        this.f139244n = oh5.h.a(new i(instanceName));
        this.f139245o = oh5.h.a(new g(instanceName));
        this.f139246p = new HashMap();
        String strA = u33.l.a();
        if (!x8.K0(strA) && w6.v(strA)) {
            w6.u(strA);
        }
        String strO0 = n0.o0(instanceName, "-", instanceName);
        Iterator it = ((ArrayList) k0.f276229d).iterator();
        while (true) {
            if (!it.hasNext()) {
                lowerCase = null;
                break;
            }
            String str = (String) it.next();
            if (strO0.equalsIgnoreCase(str.toLowerCase())) {
                lowerCase = str.toLowerCase();
                break;
            }
        }
        if (x8.K0(lowerCase)) {
            m2.e("MicroMsg.MagicBrushFileSystemBizRegistry", "file system invalid instanceName:" + instanceName + ",not register", null);
            return;
        }
        if (x8.K0(strA)) {
            m2.e("MicroMsg.MagicBrushFileSystemBizRegistry", "file system vfs init failed instanceName:".concat(instanceName), null);
            return;
        }
        this.f139240g = lowerCase;
        this.f139241h = new r6(strA);
        m2.j("MicroMsg.MagicBrushFileSystemBizRegistry", "file system established instanceName:".concat(instanceName), null);
    }

    private final boolean h(long j16) {
        boolean z16 = this.f139247q + j16 > g();
        if (z16) {
            bv4.m mVarC = bv4.n0.c(y33.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y33.i.J7((y33.i) mVarC, "MagicTempFileSizeExceedLimit", 1, null, 1.0f, 4, null);
            m2.s("MicroMsg.MagicBrushFileSystemBizRegistry", "temp file size exceed limit! %d limit:%d", Long.valueOf(this.f139247q + j16), Long.valueOf(g()));
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 allocTempFile(String str) {
        if (h(0L)) {
            return null;
        }
        return super.allocTempFile(str);
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 createTempFileFrom(r6 r6Var, String str, boolean z16, zc1.e0 e0Var) {
        if (h(r6Var != null ? r6Var.z() : 0L)) {
            if (e0Var != null) {
                e0Var.f443487a = null;
            }
            return i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
        }
        this.f139247q += r6Var != null ? r6Var.z() : 0L;
        i1 i1VarCreateTempFileFrom = super.createTempFileFrom(r6Var, str, z16, e0Var);
        kotlin.jvm.internal.o.f(i1VarCreateTempFileFrom, "createTempFileFrom(...)");
        return i1VarCreateTempFileFrom;
    }

    public final long g() {
        return ((Number) ((oh5.n) this.f139243m).getValue()).longValue();
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 getTempDirectory(zc1.e0 e0Var) {
        if (h(0L)) {
            if (e0Var != null) {
                e0Var.f443487a = null;
            }
            return i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
        }
        i1 tempDirectory = super.getTempDirectory(e0Var);
        kotlin.jvm.internal.o.f(tempDirectory, "getTempDirectory(...)");
        return tempDirectory;
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
        String str;
        super.initialize();
        HashMap map = this.f139246p;
        map.clear();
        CopyOnWriteArrayList copyOnWriteArrayListE = e();
        kotlin.jvm.internal.o.f(copyOnWriteArrayListE, "getOrderedFileSystemList(...)");
        Iterator it = copyOnWriteArrayListE.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str = this.f139240g;
            if (!zHasNext) {
                break;
            }
            t1 t1Var = (t1) it.next();
            if (t1Var instanceof m1) {
                m1 m1Var = (m1) t1Var;
                String str2 = m1Var.f71865e;
                if (str2 == null || str2.length() == 0) {
                    m2.s("MicroMsg.MagicBrushFileSystemBizRegistry", "fs root path is null, skip", null);
                } else if (kotlin.jvm.internal.o.b(m1Var.f71866f, "wxfile://")) {
                    String str3 = m1Var.f71865e;
                    kotlin.jvm.internal.o.f(str3, "getRootPath(...)");
                    map.put(str + "-temp", str3);
                    kotlin.jvm.internal.o.f(str3, "getRootPath(...)");
                    map.put(str + "-saved_temp", str3);
                }
            } else if (t1Var instanceof i3) {
                i3 i3Var = (i3) t1Var;
                String str4 = i3Var.f71817d;
                if (str4 == null || str4.length() == 0) {
                    m2.s("MicroMsg.MagicBrushFileSystemBizRegistry", "fs root path is null, skip", null);
                } else if (kotlin.jvm.internal.o.b(i3Var.f71818e, "wxfile://usr")) {
                    String str5 = i3Var.f71817d;
                    kotlin.jvm.internal.o.f(str5, "getRootPath(...)");
                    map.put(str + "-normal_none_flatten", str5);
                }
            }
        }
        if (str != null) {
            this.f139247q = x.f139270a.c(str, "temp");
            m2.j("MicroMsg.MagicBrushFileSystemBizRegistry", str + " currentTempSize " + this.f139247q, null);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        String str = this.f139240g;
        if (str != null) {
            long jLongValue = ((Number) ((oh5.n) this.f139244n).getValue()).longValue();
            long jG = g();
            long jLongValue2 = ((Number) ((oh5.n) this.f139245o).getValue()).longValue();
            HashMap storageKey2Path = this.f139246p;
            kotlin.jvm.internal.o.g(storageKey2Path, "storageKey2Path");
            m2.j("MicroMsg.MagicBrushStorageQuotaManager", "start check: bizName[" + str + "] minTemp[" + jLongValue + "] maxTemp[" + jG + "] maxTotal[" + jLongValue2 + ']', null);
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new MagicBrushStorageQuotaManager$CleanupTempFilesOnMBBIzExitParams(str, jLongValue, jG, jLongValue2, storageKey2Path), w.class, null);
        }
        super.release();
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 saveFile(r6 srcFile, String specifiedPath, zc1.e0 e0Var) {
        kotlin.jvm.internal.o.g(srcFile, "srcFile");
        kotlin.jvm.internal.o.g(specifiedPath, "specifiedPath");
        this.f139247q -= srcFile.z();
        i1 i1VarSaveFile = super.saveFile(srcFile, specifiedPath, e0Var);
        kotlin.jvm.internal.o.f(i1VarSaveFile, "saveFile(...)");
        return i1VarSaveFile;
    }
}
