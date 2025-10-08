package com.tencent.mm.plugin.sns.ui.improve.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.mmdata.rpt.SnsRabbiot2023ExposeStruct;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class n1 extends j {

    /* renamed from: d */
    public final ArrayList f159063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        ArrayList arrayList = new ArrayList();
        this.f159063d = arrayList;
        arrayList.add(new oz3.u(this));
        arrayList.add(new oz3.z(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        m2.j("MicroMsg.Improve.ReportUIC", "[" + hashCode() + "]onCreate", null);
        Iterator it = this.f159063d.iterator();
        while (it.hasNext()) {
            ((oz3.f) it.next()).b(bundle);
        }
        int intExtra = getIntent().getIntExtra("sns_unread_count", 0);
        boolean booleanExtra = getIntent().getBooleanExtra("enter_by_red", false);
        ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).sa(12076, "UnReadMsgCount", Integer.valueOf(intExtra));
        ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).sa(12076, "HasNewSnsMsgWhenEntrance", Boolean.valueOf(booleanExtra));
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(getActivity(), qq1.c.SnsTimeLineUI);
        aVar.sd(getActivity(), qq1.a.Moments);
        aVar.Rd(getActivity(), n1.class.getSimpleName());
        aVar.xd(getActivity(), 48, 16, false);
        com.tencent.mm.plugin.sns.statistics.l0.f155111l0.k();
        hz3.e.f265863a.e(getActivity(), resumePage());
        SnsMethodCalculate.markStartTimeMs("setEnterScene", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        m2.j("MicroMsg.SnsMenuActionReporter", "setEnterScene >> 1", null);
        gx3.v0.f256926b = 1;
        gx3.v0.f256928d = false;
        SnsMethodCalculate.markEndTimeMs("setEnterScene", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        String strD;
        ay1.c cVarG;
        nz3.p pVarK;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        m2.j("MicroMsg.Improve.ReportUIC", "[" + hashCode() + "]onDestroy", null);
        Iterator it = this.f159063d.iterator();
        while (it.hasNext()) {
            ((oz3.f) it.next()).c();
        }
        androidx.recyclerview.widget.c2 adapter = getRecycleView().getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : -1;
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.T(itemCount);
        l0Var.m();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        MvvmList mvvmListF3 = ((ImproveDataUIC) d05.z.f207384a.a(activity).a(ImproveDataUIC.class)).F3();
        hz3.e eVar = hz3.e.f265863a;
        pz3.a aVar = (pz3.a) ph5.n0.X(mvvmListF3.f143239o);
        eVar.f((aVar == null || (pVarK = aVar.k()) == null) ? -1L : pVarK.G0());
        kx3.c cVar = kx3.c.f294494a;
        SnsMethodCalculate.markStartTimeMs("doTimelineReport", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        m2.j("MicroMsg.SnsSpringFeed25330Reporter", "doTimelineReport", null);
        HashMap map = kx3.c.f294495b;
        for (Map.Entry entry : map.entrySet()) {
            SnsRabbiot2023ExposeStruct snsRabbiot2023ExposeStruct = (SnsRabbiot2023ExposeStruct) entry.getValue();
            if (((nz.r) bv4.n0.c(nz.r.class)) == null || (cVarG = ay1.c.g()) == null || (strD = cVarG.d()) == null) {
                strD = "";
            }
            snsRabbiot2023ExposeStruct.f57779f = snsRabbiot2023ExposeStruct.b("sessionID", strD, true);
            ((SnsRabbiot2023ExposeStruct) entry.getValue()).k();
        }
        map.clear();
        SnsMethodCalculate.markEndTimeMs("doTimelineReport", "com.tencent.mm.plugin.sns.spring.SnsSpringFeed25330Reporter");
        oz3.b0 b0Var = oz3.b0.f323496a;
        SnsMethodCalculate.markStartTimeMs("markExitTimeline", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        r4.E("mmkv_report_16242", rg0.j1.b().h(), 1).y("MicroMsg.SnsReportUtil", l4.ic().m3(0L, 1, true));
        SnsMethodCalculate.markEndTimeMs("markExitTimeline", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        m2.j("MicroMsg.Improve.ReportUIC", "[" + hashCode() + "]onPause", null);
        super.onPause();
        Iterator it = this.f159063d.iterator();
        while (it.hasNext()) {
            ((oz3.f) it.next()).d();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        m2.j("MicroMsg.Improve.ReportUIC", "[" + hashCode() + "]onResume", null);
        super.onResume();
        Iterator it = this.f159063d.iterator();
        while (it.hasNext()) {
            ((oz3.f) it.next()).e();
        }
        oz3.b0.f323496a.a();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2 A[SYNTHETIC] */
    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r9, com.tencent.mm.plugin.sns.ui.improve.component.o1 r10, int r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            java.lang.String r0 = "onScrollStateChanged"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            boolean r2 = r12 instanceof com.tencent.mm.plugin.sns.ui.improve.component.m1
            if (r2 == 0) goto L1b
            r2 = r12
            com.tencent.mm.plugin.sns.ui.improve.component.m1 r2 = (com.tencent.mm.plugin.sns.ui.improve.component.m1) r2
            int r3 = r2.f159058m
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.f159058m = r3
            goto L20
        L1b:
            com.tencent.mm.plugin.sns.ui.improve.component.m1 r2 = new com.tencent.mm.plugin.sns.ui.improve.component.m1
            r2.<init>(r8, r12)
        L20:
            java.lang.Object r12 = r2.f159056h
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f159058m
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L5e
            if (r4 == r6) goto L4b
            if (r4 != r5) goto L40
            int r9 = r2.f159055g
            java.lang.Object r10 = r2.f159054f
            java.util.Iterator r10 = (java.util.Iterator) r10
            java.lang.Object r11 = r2.f159053e
            com.tencent.mm.plugin.sns.ui.improve.component.o1 r11 = (com.tencent.mm.plugin.sns.ui.improve.component.o1) r11
            java.lang.Object r4 = r2.f159052d
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            kotlin.ResultKt.throwOnFailure(r12)
            goto L80
        L40:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            throw r9
        L4b:
            int r11 = r2.f159055g
            java.lang.Object r9 = r2.f159054f
            r10 = r9
            com.tencent.mm.plugin.sns.ui.improve.component.o1 r10 = (com.tencent.mm.plugin.sns.ui.improve.component.o1) r10
            java.lang.Object r9 = r2.f159053e
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            java.lang.Object r4 = r2.f159052d
            com.tencent.mm.plugin.sns.ui.improve.component.n1 r4 = (com.tencent.mm.plugin.sns.ui.improve.component.n1) r4
            kotlin.ResultKt.throwOnFailure(r12)
            goto L76
        L5e:
            kotlin.ResultKt.throwOnFailure(r12)
            r2.f159052d = r8
            r2.f159053e = r9
            r2.f159054f = r10
            r2.f159055g = r11
            r2.f159058m = r6
            java.lang.Object r12 = super.onScrollStateChanged(r9, r10, r11, r2)
            if (r12 != r3) goto L75
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        L75:
            r4 = r8
        L76:
            java.util.ArrayList r12 = r4.f159063d
            java.util.Iterator r12 = r12.iterator()
            r4 = r9
            r9 = r11
            r11 = r10
            r10 = r12
        L80:
            boolean r12 = r10.hasNext()
            oh5.f0 r6 = oh5.f0.f319900a
            if (r12 == 0) goto Lb2
            java.lang.Object r12 = r10.next()
            oz3.f r12 = (oz3.f) r12
            r2.f159052d = r4
            r2.f159053e = r11
            r2.f159054f = r10
            r2.f159055g = r9
            r2.f159058m = r5
            r12.getClass()
            java.lang.String r12 = "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r12)
            java.lang.String r7 = "onScrollStateChanged$suspendImpl"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r12)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r12)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r12)
            if (r6 != r3) goto L80
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        Lb2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.n1.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, com.tencent.mm.plugin.sns.ui.improve.component.o1, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    public void onScrollStateChangedInMain(RecyclerView recyclerView, o1 struct, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(struct, "struct");
        super.onScrollStateChangedInMain(recyclerView, struct, i16);
        Iterator it = this.f159063d.iterator();
        while (it.hasNext()) {
            ((oz3.f) it.next()).f(recyclerView, struct, i16);
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveReportUIC");
    }
}
