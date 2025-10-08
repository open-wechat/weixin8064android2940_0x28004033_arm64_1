package pp2;

import java.util.Map;
import wq4.s12;

/* loaded from: classes7.dex */
public final class c extends rn0.h {

    /* renamed from: b */
    public s12 f329411b = new s12();

    @Override // rn0.h
    public rn0.h a() {
        c cVar = new c();
        cVar.f329411b = this.f329411b;
        return cVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append(h4.c(this.f329411b));
    }

    @Override // rn0.h
    public void d(Map values, rn0.q content) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(content, "content");
        this.f329411b = h4.m(".msg.appmsg", values);
    }

    public final s12 f() {
        return this.f329411b;
    }
}
