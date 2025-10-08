package gb0;

import aw0.b3;
import com.tencent.mm.storage.i8;

@cv4.b
/* loaded from: classes3.dex */
public final class c1 extends bv4.w implements dp4.o {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f237008d = oh5.h.a(b1.f237005d);

    public final boolean aa() {
        return ((Boolean) ((oh5.n) this.f237008d).getValue()).booleanValue();
    }

    public boolean da(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        return b3.u(msgInfo) && ((u40.u) wVar).da(msgInfo, 2) == 4;
    }

    public boolean fa(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        return ((u40.u) wVar).fa(msgInfo, 5) == 3 && ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).da(msgInfo, 5) == 4 && ((Number) ((c) ((dp4.m) bv4.n0.c(dp4.m.class))).ga(msgInfo).f319907d).intValue() != 3;
    }
}
