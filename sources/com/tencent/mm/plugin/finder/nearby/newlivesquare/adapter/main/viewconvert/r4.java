package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f114974d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f114975e;

    /* renamed from: f */
    public final /* synthetic */ v4 f114976f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f114977g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f114978h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(ViewGroup viewGroup, v4 v4Var, c75.s0 s0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f114975e = viewGroup;
        this.f114976f = v4Var;
        this.f114977g = s0Var;
        this.f114978h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f114975e, this.f114976f, this.f114977g, this.f114978h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f114974d;
        v4 v4Var = this.f114976f;
        ViewGroup viewGroup = this.f114975e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            viewGroup.animate().cancel();
            viewGroup.setTag(new Integer(2));
            viewGroup.setAlpha(1.0f);
            viewGroup.setTranslationY(0.0f);
            viewGroup.animate().alpha(0.0f).setDuration(300L).start();
            viewGroup.animate().translationY(v4Var.f115040g).setDuration(300L);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup.animate();
            kotlin.jvm.internal.o.f(viewPropertyAnimatorAnimate, "animate(...)");
            this.f114974d = 1;
            if (v4.n(v4Var, viewPropertyAnimatorAnimate, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c75.s0 s0Var = this.f114977g;
        kotlinx.coroutines.x0 x0Var = s0Var.f20430d;
        boolean z16 = x0Var != null && kotlinx.coroutines.y0.h(x0Var);
        boolean z17 = s0Var.itemView.isShown() && s0Var.itemView.isAttachedToWindow();
        v4Var.p("excutePromotingViewVisible launch PROMOTING_VIEW_OUTING isActive: " + z16 + " isAttachShow: " + z17);
        if (z16 && z17) {
            viewGroup.animate().setListener(null);
            viewGroup.setVisibility(8);
            md2.k4.f304092a.M2("ShopProductItemConvert", "promotingView out anim end!");
            viewGroup.setTag(new Integer(0));
            di5.a aVar2 = this.f114978h;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
