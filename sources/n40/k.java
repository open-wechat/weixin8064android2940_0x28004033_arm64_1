package n40;

import ah0.v;
import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rd5.t0;
import rg0.j1;
import rw.u;
import vi0.d0;
import vi0.i1;
import vi0.j0;
import vi0.n1;
import vi0.y0;

@cv4.b
/* loaded from: classes7.dex */
public final class k extends w implements o40.i {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f308653d = new HashMap();

    public yi0.c aa() {
        String[] strArr = yi0.e.f437026f;
        j1.i();
        j1.b().c();
        if (yi0.e.f437027g == null) {
            yi0.e.f437027g = new yi0.e(j1.u().f345459f);
        }
        return yi0.e.f437027g;
    }

    public void da(String currentTalker) {
        kotlin.jvm.internal.o.g(currentTalker, "currentTalker");
    }

    public void fa(long j16, String roomId, nh0.a aVar) {
        kotlin.jvm.internal.o.g(roomId, "roomId");
        Integer num = (Integer) this.f308653d.get(Long.valueOf(j16));
        if (num == null || num.intValue() != 1) {
            if (aVar != null) {
                aVar.a(j16, 0);
            }
        } else if (aVar != null) {
            aVar.a(j16, num.intValue());
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        StringBuilder sb6 = new StringBuilder("#onAccountInitialized isLowDevice=");
        d0 d0Var = d0.f381965a;
        sb6.append(d0.f381966b);
        m2.j("MicroMsg.LiveLogicFeatureService", sb6.toString(), null);
        ((t0) t0.f344539d).g(j.f308652d);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            bv4.m mVarC = n0.c(u.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((tw.a) u.e5((u) mVarC, null, 1, null)).b().f367401e = n1.f382071d;
            vi0.t0 t0Var = vi0.t0.f382084a;
            v.J(null, j0.f382040d);
            i1 i1Var = i1.f382029a;
            v.J(null, y0.f382121d);
        }
    }
}
