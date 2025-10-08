package u0;

import v0.k2;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f368593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k2 k2Var) {
        super(0);
        this.f368593d = k2Var;
    }

    @Override // di5.a
    public Object invoke() {
        k2 k2Var = this.f368593d;
        Object objB = k2Var.b();
        d0 d0Var = d0.Visible;
        return Boolean.valueOf(objB == d0Var || k2Var.d() == d0Var);
    }
}
