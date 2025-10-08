package ah0;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import oh5.f0;
import rd5.t0;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f3276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f3277e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(g0 g0Var, k0 k0Var) {
        super(0);
        this.f3276d = g0Var;
        this.f3277e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f3276d.observeForever(this.f3277e);
        ((t0) t0.f344539d).B(new l(this.f3276d, this.f3277e));
        return f0.f319900a;
    }
}
