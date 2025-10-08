package jr0;

import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f283064d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(z7 z7Var) {
        super(0);
        this.f283064d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new m(new WeakReference(this.f283064d));
    }
}
