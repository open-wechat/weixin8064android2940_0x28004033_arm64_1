package pp2;

import java.util.Map;
import wq4.nm2;

/* loaded from: classes4.dex */
public final class f extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public nm2 f329444b = new nm2();

    @Override // rn0.h
    public rn0.h a() {
        f fVar = new f();
        fVar.f329444b = this.f329444b;
        return fVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append(h4.d(this.f329444b));
    }

    @Override // rn0.h
    public void d(Map values, rn0.q qVar) {
        kotlin.jvm.internal.o.g(values, "values");
        this.f329444b = h4.l(".msg.appmsg", values);
    }

    public final nm2 f() {
        return this.f329444b;
    }
}
