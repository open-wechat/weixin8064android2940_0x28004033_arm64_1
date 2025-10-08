package v1;

import kotlin.jvm.internal.m0;

/* loaded from: classes12.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.o f377770d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j1.o oVar) {
        super(2);
        this.f377770d = oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t acc = (t) obj;
        t element = (s) obj2;
        kotlin.jvm.internal.o.g(acc, "acc");
        kotlin.jvm.internal.o.g(element, "element");
        if (element instanceof j) {
            di5.q qVar = ((j) element).f377768d;
            m0.e(qVar, 3);
            int i16 = t.f377779a1;
            p pVar = p.f377778d;
            j1.o oVar = this.f377770d;
            element = m.c(oVar, (t) qVar.invoke(pVar, oVar, 0));
        }
        return acc.p(element);
    }
}
