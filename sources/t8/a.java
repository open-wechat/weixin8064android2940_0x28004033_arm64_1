package t8;

import android.util.Pair;

/* loaded from: classes15.dex */
public abstract class a extends c8.l0 {

    /* renamed from: b */
    public final int f362078b;

    public a(int i16) {
        this.f362078b = i16;
    }

    @Override // c8.l0
    public final int a(Object obj) {
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iIntValue = !(obj2 instanceof Integer) ? -1 : ((Integer) obj2).intValue();
        if (iIntValue == -1) {
            return -1;
        }
        z zVar = (z) this;
        int iA = zVar.f362259c.a(obj3);
        if (iA == -1) {
            return -1;
        }
        return (iIntValue * zVar.f362260d) + iA;
    }

    @Override // c8.l0
    public int c(int i16, int i17) {
        z zVar = (z) this;
        int i18 = zVar.f362261e;
        int i19 = i16 / i18;
        int i26 = i19 * i18;
        int iC = zVar.f362259c.c(i16 - i26, i17 == 2 ? 0 : i17);
        if (iC != -1) {
            return i26 + iC;
        }
        int i27 = i19 + 1;
        return i27 < this.f362078b ? i27 * i18 : i17 == 2 ? 0 : -1;
    }

    @Override // c8.l0
    public final c8.j0 e(int i16, c8.j0 j0Var, boolean z16) {
        z zVar = (z) this;
        int i17 = zVar.f362260d;
        int i18 = i16 / i17;
        int i19 = zVar.f362261e * i18;
        zVar.f362259c.e(i16 - (i17 * i18), j0Var, z16);
        j0Var.f20516c += i19;
        if (z16) {
            j0Var.f20515b = Pair.create(Integer.valueOf(i18), j0Var.f20515b);
        }
        return j0Var;
    }

    @Override // c8.l0
    public final c8.k0 i(int i16, c8.k0 k0Var, boolean z16, long j16) {
        z zVar = (z) this;
        int i17 = zVar.f362261e;
        int i18 = i16 / i17;
        int i19 = i17 * i18;
        int i26 = i18 * zVar.f362260d;
        zVar.f362259c.i(i16 - i19, k0Var, z16, j16);
        k0Var.f20549c += i26;
        k0Var.f20550d += i26;
        return k0Var;
    }
}
