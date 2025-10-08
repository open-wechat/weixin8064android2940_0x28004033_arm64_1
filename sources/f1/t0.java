package f1;

/* loaded from: classes12.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f225306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(c5 c5Var) {
        super(1);
        this.f225306d = c5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.z it = (o2.z) obj;
        kotlin.jvm.internal.o.g(it, "it");
        d5 d5Var = this.f225306d.f224979g;
        if (d5Var != null) {
            d5Var.f225007c = it;
        }
        return oh5.f0.f319900a;
    }
}
