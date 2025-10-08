package um;

import hl.i1;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f374248d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var) {
        super(0);
        this.f374248d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new i1(this.f374248d.getRootView());
    }
}
