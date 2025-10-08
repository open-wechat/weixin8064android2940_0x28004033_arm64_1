package pp2;

import java.util.Map;
import wq4.om2;

/* loaded from: classes7.dex */
public final class g extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public om2 f329451b = new om2();

    @Override // rn0.h
    public rn0.h a() {
        g gVar = new g();
        gVar.f329451b = this.f329451b;
        return gVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append(h4.e(this.f329451b));
    }

    @Override // rn0.h
    public void d(Map values, rn0.q qVar) {
        kotlin.jvm.internal.o.g(values, "values");
        this.f329451b = h4.o(".msg.appmsg", values);
    }

    public final om2 f() {
        return this.f329451b;
    }
}
