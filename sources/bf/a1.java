package bf;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class a1 extends gi5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f14852b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(Object obj, c1 c1Var) {
        super(obj);
        this.f14852b = c1Var;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        t21.h hVar = (t21.h) obj2;
        if (kotlin.jvm.internal.o.b((t21.h) obj, hVar) || hVar.f360317a == null) {
            return;
        }
        c1 c1Var = this.f14852b;
        c1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new x0(c1Var, hVar));
        c1 c1Var2 = this.f14852b;
        p0 p0Var = new p0(c1Var2);
        Iterator it = c1Var2.f14867c.iterator();
        while (it.hasNext()) {
            p0Var.invoke(it.next());
        }
        Iterator it5 = this.f14852b.f14868d.iterator();
        while (it5.hasNext()) {
            p0Var.invoke(it5.next());
        }
        di5.a aVar = this.f14852b.f14869e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
