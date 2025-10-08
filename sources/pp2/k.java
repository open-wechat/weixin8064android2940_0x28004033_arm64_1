package pp2;

import java.util.Map;
import wq4.vm2;

/* loaded from: classes4.dex */
public final class k extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public vm2 f329492b = new vm2();

    @Override // rn0.h
    public rn0.h a() {
        k kVar = new k();
        kVar.f329492b = this.f329492b;
        return kVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        if (h4.b(qVar != null ? qVar.D2 : null, qVar != null ? qVar.A2 : 0) != 2) {
            return;
        }
        sb6.append(h4.a(2, h4.g(this.f329492b)));
    }

    @Override // rn0.h
    public void d(Map values, rn0.q qVar) {
        kotlin.jvm.internal.o.g(values, "values");
        this.f329492b = h4.n(".msg.appmsg.finder.detail", values);
    }

    public final vm2 f() {
        return this.f329492b;
    }
}
