package jr0;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f283039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z7 z7Var) {
        super(0);
        this.f283039d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        z7 z7Var = this.f283039d;
        return new kr0.e(new WeakReference(z7Var), z7Var.f283121x);
    }
}
