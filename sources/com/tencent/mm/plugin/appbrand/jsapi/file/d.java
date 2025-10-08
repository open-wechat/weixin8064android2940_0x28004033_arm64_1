package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.autogen.mmdata.rpt.WeAppFileSystemTempFileSingleAllocStatStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.r6;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes8.dex */
public class d extends f2 {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f76257p = 0;

    /* renamed from: f, reason: collision with root package name */
    public final f f76258f;

    /* renamed from: g, reason: collision with root package name */
    public final String f76259g;

    /* renamed from: h, reason: collision with root package name */
    public final long f76260h;

    /* renamed from: i, reason: collision with root package name */
    public final long f76261i;

    /* renamed from: m, reason: collision with root package name */
    public final long f76262m;

    /* renamed from: n, reason: collision with root package name */
    public long f76263n;

    /* renamed from: o, reason: collision with root package name */
    public final h3 f76264o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k6 rt5, f config) throws IOException {
        g gVar;
        oh5.l lVar;
        boolean z16;
        super(rt5, config);
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(config, "config");
        this.f76258f = config;
        String appId = rt5.f70470m;
        this.f76259g = appId;
        this.f76260h = 314572800L;
        this.f76261i = DownloadHelper.SAVE_LENGTH;
        this.f76262m = 314572800L;
        ICommLibReader iCommLibReaderL2 = rt5.l2(false);
        if (iCommLibReaderL2 != null) {
            iCommLibReaderL2.i();
            kotlin.jvm.internal.o.f(appId, "appId");
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_dir_space_statics_enable, 0) == 1) {
                z16 = true;
            } else {
                r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
                z16 = r4VarA != null ? r4VarA.getBoolean("appbrand_enable_file_storage_space_statistics_for_" + appId, false) : false;
            }
            if (z16) {
                kotlin.jvm.internal.o.f(appId, "appId");
                h3 h3Var = new h3(appId);
                r4 r4VarA2 = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
                h3Var.f76302f = r4VarA2 != null && r4VarA2.getBoolean("enable_appbrand_file_size_statistics_debug", false);
                this.f76264o = h3Var;
            }
        }
        StringBuilder sb6 = new StringBuilder("init WxaStorageSpaceStatisticsService ?  ");
        sb6.append(this.f76264o != null);
        Object[] objArr = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeFileSystemRegistry", sb6.toString(), null);
        LinkedList linkedList = this.f71782d;
        Map map = g11.j.f235055a;
        linkedList.addFirst(g11.i.f235053a);
        if (rt5.w2()) {
            LinkedList linkedList2 = this.f71782d;
            String strA = rj.v.a(rt5.a0().f28811x0);
            kotlin.jvm.internal.o.f(strA, "getString(...)");
            i3 i3Var = new i3(f2.g(strA, "magicbrushframedata"), "wxfile://magicbrushframedata");
            i3Var.f71819f = 10485760L;
            i3Var.initialize();
            linkedList2.addFirst(i3Var);
        }
        LinkedList<com.tencent.mm.plugin.appbrand.appstorage.t1> linkedList3 = this.f71782d;
        kotlin.jvm.internal.o.f(linkedList3, "getOrderedFileSystemList(...)");
        kotlin.jvm.internal.o.f(appId, "appId");
        QualitySessionRuntime qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(appId, true);
        if (qualitySessionRuntimeB != null) {
            ArrayList arrayList = new ArrayList();
            for (com.tencent.mm.plugin.appbrand.appstorage.t1 t1Var : linkedList3) {
                if (t1Var instanceof com.tencent.mm.plugin.appbrand.appstorage.m1) {
                    com.tencent.mm.plugin.appbrand.appstorage.m1 m1Var = (com.tencent.mm.plugin.appbrand.appstorage.m1) t1Var;
                    m1Var.getClass();
                    lVar = new oh5.l("tmp", m1Var.f71865e);
                } else if (t1Var instanceof i3) {
                    i3 i3Var2 = (i3) t1Var;
                    String str = i3Var2.f71818e;
                    kotlin.jvm.internal.o.f(str, "getPathPrefix(...)");
                    lVar = new oh5.l(wk5.i0.r(str, "wxfile://", "", false), i3Var2.f71817d);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.AppBrandFileOccupationReporter", "unknown type: %s", t1Var.getClass().getSimpleName());
                    lVar = null;
                }
                if (lVar != null) {
                    arrayList.add(lVar);
                }
            }
            ah0.v.J(null, new a(arrayList, appId, qualitySessionRuntimeB));
        }
        com.tencent.mm.plugin.appbrand.appstorage.j0.f71839b.clear();
        ((LinkedHashMap) com.tencent.mm.plugin.appbrand.appstorage.j0.f71840c).clear();
        LinkedList linkedList4 = this.f71782d;
        kotlin.jvm.internal.o.f(linkedList4, "getOrderedFileSystemList(...)");
        Iterator it = linkedList4.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            gVar = g.f76284a;
            if (!zHasNext) {
                break;
            }
            com.tencent.mm.plugin.appbrand.appstorage.t1 t1Var2 = (com.tencent.mm.plugin.appbrand.appstorage.t1) it.next();
            boolean z17 = t1Var2 instanceof com.tencent.mm.plugin.appbrand.appstorage.m1;
            h3 h3Var2 = this.f76264o;
            String appId2 = this.f76259g;
            if (z17) {
                com.tencent.mm.plugin.appbrand.appstorage.m1 m1Var2 = (com.tencent.mm.plugin.appbrand.appstorage.m1) t1Var2;
                String str2 = m1Var2.f71865e;
                if (str2 == null || str2.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeFileSystemRegistry", "fs root path is null, skip", objArr);
                } else if (kotlin.jvm.internal.o.b(m1Var2.f71866f, "wxfile://")) {
                    com.tencent.mm.plugin.appbrand.appstorage.j0 j0Var = com.tencent.mm.plugin.appbrand.appstorage.j0.f71838a;
                    String str3 = m1Var2.f71865e;
                    kotlin.jvm.internal.o.f(str3, "getRootPath(...)");
                    j0Var.d("temp", str3);
                    String str4 = m1Var2.f71865e;
                    kotlin.jvm.internal.o.f(str4, "getRootPath(...)");
                    j0Var.d("saved_temp", str4);
                    kotlin.jvm.internal.o.f(appId2, "appId");
                    long jB = !j0Var.b(appId2, "saved_temp") ? Long.MIN_VALUE : gVar.b(appId2, "saved_temp");
                    if (h3Var2 != null) {
                        String str5 = m1Var2.f71865e;
                        kotlin.jvm.internal.o.f(str5, "getRootPath(...)");
                        kotlin.jvm.internal.o.d(t1Var2);
                        h3Var2.j(str5, new g3((com.tencent.mm.plugin.appbrand.appstorage.m1) t1Var2), jB);
                    }
                    j0Var.c(appId2, "saved_temp");
                    m1Var2.f71868h = h3Var2;
                    objArr = null;
                }
            } else {
                if (t1Var2 instanceof i3) {
                    i3 i3Var3 = (i3) t1Var2;
                    String str6 = i3Var3.f71817d;
                    if (str6 == null || str6.length() == 0) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeFileSystemRegistry", "fs root path is null, skip", null);
                        objArr = null;
                    } else if (kotlin.jvm.internal.o.b(i3Var3.f71818e, "wxfile://usr")) {
                        com.tencent.mm.plugin.appbrand.appstorage.j0 j0Var2 = com.tencent.mm.plugin.appbrand.appstorage.j0.f71838a;
                        String str7 = i3Var3.f71817d;
                        kotlin.jvm.internal.o.f(str7, "getRootPath(...)");
                        j0Var2.d("normal_none_flatten", str7);
                        kotlin.jvm.internal.o.f(appId2, "appId");
                        long jB2 = !j0Var2.b(appId2, "normal_none_flatten") ? Long.MIN_VALUE : gVar.b(appId2, "normal_none_flatten");
                        if (h3Var2 != null) {
                            String str8 = i3Var3.f71817d;
                            kotlin.jvm.internal.o.f(str8, "getRootPath(...)");
                            h3Var2.j(str8, new f3(), jB2);
                        }
                        j0Var2.c(appId2, "normal_none_flatten");
                        i3Var3.f71820g = h3Var2;
                    }
                }
                objArr = null;
            }
        }
        String appId3 = this.f76259g;
        kotlin.jvm.internal.o.f(appId3, "appId");
        this.f76263n = gVar.b(appId3, "temp");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeFileSystemRegistry", this.f76259g + " currentTempSize " + this.f76263n, null);
        f fVar = this.f76258f;
        long j16 = (long) 1048576;
        this.f76260h = fVar.f76279f * j16;
        this.f76261i = fVar.f76280g * j16;
        this.f76262m = fVar.f76278e * j16;
        if (rt5.L1()) {
            com.tencent.mm.minigame.r.f65075h = new c(rt5, this);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.f2, com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 allocTempFile(String str) {
        if (l(0L)) {
            return null;
        }
        return super.allocTempFile(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.f2, com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public com.tencent.mm.plugin.appbrand.appstorage.i1 createTempFileFrom(r6 r6Var, String str, boolean z16, zc1.e0 e0Var) {
        QualitySessionRuntime qualitySessionRuntimeB;
        if (l(r6Var != null ? r6Var.z() : 0L)) {
            if (e0Var != null) {
                e0Var.f443487a = null;
            }
            return com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
        }
        this.f76263n += r6Var != null ? r6Var.z() : 0L;
        long jC = r6Var != null ? fi5.d.c(r6Var.z() / 1024.0d) : -1L;
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarCreateTempFileFrom = super.createTempFileFrom(r6Var, str, z16, e0Var);
        if (i1VarCreateTempFileFrom == com.tencent.mm.plugin.appbrand.appstorage.i1.OK && (qualitySessionRuntimeB = com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f76259g, true)) != null) {
            WeAppFileSystemTempFileSingleAllocStatStruct weAppFileSystemTempFileSingleAllocStatStructA = e.a(qualitySessionRuntimeB);
            weAppFileSystemTempFileSingleAllocStatStructA.f59366h = jC;
            weAppFileSystemTempFileSingleAllocStatStructA.k();
        }
        return i1VarCreateTempFileFrom;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public com.tencent.mm.plugin.appbrand.appstorage.w1 getStorageSpaceStatistics() {
        return this.f76264o;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public com.tencent.mm.plugin.appbrand.appstorage.i1 getTempDirectory(zc1.e0 e0Var) {
        if (l(0L)) {
            if (e0Var != null) {
                e0Var.f443487a = null;
            }
            return com.tencent.mm.plugin.appbrand.appstorage.i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
        }
        com.tencent.mm.plugin.appbrand.appstorage.i1 tempDirectory = super.getTempDirectory(e0Var);
        kotlin.jvm.internal.o.f(tempDirectory, "getTempDirectory(...)");
        return tempDirectory;
    }

    public final boolean l(long j16) {
        long j17 = this.f76263n + j16;
        long j18 = this.f76260h;
        boolean z16 = j17 > j18;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.nfc.j.CTRL_INDEX, 225);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandRuntimeFileSystemRegistry", "temp file size exceed limit! %d limit:%d", Long.valueOf(this.f76263n + j16), Long.valueOf(j18));
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        com.tencent.mm.plugin.appbrand.appstorage.j0 j0Var = com.tencent.mm.plugin.appbrand.appstorage.j0.f71838a;
        String appId = this.f76259g;
        kotlin.jvm.internal.o.f(appId, "appId");
        j0Var.a(appId, this.f76261i, this.f76260h, this.f76262m);
        h3 h3Var = this.f76264o;
        if (h3Var != null) {
            synchronized (h3Var.f76301e) {
                ((LinkedHashMap) h3Var.f76300d).clear();
                ((LinkedHashMap) h3Var.f76299c).clear();
            }
        }
        super.release();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public com.tencent.mm.plugin.appbrand.appstorage.i1 saveFile(r6 r6Var, String str, zc1.e0 e0Var) {
        this.f76263n -= r6Var != null ? r6Var.z() : 0L;
        com.tencent.mm.plugin.appbrand.appstorage.i1 i1VarSaveFile = super.saveFile(r6Var, str, e0Var);
        kotlin.jvm.internal.o.f(i1VarSaveFile, "saveFile(...)");
        return i1VarSaveFile;
    }
}
