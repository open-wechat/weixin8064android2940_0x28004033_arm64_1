package s72;

import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import wq4.an0;
import wq4.b36;

/* loaded from: classes2.dex */
public final class i3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f353011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ an0 f353012f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f353013g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(n3 n3Var, an0 an0Var, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f353011e = n3Var;
        this.f353012f = an0Var;
        this.f353013g = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i3(this.f353011e, this.f353012f, this.f353013g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ViewGroup viewGroup;
        an0 an0Var;
        b36 b36Var;
        ViewGroup viewGroup2;
        b36 b36Var2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator viewPropertyAnimatorAnimate4;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353010d;
        an0 an0Var2 = this.f353012f;
        n3 n3Var = this.f353011e;
        int integer = 0;
        ViewGroup viewGroup3 = this.f353013g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            viewGroup = viewGroup3;
            long jC = kc.c() - n3Var.f353160r;
            an0Var = an0Var2;
            long integer2 = ((an0Var2 == null || (b36Var = (b36) an0Var2.getCustom(5)) == null) ? 0 : b36Var.getInteger(0)) * 1000;
            com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "start job, delayShowMs:" + integer2 + ", elapseTime:" + jC, null);
            long j16 = integer2 - jC;
            if (j16 > 0) {
                this.f353010d = 1;
                if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                viewGroup2 = viewGroup3;
                com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "gone 5", null);
                if (viewGroup2 != null && (viewPropertyAnimatorAnimate4 = viewGroup2.animate()) != null) {
                    viewPropertyAnimatorAnimate4.cancel();
                }
                if (viewGroup2 != null && (viewPropertyAnimatorAnimate3 = viewGroup2.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate3.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction = duration2.withEndAction(new h3(viewGroup2))) != null) {
                    viewPropertyAnimatorWithEndAction.start();
                }
                n3Var.f353168z = true;
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            viewGroup = viewGroup3;
            an0Var = an0Var2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "show 5", null);
        viewGroup2 = viewGroup;
        if (viewGroup != null) {
            viewGroup2.setVisibility(0);
        }
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(0.0f);
        }
        if (viewGroup2 != null && (viewPropertyAnimatorAnimate2 = viewGroup2.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        if (viewGroup2 != null && (viewPropertyAnimatorAnimate = viewGroup2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
            duration.start();
        }
        if (an0Var != null && (b36Var2 = (b36) an0Var.getCustom(5)) != null) {
            integer = b36Var2.getInteger(1);
        }
        long j17 = integer * 1000;
        if (j17 > 0) {
            this.f353010d = 2;
            if (kotlinx.coroutines.j1.b(j17, this) == aVar) {
                return aVar;
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "gone 5", null);
            if (viewGroup2 != null) {
                viewPropertyAnimatorAnimate4.cancel();
            }
            if (viewGroup2 != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
            n3Var.f353168z = true;
        }
        return oh5.f0.f319900a;
    }
}
