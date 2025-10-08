package qe0;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f335944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f335945e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, b1 b1Var, Continuation continuation) {
        super(2, continuation);
        this.f335944d = vVar;
        this.f335945e = b1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f335944d, this.f335945e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v vVar = this.f335944d;
        vVar.f335969d = false;
        ValueAnimator valueAnimator = vVar.f335968c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vVar.f335968c = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f));
        ValueAnimator valueAnimator2 = vVar.f335968c;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new r(this.f335945e));
        }
        ValueAnimator valueAnimator3 = vVar.f335968c;
        if (valueAnimator3 != null) {
            valueAnimator3.addListener(new s());
        }
        ValueAnimator valueAnimator4 = vVar.f335968c;
        if (valueAnimator4 != null) {
            valueAnimator4.setDuration(300L);
        }
        ValueAnimator valueAnimator5 = vVar.f335968c;
        if (valueAnimator5 != null) {
            valueAnimator5.start();
        }
        return oh5.f0.f319900a;
    }
}
