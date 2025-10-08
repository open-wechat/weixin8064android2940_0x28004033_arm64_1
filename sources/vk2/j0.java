package vk2;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l1 l1Var) {
        super(0);
        this.f383790d = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        l1 l1Var = this.f383790d;
        l1Var.notifyDataSetChanged();
        ah0.v.T(1000L, new i0(l1Var));
        return oh5.f0.f319900a;
    }
}
