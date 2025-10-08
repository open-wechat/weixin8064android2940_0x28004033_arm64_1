package jr0;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(z7 z7Var) {
        super(0);
        this.f282665d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new kr0.i(new WeakReference(this.f282665d));
    }
}
