package a1;

import j1.e4;
import j1.k3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class a0 {

    /* renamed from: a */
    public final androidx.compose.foundation.lazy.layout.d f107a;

    /* renamed from: b */
    public final List f108b;

    /* renamed from: c */
    public androidx.compose.foundation.lazy.layout.c f109c;

    /* renamed from: d */
    public final Map f110d;

    public a0(androidx.compose.foundation.lazy.layout.d list, List headerIndexes, ji5.k nearestItemsRange) {
        Map map;
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(headerIndexes, "headerIndexes");
        kotlin.jvm.internal.o.g(nearestItemsRange, "nearestItemsRange");
        this.f107a = list;
        this.f108b = headerIndexes;
        int i16 = nearestItemsRange.f280342d;
        if (!(i16 >= 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.compose.foundation.lazy.layout.b0 b0Var = (androidx.compose.foundation.lazy.layout.b0) list;
        int iMin = Math.min(nearestItemsRange.f280343e, b0Var.f6070c - 1);
        if (iMin < i16) {
            map = ph5.q0.f327432d;
        } else {
            HashMap map2 = new HashMap();
            int iA = androidx.compose.foundation.lazy.layout.e.a(list, i16);
            while (i16 <= iMin) {
                androidx.compose.foundation.lazy.layout.c cVar = (androidx.compose.foundation.lazy.layout.c) ((ArrayList) b0Var.f6069b).get(iA);
                di5.l lVar = ((m) cVar.f6073c).f261a;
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
        this.f110d = map;
    }

    public final void a(g scope, int i16, j1.o oVar, int i17) {
        kotlin.jvm.internal.o.g(scope, "scope");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1922528915);
        androidx.compose.foundation.lazy.layout.c cVarB = b(i16);
        ((m) cVarB.f6073c).f263c.E(scope, Integer.valueOf(i16 - cVarB.f6071a), y0Var, Integer.valueOf(i17 & 14));
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new z(this, scope, i16, i17);
    }

    public final androidx.compose.foundation.lazy.layout.c b(int i16) {
        androidx.compose.foundation.lazy.layout.c cVar = this.f109c;
        if (cVar != null) {
            int i17 = cVar.f6072b;
            int i18 = cVar.f6071a;
            if (i16 < i17 + i18 && i18 <= i16) {
                return cVar;
            }
        }
        androidx.compose.foundation.lazy.layout.d dVar = this.f107a;
        kotlin.jvm.internal.o.g(dVar, "<this>");
        androidx.compose.foundation.lazy.layout.c cVar2 = (androidx.compose.foundation.lazy.layout.c) ((ArrayList) ((androidx.compose.foundation.lazy.layout.b0) dVar).f6069b).get(androidx.compose.foundation.lazy.layout.e.a(dVar, i16));
        this.f109c = cVar2;
        return cVar2;
    }
}
