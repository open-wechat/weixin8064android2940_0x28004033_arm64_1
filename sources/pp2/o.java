package pp2;

import java.util.Map;
import wq4.l94;

/* loaded from: classes4.dex */
public final class o extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public l94 f329520b = new l94();

    @Override // rn0.h
    public rn0.h a() {
        o oVar = new o();
        oVar.f329520b = this.f329520b;
        return oVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        sb6.append(h4.i(this.f329520b));
    }

    @Override // rn0.h
    public void d(Map map, rn0.q qVar) {
        this.f329520b = h4.t(".msg.appmsg", map);
    }

    public final l94 f() {
        return this.f329520b;
    }
}
