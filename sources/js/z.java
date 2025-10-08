package js;

import bv4.n0;
import hu0.g2;
import hu0.i1;
import hu0.j1;

/* loaded from: classes7.dex */
public final class z implements g2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f283399a;

    public z(a0 a0Var) {
        this.f283399a = a0Var;
    }

    @Override // hu0.g2
    public void b(j1 j1Var) {
        if (j1Var != null) {
            if (j1Var.f264993a == i1.f264970i) {
                a0 a0Var = this.f283399a;
                Integer numH = i73.c.h(a0Var, false, 1, null);
                if (numH != null) {
                    numH.intValue();
                    xv.x xVar = (xv.x) n0.c(xv.x.class);
                    dm.l lVar = j1Var.f264996d;
                    String str = lVar != null ? lVar.field_mediaId : null;
                    if (str == null) {
                        str = "";
                    }
                    ((wv.f) xVar).fa(str);
                    numH.intValue();
                    return;
                }
                if (a0Var.f268039f == i73.o.f268064g) {
                    dm.f fVar = j1Var.f264997e;
                    float f16 = fVar != null ? fVar.field_finishedLength : 0.0f;
                    if (fVar != null) {
                        Long lValueOf = Long.valueOf(fVar.field_toltalLength);
                        Long l16 = lValueOf.longValue() != 0 ? lValueOf : null;
                        if (l16 != null) {
                            float fLongValue = l16.longValue();
                            if (f16 < fLongValue) {
                                a0Var.H(((f16 / fLongValue) * 50.0f) + 40.0f, true);
                            }
                        }
                    }
                }
            }
        }
    }
}
