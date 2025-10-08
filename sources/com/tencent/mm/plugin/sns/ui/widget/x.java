package com.tencent.mm.plugin.sns.ui.widget;

import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r3;

/* loaded from: classes4.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f161426d;

    /* renamed from: e, reason: collision with root package name */
    public Object f161427e;

    /* renamed from: f, reason: collision with root package name */
    public Object f161428f;

    /* renamed from: g, reason: collision with root package name */
    public Object f161429g;

    /* renamed from: h, reason: collision with root package name */
    public int f161430h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161431i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f161432m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f161433n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f161434o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView, String str, FrameLayout.LayoutParams layoutParams, String str2, Continuation continuation) {
        super(2, continuation);
        this.f161431i = snsAdBreakFrameVideoView;
        this.f161432m = str;
        this.f161433n = layoutParams;
        this.f161434o = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        x xVar = new x(this.f161431i, this.f161432m, this.f161433n, this.f161434o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        Object objInvokeSuspend = ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object[] objArr;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161430h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SnsAdBreakFrameVideoView snsAdBreakFrameVideoView = this.f161431i;
            this.f161426d = snsAdBreakFrameVideoView;
            String str = this.f161432m;
            this.f161427e = str;
            FrameLayout.LayoutParams layoutParams = this.f161433n;
            this.f161428f = layoutParams;
            String str2 = this.f161434o;
            this.f161429g = str2;
            this.f161430h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            rVar.l(v.f161419d);
            if (str == null) {
                str = "";
            }
            w wVar = new w(rVar);
            snsAdBreakFrameVideoView.getClass();
            SnsMethodCalculate.markStartTimeMs("startPrepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            kotlinx.coroutines.x0 x0Var = snsAdBreakFrameVideoView.scope;
            if (x0Var != null) {
                kotlinx.coroutines.y0.c(x0Var, null);
            }
            snsAdBreakFrameVideoView.scope = kotlinx.coroutines.y0.i(kotlinx.coroutines.y0.b(), r3.a(null, 1, null));
            AdAlphaPlayerView adAlphaPlayerView = snsAdBreakFrameVideoView.mPlayerView;
            if (adAlphaPlayerView != null) {
                adAlphaPlayerView.g();
            }
            snsAdBreakFrameVideoView.removeView(snsAdBreakFrameVideoView.mPlayerView);
            AdAlphaPlayerView adAlphaPlayerView2 = new AdAlphaPlayerView(snsAdBreakFrameVideoView.getContext());
            snsAdBreakFrameVideoView.mPlayerView = adAlphaPlayerView2;
            adAlphaPlayerView2.setOnPrepared(wVar);
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            snsAdBreakFrameVideoView.addView(snsAdBreakFrameVideoView.mPlayerView, 0, layoutParams);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1913, 0);
            AdAlphaPlayerView adAlphaPlayerView3 = snsAdBreakFrameVideoView.mPlayerView;
            if (adAlphaPlayerView3 != null) {
                adAlphaPlayerView3.f153705r = new e0(snsAdBreakFrameVideoView);
            }
            if (adAlphaPlayerView3 != null) {
                String strI = w6.i(str, false);
                int i17 = snsAdBreakFrameVideoView.f160942q;
                f0 f0Var = new f0(snsAdBreakFrameVideoView);
                SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                adAlphaPlayerView3.f153698h = strI;
                if (str2 != null) {
                    adAlphaPlayerView3.f153704q = str2;
                }
                SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                adAlphaPlayerView3.f153700m = i17;
                adAlphaPlayerView3.f153699i = false;
                adAlphaPlayerView3.f153697g = f0Var;
                f0Var.b(1);
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
                SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            }
            AdAlphaPlayerView adAlphaPlayerView4 = snsAdBreakFrameVideoView.mPlayerView;
            if (adAlphaPlayerView4 != null) {
                adAlphaPlayerView4.setOnProgressListener(new g0(snsAdBreakFrameVideoView));
            }
            try {
                AdAlphaPlayerView adAlphaPlayerView5 = snsAdBreakFrameVideoView.mPlayerView;
                if (adAlphaPlayerView5 != null) {
                    adAlphaPlayerView5.d();
                }
                objArr = null;
            } catch (Throwable th6) {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdCoverVideoView", th6.toString(), null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdCoverVideoView", "startPrepare() init end ", objArr);
            SnsMethodCalculate.markEndTimeMs("startPrepare", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
            Object objI = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$prepare$2");
        return f0Var2;
    }
}
