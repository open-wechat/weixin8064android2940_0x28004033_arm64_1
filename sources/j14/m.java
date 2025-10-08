package j14;

import com.tencent.mm.sdk.platformtools.m2;
import i14.g0;
import qd5.m0;

/* loaded from: classes10.dex */
public class m extends m0 {
    @Override // qd5.m0
    public void h(String str, int[] iArr) {
        for (int i16 : iArr) {
            String strD = g0.d(i16);
            m2.j("MicroMsg.SoterTaskInitForWX", "scene: %d, authKeyName: %s", Integer.valueOf(i16), strD);
            md5.d.b().a().put(i16, strD);
        }
    }
}
