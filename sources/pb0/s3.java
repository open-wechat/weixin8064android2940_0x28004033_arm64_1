package pb0;

import android.graphics.Color;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.regex.Pattern;

@cv4.b(dependencies = {j2.class})
/* loaded from: classes7.dex */
public class s3 extends bv4.w implements qb0.g0 {
    public String aa(String str, String str2) {
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        if (!com.tencent.mm.storage.d3.d4(str2)) {
            return str;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
        String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
        return x8.K0(strNa) ? str : strNa;
    }

    public String da(String str, String str2) {
        String str3;
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        if (!com.tencent.mm.storage.d3.d4(str2)) {
            return str;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
        String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
        if (x8.K0(strNa)) {
            str3 = "";
        } else {
            str3 = "@" + strNa;
        }
        return str + str3;
    }

    public int fa(String str, String str2) {
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        if (oj.C() && !x8.K0(str2)) {
            str = str2;
        }
        if (x8.K0(str)) {
            return -1;
        }
        if (str.contains("#")) {
            return Color.parseColor(str);
        }
        long jU = x8.U(str, -1L);
        if (jU >= 0) {
            return Color.parseColor(String.format("#%08x", Long.valueOf(jU)));
        }
        return -1;
    }

    public int ga() {
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("OpenIMC2BPayTransferMeueGrayscaleStatus", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBaseUtil ", "getUnionTransferGrayscaleStatus:%d", Integer.valueOf(iB));
        return iB;
    }

    public void ma(String str, String str2, String str3, String str4, int i16, int i17) {
        i13.h.f266208a = str;
        i13.h.f266209b = str3;
        i13.h.f266210c = str4;
        i13.h.f266211d = i16;
        i13.h.f266212e = i17;
        i13.h.f266213f = str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeExposureReport", "setData\uff1aopenId %s, coverId: %s bizName:%s", str, str4, str2);
    }

    public boolean sa(String str) {
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        long jG0 = ((wx0.j) ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).aa()).G0(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBaseUtil ", "showUnionTransferSessionEntry:%d", Long.valueOf(jG0));
        return (jG0 & 8) > 0;
    }
}
