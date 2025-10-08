package dq2;

import com.tencent.mm.sdk.platformtools.m2;
import i14.z;

/* loaded from: classes10.dex */
public class p implements z {
    public p(x xVar) {
    }

    @Override // i14.z
    public void e(int i16, String str) {
        if (i16 == 0 && jd5.b.c()) {
            m2.j("MicroMsg.SoterBiometricPayManager", "init success: %s", Integer.valueOf(i16));
        } else {
            m2.j("MicroMsg.SoterBiometricPayManager", "init failed: %s, %s", Integer.valueOf(i16), str);
        }
    }
}
