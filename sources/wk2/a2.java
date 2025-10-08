package wk2;

/* loaded from: classes3.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f392778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392779e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(b4 b4Var, qd2.m0 m0Var) {
        super(0);
        this.f392778d = b4Var;
        this.f392779e = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 c2Var = this.f392778d.S;
        vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
        if (l1Var != null) {
            l1Var.T(this.f392779e.f335606v);
        }
        return oh5.f0.f319900a;
    }
}
