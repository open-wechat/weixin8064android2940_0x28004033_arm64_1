package com.tencent.mm.xcompat.recyclerview.widget;

/* loaded from: classes12.dex */
public class l2 {

    /* renamed from: a, reason: collision with root package name */
    public final t0.n f201194a = new t0.n();

    /* renamed from: b, reason: collision with root package name */
    public final t0.f f201195b = new t0.f();

    public void a(y1 y1Var, a1 a1Var) {
        t0.n nVar = this.f201194a;
        j2 j2VarA = (j2) nVar.getOrDefault(y1Var, null);
        if (j2VarA == null) {
            j2VarA = j2.a();
            nVar.put(y1Var, j2VarA);
        }
        j2VarA.f201175c = a1Var;
        j2VarA.f201173a |= 8;
    }

    public final a1 b(y1 y1Var, int i16) {
        j2 j2Var;
        a1 a1Var;
        t0.n nVar = this.f201194a;
        int iE = nVar.e(y1Var);
        if (iE >= 0 && (j2Var = (j2) nVar.j(iE)) != null) {
            int i17 = j2Var.f201173a;
            if ((i17 & i16) != 0) {
                int i18 = i17 & (~i16);
                j2Var.f201173a = i18;
                if (i16 == 4) {
                    a1Var = j2Var.f201174b;
                } else {
                    if (i16 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    a1Var = j2Var.f201175c;
                }
                if ((i18 & 12) == 0) {
                    nVar.i(iE);
                    j2Var.f201173a = 0;
                    j2Var.f201174b = null;
                    j2Var.f201175c = null;
                    ((f4.f) j2.f201172d).b(j2Var);
                }
                return a1Var;
            }
        }
        return null;
    }

    public void c(y1 y1Var) {
        j2 j2Var = (j2) this.f201194a.getOrDefault(y1Var, null);
        if (j2Var == null) {
            return;
        }
        j2Var.f201173a &= -2;
    }

    public void d(y1 y1Var) {
        t0.f fVar = this.f201195b;
        int iE = fVar.e();
        while (true) {
            iE--;
            if (iE < 0) {
                break;
            }
            if (y1Var == fVar.f(iE)) {
                Object[] objArr = fVar.f360051f;
                Object obj = objArr[iE];
                Object obj2 = t0.f.f360048h;
                if (obj != obj2) {
                    objArr[iE] = obj2;
                    fVar.f360049d = true;
                }
            }
        }
        j2 j2Var = (j2) this.f201194a.remove(y1Var);
        if (j2Var != null) {
            j2Var.f201173a = 0;
            j2Var.f201174b = null;
            j2Var.f201175c = null;
            ((f4.f) j2.f201172d).b(j2Var);
        }
    }
}
