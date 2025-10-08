package lb2;

import android.view.animation.AccelerateDecelerateInterpolator;
import oh5.f0;
import v72.i0;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f297372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar) {
        super(0);
        this.f297372d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f297372d;
        sVar.f297379h.f379760d.animate().cancel();
        i0 i0Var = sVar.f297379h;
        i0Var.f379759c.animate().translationY(sVar.f297381m).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new m(sVar)).start();
        i0Var.f379760d.animate().translationY(sVar.f297382n + r3).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
        return f0.f319900a;
    }
}
