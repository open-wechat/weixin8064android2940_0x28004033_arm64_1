package bf4;

import af4.r;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ri3;
import wq4.si3;

/* loaded from: classes10.dex */
public final class g extends i {
    public g(int i16, int i17, Integer num) {
        ri3 ri3Var = new ri3();
        ri3Var.f409071d = i16;
        ri3Var.f409074g = i17;
        ri3Var.f409075h = r.f2940c;
        ri3Var.f409076i = APMidasPayAPI.getMidasPluginVersion();
        if (num != null) {
            ri3Var.f409073f = num.intValue();
        }
        p(ri3Var, new si3(), 6299, "/cgi-bin/micromsg-bin/getwecoinpricelist");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiGetWecoinPriceListRequest: ", null);
    }
}
