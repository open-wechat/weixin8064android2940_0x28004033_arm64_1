package c3;

import w2.m1;
import w2.n1;

/* loaded from: classes12.dex */
public abstract class g {
    public static final long a(long j16, long j17) {
        int iD;
        int iF = m1.f(j16);
        int iE = m1.e(j16);
        if (m1.f(j17) < m1.e(j16) && m1.f(j16) < m1.e(j17)) {
            if (m1.f(j17) <= m1.f(j16) && m1.e(j16) <= m1.e(j17)) {
                iF = m1.f(j17);
                iE = iF;
            } else {
                if (m1.f(j16) <= m1.f(j17) && m1.e(j17) <= m1.e(j16)) {
                    iD = m1.d(j17);
                } else {
                    if (iF < m1.e(j17) && m1.f(j17) <= iF) {
                        iF = m1.f(j17);
                        iD = m1.d(j17);
                    } else {
                        iE = m1.f(j17);
                    }
                }
                iE -= iD;
            }
        } else if (iE > m1.f(j17)) {
            iF -= m1.d(j17);
            iD = m1.d(j17);
            iE -= iD;
        }
        return n1.a(iF, iE);
    }
}
