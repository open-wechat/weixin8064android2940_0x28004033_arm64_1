package t8;

import com.tencent.wcdb.core.Database;

/* loaded from: classes15.dex */
public final class m implements n0 {

    /* renamed from: d, reason: collision with root package name */
    public final n0[] f362192d;

    public m(n0[] n0VarArr) {
        this.f362192d = n0VarArr;
    }

    @Override // t8.n0
    public final boolean h(long j16) {
        boolean zH;
        boolean z16 = false;
        do {
            long jM = m();
            if (jM == Long.MIN_VALUE) {
                break;
            }
            zH = false;
            for (n0 n0Var : this.f362192d) {
                if (n0Var.m() == jM) {
                    zH |= n0Var.h(j16);
                }
            }
            z16 |= zH;
        } while (zH);
        return z16;
    }

    @Override // t8.n0
    public final long l() {
        long jMin = Long.MAX_VALUE;
        for (n0 n0Var : this.f362192d) {
            long jL = n0Var.l();
            if (jL != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jL);
            }
        }
        if (jMin == Database.DictDefaultMatchValue) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // t8.n0
    public final long m() {
        long jMin = Long.MAX_VALUE;
        for (n0 n0Var : this.f362192d) {
            long jM = n0Var.m();
            if (jM != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jM);
            }
        }
        if (jMin == Database.DictDefaultMatchValue) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }
}
