package com.tencent.mm.plugin.sns.ui.improve.component;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.animation.TranslateAnimation;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.memory.ui.QPictureView;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s7;
import com.tencent.mm.plugin.sns.ui.m7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.p5;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.plugin.sns.ui.sk;
import com.tencent.mm.plugin.sns.ui.widget.n2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.component.UIComponentActivity;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class q1 extends j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        vo3.a aVar;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
        QPictureView.G = false;
        Activity context = getContext();
        SnsMethodCalculate.markStartTimeMs("registerReporterData", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        kotlin.jvm.internal.o.g(context, "context");
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        qo3.g gVar = new qo3.g(1);
        ((y80.e) eVar).getClass();
        if (context instanceof UIComponentActivity) {
            aVar = (vo3.a) d05.z.f207384a.a((AppCompatActivity) context).a(vo3.a.class);
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.F3(gVar);
        }
        SnsMethodCalculate.markEndTimeMs("registerReporterData", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        Intent intent = getIntent();
        SnsMethodCalculate.markStartTimeMs("setUpBrowseHelper", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        kotlin.jvm.internal.o.g(intent, "intent");
        rw.B = new s7(1);
        SnsMethodCalculate.markEndTimeMs("setUpBrowseHelper", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        Activity context2 = getContext();
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.func.SnsImprovePhotoLoader");
        kotlin.jvm.internal.o.g(context2, "context");
        iz3.a.f275234a = new sk(context2);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.func.SnsImprovePhotoLoader");
        l4.dd().t(true);
        l4.yc().c();
        n04.e0.d().h();
        HashMap map = qz3.l.f341237a;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_download_cancel_enable, false)) {
            m2.j("MicroMsg.ImproveImageDownloadUtil", "onCreate", null);
            HandlerThread handlerThread = qz3.l.f341239c;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("Sns-ImageCheck", 5);
            qz3.l.f341239c = handlerThreadA;
            handlerThreadA.start();
            qz3.l.f341240d = yk5.e.b(new Handler(handlerThreadA.getLooper()), null, 1, null);
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        } else {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        }
        sj1.u uVar = (sj1.u) rg0.j1.s(sj1.u.class);
        if (uVar != null) {
            ((rj1.f0) uVar).K("__sns_timeline__");
        }
        r4.H("SnsMMKV").C("SnsMMKVSnsUI", true);
        xw3.o oVar = xw3.o.f428008a;
        if (oVar.a() && oVar.c() == 1) {
            xw3.m mVar = xw3.m.f427995a;
            SnsMethodCalculate.markStartTimeMs("startKaraPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            xw3.m.f428004j = true;
            ((rd5.t0) rd5.t0.f344539d).h(xw3.l.f427994d, "THREAD_SNS_KARA_OPTION");
            SnsMethodCalculate.markEndTimeMs("startKaraPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        }
        SnsMethodCalculate.markStartTimeMs("syncWithConfig", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
        ft4.f fVarMa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ma();
        if (fVarMa != null) {
            fVarMa.v(new g60.m(1009));
        }
        SnsMethodCalculate.markEndTimeMs("syncWithConfig", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m7 m7Var;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
        m2.j("MicroMsg.Improve.SnsOptionUIC", "onDestroy", null);
        n04.e0.d().i(getActivity());
        n04.g.a().b();
        ((y00.v0) bv4.n0.c(y00.v0.class)).getClass();
        xg0.c.f423322b.a();
        qz3.y yVar = qz3.y.f341259a;
        SnsMethodCalculate.markStartTimeMs("clearCacheFoldCommentContent", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        m2.j("MicroMsg.Improve.TextUtil", "clearCacheFoldCommentContent: ", null);
        yVar.c().clear();
        SnsMethodCalculate.markEndTimeMs("clearCacheFoldCommentContent", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveTextUtil");
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.func.SnsImprovePhotoLoader");
        iz3.a.f275234a = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.func.SnsImprovePhotoLoader");
        r4.H("SnsMMKV").C("SnsMMKVSnsUI", false);
        SnsMethodCalculate.markStartTimeMs("releaseWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        qz3.w.f341255d = null;
        TranslateAnimation translateAnimation = qz3.w.f341253b;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
        qz3.w.f341253b = null;
        TranslateAnimation translateAnimation2 = qz3.w.f341254c;
        if (translateAnimation2 != null) {
            translateAnimation2.cancel();
        }
        qz3.w.f341254c = null;
        SnsMethodCalculate.markEndTimeMs("releaseWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        d04.g gVar = d04.g.f207349a;
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
        d04.g.f207350b.clear();
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineItemViewPool");
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        SnsMethodCalculate.markStartTimeMs("setOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        if (!kotlin.jvm.internal.o.b(fz3.a.f234375a, null) && (m7Var = fz3.a.f234375a) != null) {
            m7Var.c();
        }
        fz3.a.f234375a = null;
        SnsMethodCalculate.markEndTimeMs("setOpenIMUnlikeHelper", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        rw.B = null;
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveGlobalInstance");
        w64.l.f389430d.clear();
        w64.l.f389429c.clear();
        HashSet hashSet = w64.l.f389428b;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            w64.l.f389427a.c((w64.g) it.next(), false);
        }
        hashSet.clear();
        tz3.u uVar = tz3.y.f368415f;
        SnsMethodCalculate.markStartTimeMs("releaseAllCache", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$Companion");
        Iterator it5 = tz3.y.a().entrySet().iterator();
        while (it5.hasNext()) {
            ((n04.b) ((Map.Entry) it5.next()).getValue()).a().p();
        }
        tz3.y.a().clear();
        SnsMethodCalculate.markEndTimeMs("releaseAllCache", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleResourceHelper$Companion");
        tz3.r rVar = tz3.s.f368389k;
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter$Companion");
        tz3.s.e().clear();
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleReporter$Companion");
        p5.a();
        HashMap map = qz3.l.f341237a;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        yk5.d dVar = qz3.l.f341240d;
        if (dVar == null) {
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        } else {
            m2.j("MicroMsg.ImproveImageDownloadUtil", "onDestroy", null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, dVar, null, new qz3.i(null), 2, null);
            qz3.l.f341240d = null;
            SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil");
        }
        QPictureView.G = true;
        c74.f fVar = c74.f.f20241a;
        m2.j("MicroMsg.SnsPredictDataReport", "clear", null);
        c74.f.f20242b.clear();
        xw3.o oVar = xw3.o.f428008a;
        if (oVar.a() && oVar.c() == 1) {
            xw3.m mVar = xw3.m.f427995a;
            SnsMethodCalculate.markStartTimeMs("stopKaraPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
            m2.j("MicroMsg.SnsKaraOptionConfig", "stopKaraPredict", null);
            xw3.m.f428004j = false;
            SnsMethodCalculate.markEndTimeMs("stopKaraPredict", "com.tencent.mm.plugin.sns.model.config.SnsKaraOptionConfig");
        }
        HashMap map2 = fy3.z.f234238i;
        SnsMethodCalculate.markStartTimeMs("reportBigPicClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        l4.xd().post(new fy3.e0());
        SnsMethodCalculate.markEndTimeMs("reportBigPicClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.Improve.SnsOptionUIC");
        rd5.u0 u0Var = rd5.t0.f344539d;
        p1 p1Var = p1.f159081d;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(p1Var, 1800000L, "MicroMsg.Improve.SnsOptionUIC");
        com.tencent.mm.plugin.sns.ui.widget.u1 u1Var = com.tencent.mm.plugin.sns.ui.widget.u1.f161409a;
        SnsMethodCalculate.markStartTimeMs("clearExpiredItem", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        ((rd5.t0) rd5.t0.f344539d).g(com.tencent.mm.plugin.sns.ui.widget.q1.f161380d);
        SnsMethodCalculate.markEndTimeMs("clearExpiredItem", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmojiInfoCache");
        n2 n2Var = n2.f161365d;
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        n2.f161366e.clear();
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        fw3.d.f233933a.b();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
        super.onPause();
        n04.e0.d().j();
        n04.g.a().c();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
        super.onResume();
        l4.Na().o0();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveSnsOptionUIC");
    }
}
