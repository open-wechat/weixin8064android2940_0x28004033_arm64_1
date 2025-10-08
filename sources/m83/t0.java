package m83;

import android.view.Surface;

/* loaded from: classes13.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f303505d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var) {
        super(1);
        this.f303505d = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q83.g it = (q83.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Surface surface = it.f333688i;
        v0 v0Var = this.f303505d;
        if (surface != null) {
            v0Var.setBitmapBackgroundRenderTarget(surface);
        }
        it.f333687h = new s0(v0Var, it);
        return oh5.f0.f319900a;
    }
}
