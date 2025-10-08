package b1;

import j1.e4;
import j1.k3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class b0 {

    /* renamed from: a */
    public final androidx.compose.foundation.lazy.layout.d f10595a;

    /* renamed from: b */
    public final boolean f10596b;

    /* renamed from: c */
    public androidx.compose.foundation.lazy.layout.c f10597c;

    /* renamed from: d */
    public final Map f10598d;

    public b0(androidx.compose.foundation.lazy.layout.d intervals, boolean z16, ji5.k nearestItemsRange) {
        Map map;
        kotlin.jvm.internal.o.g(intervals, "intervals");
        kotlin.jvm.internal.o.g(nearestItemsRange, "nearestItemsRange");
        this.f10595a = intervals;
        this.f10596b = z16;
        int i16 = nearestItemsRange.f280342d;
        if (!(i16 >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.compose.foundation.lazy.layout.b0 b0Var = (androidx.compose.foundation.lazy.layout.b0) intervals;
        int iMin = Math.min(nearestItemsRange.f280343e, b0Var.f6070c - 1);
        if (iMin < i16) {
            map = ph5.q0.f327432d;
        } else {
            HashMap map2 = new HashMap();
            int iA = androidx.compose.foundation.lazy.layout.e.a(intervals, i16);
            while (i16 <= iMin) {
                androidx.compose.foundation.lazy.layout.c cVar = (androidx.compose.foundation.lazy.layout.c) ((ArrayList) b0Var.f6069b).get(iA);
                di5.l lVar = ((j) cVar.f6073c).f10707a;
                int i17 = cVar.f6072b;
                int i18 = cVar.f6071a;
                if (lVar != null) {
                    int i19 = i16 - i18;
                    if (i19 == i17) {
                        iA++;
                    } else {
                        map2.put(lVar.invoke(Integer.valueOf(i19)), Integer.valueOf(i16));
                        i16++;
                    }
                } else {
                    iA++;
                    i16 = i18 + i17;
                }
            }
            map = map2;
        }
        this.f10598d = map;
    }

    public final void a(int i16, j1.o oVar, int i17) {
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-405085610);
        androidx.compose.foundation.lazy.layout.c cVarB = b(i16);
        ((j) cVarB.f6073c).f10710d.E(y.f10858a, Integer.valueOf(i16 - cVarB.f6071a), y0Var, 6);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new a0(this, i16, i17);
    }

    public final androidx.compose.foundation.lazy.layout.c b(int i16) {
        androidx.compose.foundation.lazy.layout.c cVar = this.f10597c;
        if (cVar != null) {
            int i17 = cVar.f6072b;
            int i18 = cVar.f6071a;
            if (i16 < i17 + i18 && i18 <= i16) {
                return cVar;
            }
        }
        androidx.compose.foundation.lazy.layout.d dVar = this.f10595a;
        kotlin.jvm.internal.o.g(dVar, "<this>");
        androidx.compose.foundation.lazy.layout.c cVar2 = (androidx.compose.foundation.lazy.layout.c) ((ArrayList) ((androidx.compose.foundation.lazy.layout.b0) dVar).f6069b).get(androidx.compose.foundation.lazy.layout.e.a(dVar, i16));
        this.f10597c = cVar2;
        return cVar2;
    }
}
