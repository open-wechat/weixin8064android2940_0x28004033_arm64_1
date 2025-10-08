package gy3;

import c14.g;
import c14.h;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import e65.q;
import e65.u;
import pq3.g3;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a */
    public final e f257054a = new e();

    /* renamed from: b */
    public h f257055b = null;

    /* renamed from: c */
    public int f257056c = 0;

    /* renamed from: d */
    public boolean f257057d = false;

    public void a(int i16, String str, boolean z16, boolean z17, int i17) {
        SnsMethodCalculate.markStartTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        SnsMethodCalculate.markStartTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        if (this.f257057d) {
            int i18 = this.f257056c;
            if (i18 == 0) {
                g3.f329942a.e();
                SnsMethodCalculate.markStartTimeMs("doTimeLineFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
                e eVar = this.f257054a;
                eVar.getClass();
                SnsMethodCalculate.markStartTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
                if (eVar.f257052a == null) {
                    SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
                } else {
                    m2.o("MicroMsg.SnsTimeLineNetworkManager", "doFpList username: %s", str);
                    c14.d dVar = eVar.f257052a.f19052b;
                    dVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
                    ((q) u.h(str, Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i17))).u(dVar);
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoFpListFunctionalApi");
                    SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
                }
                SnsMethodCalculate.markEndTimeMs("doTimeLineFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            } else if (i18 == 1) {
                SnsMethodCalculate.markStartTimeMs("doUserPageFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
                SnsMethodCalculate.markEndTimeMs("doUserPageFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            }
            SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        } else {
            SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        }
        SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
    }

    public void b(int i16, String str, boolean z16, boolean z17, int i17) {
        SnsMethodCalculate.markStartTimeMs("doNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        if (!this.f257057d) {
            SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            return;
        }
        int i18 = this.f257056c;
        if (i18 == 0) {
            SnsMethodCalculate.markStartTimeMs("doTimeLineNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            e eVar = this.f257054a;
            eVar.getClass();
            SnsMethodCalculate.markStartTimeMs("doNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
            g gVar = eVar.f257052a;
            if (gVar == null) {
                SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
            } else {
                c14.e eVar2 = gVar.f19053c;
                eVar2.getClass();
                SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
                ((q) u.h(str, Boolean.valueOf(z16), Boolean.valueOf(z17), Integer.valueOf(i17))).u(eVar2);
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.vending.SnsTimelineInteractorGlueApi$DoNpListFunctionalApi");
                SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineNetworkManager");
            }
            SnsMethodCalculate.markEndTimeMs("doTimeLineNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        } else if (i18 == 1) {
            SnsMethodCalculate.markStartTimeMs("doUserPageNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
            SnsMethodCalculate.markEndTimeMs("doUserPageNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
        }
        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsTimeLineRepository");
    }
}
