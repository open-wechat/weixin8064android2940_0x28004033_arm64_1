package qb4;

/* loaded from: classes6.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f335385d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(di5.q qVar) {
        super(1);
        this.f335385d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.vlog.model.z it = (com.tencent.mm.plugin.vlog.model.z) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ah0.v.V(new t0(this.f335385d, it));
        return oh5.f0.f319900a;
    }
}
