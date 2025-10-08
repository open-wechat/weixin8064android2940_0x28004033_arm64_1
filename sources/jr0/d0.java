package jr0;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f282504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(WeakReference weakReference) {
        super(0);
        this.f282504d = weakReference;
    }

    @Override // di5.a
    public Object invoke() {
        z7 z7Var = (z7) this.f282504d.get();
        if (z7Var != null) {
            kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new p3(z7Var, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
