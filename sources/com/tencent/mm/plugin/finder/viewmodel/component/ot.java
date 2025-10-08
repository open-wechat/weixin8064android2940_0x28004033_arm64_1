package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ot extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f127316d;

    /* renamed from: e */
    public final /* synthetic */ bu f127317e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f127318f;

    /* renamed from: g */
    public final /* synthetic */ FrameLayout f127319g;

    /* renamed from: h */
    public final /* synthetic */ Map f127320h;

    /* renamed from: i */
    public final /* synthetic */ boolean f127321i;

    /* renamed from: m */
    public final /* synthetic */ FrameLayout f127322m;

    /* renamed from: n */
    public final /* synthetic */ long f127323n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot(bu buVar, c75.s0 s0Var, FrameLayout frameLayout, Map map, boolean z16, FrameLayout frameLayout2, long j16, Continuation continuation) {
        super(2, continuation);
        this.f127317e = buVar;
        this.f127318f = s0Var;
        this.f127319g = frameLayout;
        this.f127320h = map;
        this.f127321i = z16;
        this.f127322m = frameLayout2;
        this.f127323n = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ot(this.f127317e, this.f127318f, this.f127319g, this.f127320h, this.f127321i, this.f127322m, this.f127323n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ot) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bu buVar;
        c75.s0 s0Var;
        Object objAa;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f127316d;
        c75.s0 s0Var2 = this.f127318f;
        bu buVar2 = this.f127317e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hs hsVar = bu.f125889z;
            buVar2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "bindAnimationNPSFlutter, holder = " + s0Var2, null);
            if (buVar2.f125893g != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "bindAnimationNPSFlutter , flutterContainer != null", null);
            } else {
                BaseFinderFeed baseFinderFeedJ4 = buVar2.j4(s0Var2, null);
                if (baseFinderFeedJ4 != null) {
                    try {
                        Context context = s0Var2.f20431e;
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        d05.z zVar = d05.z.f207384a;
                        if (!(context instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        buVar2.f125895i = new es(((f4) zVar.a((AppCompatActivity) context).a(f4.class)).I3(buVar2.getFragment(), baseFinderFeedJ4, s0Var2));
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderNpsSurveyUIC", "getNPSFlutterView, exp=" + th6, null);
                    }
                }
            }
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.service.v4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.plugin.finder.service.v4 v4Var = (com.tencent.mm.plugin.finder.service.v4) mVarC;
            FrameLayout frameLayout = this.f127319g;
            androidx.lifecycle.o lifecycle = buVar2.getActivity().getLifecycle();
            kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
            ji2.j jVar = buVar2.f125894h;
            kotlin.jvm.internal.o.e(jVar, "null cannot be cast to non-null type io.flutter.embedding.engine.plugins.FlutterPlugin");
            List listC = ph5.b0.c(jVar);
            Map map = this.f127320h;
            this.f127316d = 1;
            buVar = buVar2;
            s0Var = s0Var2;
            objAa = v4Var.aa(frameLayout, lifecycle, "nps", (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : listC, (8 & 32) != 0 ? null : map, this);
            if (objAa == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objAa = obj;
            buVar = buVar2;
            s0Var = s0Var2;
        }
        bd0.r1 r1Var = (bd0.r1) objAa;
        boolean z16 = this.f127321i;
        long j16 = this.f127323n;
        FrameLayout frameLayout2 = this.f127319g;
        FrameLayout frameLayout3 = this.f127322m;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "realPopupFlutterSurvey, needFadeIn", null);
            hs hsVar2 = bu.f125889z;
            buVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "pauseVideo", null);
            ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(pp2.f5.class).c(ia0.class))).P3(buVar.getActivity());
            s0Var.l().setDescendantFocusability(262144);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setFillAfter(true);
            bu buVar3 = buVar;
            FrameLayout frameLayout4 = buVar3.f125896m;
            if (frameLayout4 != null) {
                frameLayout4.startAnimation(alphaAnimation);
            }
            frameLayout3.addView(frameLayout2);
            buVar3.f125896m = frameLayout2;
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation2.setDuration(300L);
            alphaAnimation2.setFillAfter(true);
            alphaAnimation2.setAnimationListener(new lt(buVar3, r1Var));
            frameLayout2.startAnimation(alphaAnimation2);
            StringBuilder sb6 = new StringBuilder("realPopupFlutterSurvey-2, feedId = ");
            sb6.append(buVar3.G3(j16));
            sb6.append(", holder=");
            c75.s0 s0Var3 = s0Var;
            sb6.append(buVar3.J3(s0Var3));
            sb6.append(", itemView=");
            View itemView = s0Var3.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            sb6.append(buVar3.K3(itemView));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb6.toString(), null);
        } else {
            bu buVar4 = buVar;
            c75.s0 s0Var4 = s0Var;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", "realPopupFlutterSurvey, do not needFadeIn", null);
            buVar4.f125893g = r1Var;
            frameLayout3.setTranslationY(s0Var4.itemView.getHeight());
            frameLayout3.setVisibility(0);
            frameLayout3.addView(frameLayout2);
            es esVar = buVar4.f125895i;
            if (esVar != null) {
                esVar.b(true);
            }
            ViewPropertyAnimator duration = frameLayout3.animate().translationY(0.0f).setDuration(300L);
            kotlin.jvm.internal.o.f(duration, "setDuration(...)");
            duration.setUpdateListener(new mt(buVar4));
            duration.setListener(new nt(buVar4, frameLayout3));
            duration.start();
            StringBuilder sb7 = new StringBuilder("realPopupFlutterSurvey-1, feedId = ");
            sb7.append(buVar4.G3(j16));
            sb7.append(", holder=");
            sb7.append(buVar4.J3(s0Var4));
            sb7.append(", itemView=");
            View itemView2 = s0Var4.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            sb7.append(buVar4.K3(itemView2));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderNpsSurveyUIC", sb7.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
