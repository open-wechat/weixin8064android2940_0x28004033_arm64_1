package s72;

import android.content.Context;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.convert.view.FinderLiveFeedToastView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.qa;

/* loaded from: classes2.dex */
public final class m5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e6 f353137d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f353138e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(e6 e6Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f353137d = e6Var;
        this.f353138e = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m5(this.f353137d, this.f353138e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m5 m5Var = (m5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderLiveFeedToastView finderLiveFeedToastView;
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        e6 e6Var = this.f353137d;
        c75.s0 s0Var = e6Var.f369882d.f369890i;
        if (s0Var == null || (context = s0Var.f20431e) == null) {
            finderLiveFeedToastView = null;
        } else {
            finderLiveFeedToastView = new FinderLiveFeedToastView(context);
            finderLiveFeedToastView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            String string = context.getString(R.string.lod);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            finderLiveFeedToastView.setTitle(string);
            String string2 = context.getString(R.string.loc);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            finderLiveFeedToastView.setDesc(string2);
            finderLiveFeedToastView.setDescClickListener(new j5(e6Var, finderLiveFeedToastView, context));
        }
        FinderLiveFeedToastView finderLiveFeedToastView2 = finderLiveFeedToastView;
        if (finderLiveFeedToastView2 != null) {
            e6Var.getClass();
            AnimationSet animationSet = new AnimationSet(false);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, ((Number) ((oh5.n) e6Var.f352916i).getValue()).intValue(), 0.0f);
            translateAnimation.setDuration(300L);
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            animationSet.addAnimation(alphaAnimation);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            AnimationSet animationSet2 = new AnimationSet(false);
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setDuration(300L);
            animationSet2.addAnimation(alphaAnimation2);
            f4 f4Var = new f4(finderLiveFeedToastView2, animationSet, animationSet2, e6Var.f352915h, new l5(e6Var, this.f353138e));
            o4 o4Var = (o4) e6Var.A3(o4.class);
            if (o4Var != null) {
                o4Var.S3(f4Var);
            }
            e6Var.f352917m = true;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.f434477y2, ph5.c1.k(new oh5.l("liveId", e6.N3(e6Var)), new oh5.l("feedId", e6.M3(e6Var)), new oh5.l("panel_sence", "1")), null, null, null, null, false, 124, null);
        }
        return oh5.f0.f319900a;
    }
}
