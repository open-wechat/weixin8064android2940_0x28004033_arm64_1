package y62;

import android.view.ViewPropertyAnimator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v4 f430515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f430516f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(v4 v4Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f430515e = v4Var;
        this.f430516f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e5(this.f430515e, this.f430516f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430514d;
        v4 v4Var = this.f430515e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v4Var.f431962d.setText(this.f430516f);
            this.f430514d = 1;
            if (kotlinx.coroutines.j1.b(833L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                viewPropertyAnimatorAnimate = v4Var.f431962d.animate();
                if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(500L)) != null) {
                    duration.start();
                }
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        v4Var.f431962d.setVisibility(0);
        v4Var.f431962d.setAlpha(1.0f);
        this.f430514d = 2;
        if (kotlinx.coroutines.j1.b(1292L, this) == aVar) {
            return aVar;
        }
        viewPropertyAnimatorAnimate = v4Var.f431962d.animate();
        if (viewPropertyAnimatorAnimate != null) {
            duration.start();
        }
        return oh5.f0.f319900a;
    }
}
