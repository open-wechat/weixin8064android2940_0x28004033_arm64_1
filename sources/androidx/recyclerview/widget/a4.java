package androidx.recyclerview.widget;

/* loaded from: classes12.dex */
public class a4 {

    /* renamed from: a, reason: collision with root package name */
    public final t0.b f7641a = new t0.b();

    /* renamed from: b, reason: collision with root package name */
    public final t0.f f7642b = new t0.f();

    public void a(h3 h3Var, j2 j2Var) {
        t0.b bVar = this.f7641a;
        y3 y3VarA = (y3) bVar.getOrDefault(h3Var, null);
        if (y3VarA == null) {
            y3VarA = y3.a();
            bVar.put(h3Var, y3VarA);
        }
        y3VarA.f7984c = j2Var;
        y3VarA.f7982a |= 8;
    }

    public final j2 b(h3 h3Var, int i16) {
        y3 y3Var;
        j2 j2Var;
        t0.b bVar = this.f7641a;
        int iE = bVar.e(h3Var);
        if (iE >= 0 && (y3Var = (y3) bVar.j(iE)) != null) {
            int i17 = y3Var.f7982a;
            if ((i17 & i16) != 0) {
                int i18 = i17 & (~i16);
                y3Var.f7982a = i18;
                if (i16 == 4) {
                    j2Var = y3Var.f7983b;
                } else {
                    if (i16 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    j2Var = y3Var.f7984c;
                }
                if ((i18 & 12) == 0) {
                    bVar.i(iE);
                    y3Var.f7982a = 0;
                    y3Var.f7983b = null;
                    y3Var.f7984c = null;
                    ((f4.f) y3.f7981d).b(y3Var);
                }
                return j2Var;
            }
        }
        return null;
    }

    public void c(h3 h3Var) {
        y3 y3Var = (y3) this.f7641a.getOrDefault(h3Var, null);
        if (y3Var == null) {
            return;
        }
        y3Var.f7982a &= -2;
    }

    public void d(h3 h3Var) {
        t0.f fVar = this.f7642b;
        int iE = fVar.e();
        while (true) {
            iE--;
            if (iE < 0) {
                break;
            }
            if (h3Var == fVar.f(iE)) {
                Object[] objArr = fVar.f360051f;
                Object obj = objArr[iE];
                Object obj2 = t0.f.f360048h;
                if (obj != obj2) {
                    objArr[iE] = obj2;
                    fVar.f360049d = true;
                }
            }
        }
        y3 y3Var = (y3) this.f7641a.remove(h3Var);
        if (y3Var != null) {
            y3Var.f7982a = 0;
            y3Var.f7983b = null;
            y3Var.f7984c = null;
            ((f4.f) y3.f7981d).b(y3Var);
        }
    }
}
