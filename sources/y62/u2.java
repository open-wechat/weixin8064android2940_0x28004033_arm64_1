package y62;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f431875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RectF f431876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y2 f431877f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(RectF rectF, y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f431876e = rectF;
        this.f431877f = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u2 u2Var = new u2(this.f431876e, this.f431877f, continuation);
        u2Var.f431875d = obj;
        return u2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u2 u2Var = (u2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.y0.g((kotlinx.coroutines.x0) this.f431875d);
        float fCenterY = this.f431876e.centerY();
        com.tencent.mm.plugin.finder.assist.j8 j8Var = com.tencent.mm.plugin.finder.assist.j8.f96799a;
        int iA = j8Var.a();
        y2 y2Var = this.f431877f;
        int i16 = (iA - y2Var.f432209p) / 2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", "start Anim centerY: " + fCenterY + " targetCenterY: " + i16, null);
        float f16 = (float) i16;
        if (fCenterY > f16) {
            y2Var.f432208o = f16 - fCenterY;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", "resetanimTranslationY animTranslationY: " + y2Var.f432208o + " target: " + (j8Var.a() - y2Var.f432209p), null);
            float fAbs = Math.abs(y2Var.f432208o);
            int i17 = y2Var.f432209p;
            if (fAbs > i17) {
                y2Var.f432208o = -i17;
            }
            View viewO3 = y2Var.O3();
            if (viewO3 != null && (viewPropertyAnimatorAnimate = viewO3.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(y2Var.f432208o)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(240L)) != null) {
                duration.start();
            }
        }
        return oh5.f0.f319900a;
    }
}
