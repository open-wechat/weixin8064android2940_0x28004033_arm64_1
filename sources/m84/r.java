package m84;

import b94.e2;
import b94.m1;
import bv4.n0;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.BaseObjectDef;
import java.util.concurrent.ConcurrentHashMap;
import pa0.z2;
import vj.q8;
import z74.b0;

/* loaded from: classes9.dex */
public final class r extends BaseObject implements m1 {

    /* renamed from: d */
    public final oh5.g f303581d = oh5.h.a(q.f303580d);

    @Override // b94.m1
    public e2 F() {
        return (e2) ((oh5.n) this.f303581d).getValue();
    }

    public final b0 g0() {
        b0 b0Var;
        BaseObjectDef baseObjectDef = (e2) ((oh5.n) this.f303581d).getValue();
        if (baseObjectDef == null || ((do5.n) baseObjectDef).g0() == null) {
            return null;
        }
        if (!((z2) ((q8) n0.c(q8.class))).Ba()) {
            ConcurrentHashMap concurrentHashMap = o74.r.f317237d.G0().f442478n;
            BaseObjectDef baseObjectDef2 = (e2) ((oh5.n) this.f303581d).getValue();
            return (b0) concurrentHashMap.get(baseObjectDef2 != null ? ((do5.n) baseObjectDef2).g0() : null);
        }
        z74.b bVarO0 = o74.r.f317237d.o0();
        BaseObjectDef baseObjectDef3 = (e2) ((oh5.n) this.f303581d).getValue();
        String strG0 = baseObjectDef3 != null ? ((do5.n) baseObjectDef3).g0() : null;
        kotlin.jvm.internal.o.d(strG0);
        synchronized (bVarO0) {
            b0Var = (b0) bVarO0.f442416a.get(strG0);
        }
        return b0Var;
    }
}
