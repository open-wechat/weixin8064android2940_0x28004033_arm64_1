package dd0;

import android.animation.ValueAnimator;
import com.tencent.pigeon.flutter_pag.PAGViewListenerApi;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ t f210142d;

    /* renamed from: e */
    public final /* synthetic */ long f210143e;

    public f(t tVar, long j16) {
        this.f210142d = tVar;
        this.f210143e = j16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        t tVar = this.f210142d;
        PAGViewListenerApi pAGViewListenerApi = tVar.f210183l;
        kotlin.jvm.internal.o.d(pAGViewListenerApi);
        pAGViewListenerApi.onAnimationUpdate(this.f210143e, e.f210141d);
        tVar.f210186o = animation.getCurrentPlayTime();
        Object animatedValue = tVar.f210187p.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        double dFloatValue = ((Float) animatedValue).floatValue();
        if (tVar.f210185n == dFloatValue) {
            return;
        }
        tVar.f210185n = dFloatValue;
        q2 q2Var = tVar.f210195x;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        tVar.f210195x = kotlinx.coroutines.l.d(tVar.f210192u, tVar.f210193v, null, new l(tVar, dFloatValue, null), 2, null);
    }
}
