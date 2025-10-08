package ca2;

import android.view.View;
import android.view.ViewPropertyAnimator;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f21279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f21280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f21280e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f21280e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f21279d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f21279d = 1;
            if (j1.b(2500L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j jVar = this.f21280e;
        View view = jVar.f21294i;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(500L)) != null && (listener = duration.setListener(new f(jVar))) != null) {
            listener.start();
        }
        return f0.f319900a;
    }
}
