package m42;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(g1 g1Var) {
        super(0);
        this.f302371d = g1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new r(new WeakReference(this.f302371d));
    }
}
