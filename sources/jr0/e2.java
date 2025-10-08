package jr0;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f282540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(z7 z7Var) {
        super(0);
        this.f282540d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new kr0.k(new WeakReference(this.f282540d));
    }
}
