package wk2;

/* loaded from: classes3.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f392831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392832e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(b4 b4Var, qd2.m0 m0Var) {
        super(0);
        this.f392831d = b4Var;
        this.f392832e = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 c2Var = this.f392831d.S;
        vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
        if (l1Var != null) {
            l1Var.T(this.f392832e.f335606v);
        }
        return oh5.f0.f319900a;
    }
}
