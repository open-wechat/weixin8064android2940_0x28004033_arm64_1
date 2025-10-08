package com.tencent.mm.plugin.normsg;

import cd3.e0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.InetAddress;
import rg0.j1;

/* loaded from: classes11.dex */
public class f implements Runnable {
    public f(u uVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (j1.a()) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = a3.f181960a.getApplicationInfo().sourceDir;
                byte[] bArrM = com.tencent.mm.normsg.j.m(j1.b().h());
                byte[] bArrN = com.tencent.mm.normsg.j.n(j1.b().h());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String string = String.format("<k25>%s</k25>", e0.a(bArrM, 0, bArrM.length));
                if (bArrN != null) {
                    if (bArrN.length == 8) {
                        byte b16 = bArrN[0];
                        bArrN[0] = bArrN[3];
                        bArrN[3] = b16;
                        byte b17 = bArrN[1];
                        bArrN[1] = bArrN[2];
                        bArrN[2] = b17;
                        byte b18 = bArrN[4];
                        bArrN[4] = bArrN[7];
                        bArrN[7] = b18;
                        byte b19 = bArrN[5];
                        bArrN[5] = bArrN[6];
                        bArrN[6] = b19;
                        string = string + String.format("<k28>%s</k28><k29>%s</k29>", e0.a(bArrN, 0, 4), e0.a(bArrN, 4, 8));
                    } else {
                        string = string + String.format("<k27>%s</k27>", e0.a(bArrN, 0, bArrN.length));
                    }
                }
                try {
                    String hostAddress = InetAddress.getByName(w9.a(R.string.fy9)).getHostAddress();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(string);
                    Object[] objArr = new Object[1];
                    boolean z16 = x8.f182599a;
                    if (hostAddress == null) {
                        hostAddress = "";
                    }
                    objArr[0] = hostAddress;
                    sb6.append(String.format("<k32>%s</k32>", objArr));
                    string = sb6.toString();
                } catch (Exception e16) {
                    boolean z17 = x8.f182599a;
                    m2.e("MicroMsg.NormsgSourceImpl", "exception:%s", c4.c(e16));
                }
                m2.j("MicroMsg.NormsgSourceImpl", "checkSoftType2 [time: " + jCurrentTimeMillis2 + ", value: " + string + "]", null);
                j1.u().d().w(79, string);
            } catch (Exception e17) {
                m2.n("MicroMsg.NormsgSourceImpl", e17, "Failed checkSoftType2.", new Object[0]);
            }
        }
    }

    public String toString() {
        return super.toString() + "|checkSoftTypeExtra";
    }
}
