package ah1;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class n1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f3431a;

    public n1(di5.p pVar) {
        this.f3431a = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (!fVar.b() && fVar.f66521b == 0) {
            fVar.f66521b = Integer.MIN_VALUE;
        }
        Integer numValueOf = Integer.valueOf(fVar.f66521b);
        LinkedList encs = ((ug1.g) fVar.f66523d).f372787d;
        kotlin.jvm.internal.o.f(encs, "encs");
        return (oh5.f0) this.f3431a.invoke(numValueOf, encs);
    }
}
