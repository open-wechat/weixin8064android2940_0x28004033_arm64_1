package vc2;

import di5.q;

/* loaded from: classes.dex */
public interface b {
    static /* synthetic */ void k0(b bVar, int i16, long j16, q qVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkRestrictConsumeFaceVerify");
        }
        if ((i17 & 2) != 0) {
            j16 = 0;
        }
        bVar.l0(i16, j16, qVar);
    }

    void a0(uc2.a aVar);

    void l0(int i16, long j16, q qVar);
}
