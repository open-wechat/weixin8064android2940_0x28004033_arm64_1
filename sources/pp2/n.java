package pp2;

import java.util.Map;
import wq4.wm2;

/* loaded from: classes4.dex */
public final class n extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public wm2 f329516b = new wm2();

    @Override // rn0.h
    public rn0.h a() {
        n nVar = new n();
        nVar.f329516b = this.f329516b;
        return nVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append(h4.h(this.f329516b));
    }

    @Override // rn0.h
    public void d(Map values, rn0.q qVar) {
        kotlin.jvm.internal.o.g(values, "values");
        this.f329516b = h4.p(".msg.appmsg", values);
    }

    public final wm2 f() {
        return this.f329516b;
    }
}
