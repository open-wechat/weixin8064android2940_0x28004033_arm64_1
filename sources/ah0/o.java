package ah0;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import oh5.f0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f3281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f3282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f3283f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(g0 g0Var, androidx.lifecycle.y yVar, k0 k0Var) {
        super(0);
        this.f3281d = g0Var;
        this.f3282e = yVar;
        this.f3283f = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f3281d.observe(this.f3282e, this.f3283f);
        ((t0) t0.f344539d).B(new n(this.f3281d, this.f3282e, this.f3283f));
        return f0.f319900a;
    }
}
