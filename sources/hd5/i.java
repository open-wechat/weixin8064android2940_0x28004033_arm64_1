package hd5;

import com.tencent.soter.soterserver.SoterExtraParam;
import gd5.q;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class i implements Runnable {
    public i(j jVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            id5.c cVar = j.f260715l;
            if (cVar == null) {
                gd5.h.b("Soter.SoterCoreTreble", "soter: updateExtraParam fail, mSoterService is null", new Object[0]);
                return;
            }
            SoterExtraParam soterExtraParamD = ((id5.a) cVar).d("fingerprint_type");
            if (soterExtraParamD != null) {
                Object obj = soterExtraParamD.f201940d;
                if (obj instanceof Integer) {
                    gd5.h.c("Soter.SoterCoreTreble", "soter: updateExtraParam finger type:%s", (Integer) obj);
                    q.a("fingerprint_type", obj);
                }
            }
            SoterExtraParam soterExtraParamD2 = ((id5.a) j.f260715l).d("fingerprint_hardware_position");
            if (soterExtraParamD2 != null) {
                Object obj2 = soterExtraParamD2.f201940d;
                if (obj2 instanceof Integer[]) {
                    gd5.h.c("Soter.SoterCoreTreble", "soter: updateExtraParam finger pos:%s", Arrays.toString((Integer[]) obj2));
                    q.a("fingerprint_hardware_position", obj2);
                }
            }
        } catch (Exception e16) {
            gd5.h.d("Soter.SoterCoreTreble", e16, "soter: getExtraParam fail1");
            gd5.i.b(101, "SoterService aidl: getExtraParam.", e16);
        }
    }
}
