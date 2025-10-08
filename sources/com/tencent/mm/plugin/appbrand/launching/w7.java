package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySplitCodeLibStatisStruct;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.u20;

/* loaded from: classes8.dex */
public final class w7 extends o7 {

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList f80420a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f80421b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f80422c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QualitySession f80423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u20 f80424e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f80425f;

    public w7(boolean z16, QualitySession qualitySession, u20 u20Var, di5.l lVar) {
        this.f80422c = z16;
        this.f80423d = qualitySession;
        this.f80424e = u20Var;
        this.f80425f = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void a(m6 request, int i16, String str) {
        kotlin.jvm.internal.o.g(request, "request");
        this.f80425f.invoke(request);
        int[] iArr = na5.a.f309580c;
        int i17 = request.f79902f;
        if (!ph5.z.D(iArr, i17)) {
            if (ph5.z.D(na5.a.f309578a, i17)) {
                i();
                j(i17);
                return;
            }
            return;
        }
        u6 u6Var = request.f79904h;
        boolean z16 = u6Var instanceof t6;
        String str2 = request.f79900d;
        if (!z16) {
            i();
            h(2, str2, 0);
            j(i17);
            return;
        }
        int iA = u6Var.a();
        int[] iArrB = com.tencent.mm.plugin.appbrand.app.h9.ga().B(request.h().toString());
        if (iArrB == null) {
            i();
            h(2, str2, iA);
            j(i17);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = iArrB.length;
        int i18 = 0;
        while (true) {
            if (i18 >= length) {
                break;
            }
            int i19 = iArrB[i18];
            if (!(i19 == u6Var.a())) {
                arrayList.add(Integer.valueOf(i19));
            }
            i18++;
        }
        if (!arrayList.isEmpty()) {
            i();
            h(4, str2, iA);
            j(i17);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.k3
    public void b() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.gameBatchReporter", "onAllPkgDownloaded isLaunch:%b", Boolean.valueOf(this.f80422c));
        if (!this.f80421b || !this.f80422c || (copyOnWriteArrayList = this.f80420a) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.gameBatchReporter", "mStageList size:%d", Integer.valueOf(this.f80420a.size()));
        Iterator it = this.f80420a.iterator();
        while (it.hasNext()) {
            r7 r7Var = (r7) it.next();
            WeAppQualitySplitCodeLibStatisStruct weAppQualitySplitCodeLibStatisStruct = new WeAppQualitySplitCodeLibStatisStruct();
            f(weAppQualitySplitCodeLibStatisStruct, this.f80423d);
            weAppQualitySplitCodeLibStatisStruct.f59813k = weAppQualitySplitCodeLibStatisStruct.b("networkType", com.tencent.mm.plugin.appbrand.report.n2.c(null, 1, null), true);
            weAppQualitySplitCodeLibStatisStruct.f59810h = weAppQualitySplitCodeLibStatisStruct.b("Provider", r7Var.f80232b, true);
            weAppQualitySplitCodeLibStatisStruct.f59811i = r7Var.f80233c;
            weAppQualitySplitCodeLibStatisStruct.f59812j = r7Var.f80231a;
            weAppQualitySplitCodeLibStatisStruct.k();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.k3
    public void c(m6 request) {
        kotlin.jvm.internal.o.g(request, "request");
        int i16 = request.f79902f;
        if (i16 == 0) {
            k(12);
            return;
        }
        if (i16 == 4) {
            k(14);
            return;
        }
        if (i16 == 6) {
            k(1);
            return;
        }
        if (i16 == 12) {
            k(3);
            return;
        }
        if (i16 == 13) {
            k(5);
        } else if (i16 == 22) {
            k(8);
        } else {
            if (i16 != 23) {
                return;
            }
            k(10);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void d(m6 request, n6 response) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        u6 u6Var = request.f79904h;
        boolean z16 = u6Var instanceof s6;
        int[] iArr = na5.a.f309580c;
        String str = request.f79900d;
        int i16 = request.f79902f;
        if (z16 && !((s6) u6Var).f80294b && ph5.z.D(iArr, i16)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.gameBatchReporter", "onPkgCached, will update plugin(" + str + ") to latest in background...", null);
            ah0.v.J(null, new u7(request, this.f80424e, this.f80423d, this, response));
        }
        if (ph5.z.D(iArr, i16)) {
            h(3, str, response.f79930a.pkgVersion());
            ma5.h.a().l(new v7(request, response)).B();
        }
        g(this.f80423d, request, response);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.i6
    public void e(m6 request, n6 response) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(response, "response");
        if (ph5.z.D(na5.a.f309580c, request.f79902f)) {
            com.tencent.mm.plugin.appbrand.appcache.w5.b(request.f79900d, response.f79930a.pkgVersion());
        }
    }

    public final void h(int i16, String str, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchCheckPkgBatchGetCodeUtils.gameBatchReporter", "addPluginStage stage:%d,provider:%s,version:%d", Integer.valueOf(i16), str, Integer.valueOf(i17));
        r7 r7Var = new r7(this);
        kotlin.jvm.internal.o.g(str, "<set-?>");
        r7Var.f80232b = str;
        r7Var.f80231a = i16;
        r7Var.f80233c = i17;
        this.f80420a.add(r7Var);
    }

    public final void i() {
        if (this.f80421b) {
            return;
        }
        this.f80421b = true;
        h(1, "", 0);
    }

    public final void j(int i16) {
        if (i16 == 0) {
            k(11);
            return;
        }
        if (i16 == 4) {
            k(13);
            return;
        }
        if (i16 == 6) {
            k(0);
            return;
        }
        if (i16 == 12) {
            k(2);
            return;
        }
        if (i16 == 13) {
            k(4);
        } else if (i16 == 22) {
            k(7);
        } else {
            if (i16 != 23) {
                return;
            }
            k(9);
        }
    }

    public final void k(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1027L, i16, 1L, false);
    }
}
