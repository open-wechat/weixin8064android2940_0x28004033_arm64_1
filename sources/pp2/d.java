package pp2;

import java.util.Map;
import wq4.m52;

/* loaded from: classes4.dex */
public final class d extends rn0.h {

    /* renamed from: b */
    public m52 f329419b = new m52();

    @Override // rn0.h
    public rn0.h a() {
        d dVar = new d();
        dVar.f329419b = this.f329419b;
        return dVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append(h4.j(this.f329419b));
    }

    @Override // rn0.h
    public void d(Map values, rn0.q content) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        this.f329419b = h4.s(".msg.appmsg", values);
    }

    public final m52 f() {
        return this.f329419b;
    }
}
