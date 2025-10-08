package d35;

/* loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(l2 l2Var) {
        super(0);
        this.f207995d = l2Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            l2 l2Var = this.f207995d;
            androidx.recyclerview.widget.c2 adapter = l2Var.N3().k().getAdapter();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(l2Var.f207919o);
            }
        }
        return oh5.f0.f319900a;
    }
}
