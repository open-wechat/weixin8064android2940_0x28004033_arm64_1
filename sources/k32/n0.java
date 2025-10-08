package k32;

import pp2.xa;
import wq4.qs2;
import wq4.ta2;

/* loaded from: classes7.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f286033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f286034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xa f286035f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String str, di5.l lVar, xa xaVar) {
        super(3);
        this.f286033d = str;
        this.f286034e = lVar;
        this.f286035f = xaVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        qs2 resp = (qs2) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g((String) obj2, "<anonymous parameter 1>");
        ta2 ta2Var = new ta2();
        ta2Var.set(3, resp.getString(3));
        if (this.f286033d == null) {
            this.f286034e.invoke(ta2Var);
        } else {
            ah0.v.V(m0.f286031d);
            u0.b(q0.f286042e, this.f286033d, ta2Var, this.f286035f, false, false, 24, null);
        }
        return oh5.f0.f319900a;
    }
}
