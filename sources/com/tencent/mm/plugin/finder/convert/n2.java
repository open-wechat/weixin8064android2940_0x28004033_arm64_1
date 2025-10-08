package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class n2 {
    public n2(kotlin.jvm.internal.i iVar) {
    }

    public final oh5.l a(float f16, float f17) {
        o2 o2Var;
        Integer numValueOf = Integer.valueOf(R.dimen.f36482c2);
        Integer numValueOf2 = Integer.valueOf(R.dimen.f36546dr);
        if (f16 <= 0.0f || f17 <= 0.0f) {
            n2 n2Var = o2.f98444g;
            return new oh5.l(numValueOf2, numValueOf);
        }
        float f18 = f16 / f17;
        o2[] o2VarArrValues = o2.values();
        if (o2VarArrValues.length == 0) {
            o2Var = null;
        } else {
            o2 o2Var2 = o2VarArrValues[0];
            int length = o2VarArrValues.length - 1;
            if (length != 0) {
                float fAbs = Math.abs(f18 - o2Var2.f98447d);
                ph5.x0 it = new ji5.k(1, length).iterator();
                while (((ji5.j) it).f280347f) {
                    o2 o2Var3 = o2VarArrValues[it.b()];
                    float fAbs2 = Math.abs(f18 - o2Var3.f98447d);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        o2Var2 = o2Var3;
                        fAbs = fAbs2;
                    }
                }
            }
            o2Var = o2Var2;
        }
        if (o2Var != null) {
            return new oh5.l(Integer.valueOf(o2Var.f98448e), Integer.valueOf(o2Var.f98449f));
        }
        n2 n2Var2 = o2.f98444g;
        return new oh5.l(numValueOf2, numValueOf);
    }
}
