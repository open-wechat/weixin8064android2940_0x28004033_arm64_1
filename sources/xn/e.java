package xn;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class e extends f8 {
    public e(f fVar, long j16, String str) {
        super(j16, str);
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() throws InterruptedException {
        while (true) {
            String strV = x8.V(a3.f181960a, Process.myPid());
            if (strV != null) {
                return strV;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e16) {
                m2.n("MicroMsg.ProfileFactoryImpl", e16, "", new Object[0]);
            }
        }
    }
}
