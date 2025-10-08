package bk2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u0 f16786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var) {
        super(0);
        this.f16786d = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new s0(new WeakReference(this.f16786d));
    }
}
