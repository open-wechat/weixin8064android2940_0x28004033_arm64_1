package bf4;

import af4.r;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.i93;
import wq4.j93;

/* loaded from: classes2.dex */
public final class d extends i {
    public d() {
        i93 i93Var = new i93();
        i93Var.f401420d = r.f2940c;
        i93Var.f401421e = APMidasPayAPI.getMidasPluginVersion();
        p(i93Var, new j93(), 6684, "/cgi-bin/micromsg-bin/getmidassdkinfo");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiGetMidasSdkInfoRequest: ", null);
    }
}
