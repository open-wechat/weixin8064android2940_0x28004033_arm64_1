package j1;

/* loaded from: classes12.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f275704d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f275705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(m2 m2Var, kotlinx.coroutines.q qVar) {
        super(1);
        this.f275704d = m2Var;
        this.f275705e = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m2 m2Var = this.f275704d;
        Object obj2 = m2Var.f275712a;
        kotlinx.coroutines.q qVar = this.f275705e;
        synchronized (obj2) {
            m2Var.f275713b.remove(qVar);
        }
        return oh5.f0.f319900a;
    }
}
