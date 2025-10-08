package bf4;

import af4.r;
import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.a05;
import wq4.zz4;

/* loaded from: classes10.dex */
public final class h extends i {
    public h(zz4 request) {
        o.g(request, "request");
        request.f416522o = r.f2940c;
        request.f416524q = APMidasPayAPI.getMidasPluginVersion();
        p(request, new a05(), 6242, "/cgi-bin/micromsg-bin/preparewecoinrecharge");
        m2.j("MicroMsg.CommonWeCoinCgi", "CgiPrepareWecoinRechargeRequest: requestID: " + request.f416514d + ", productID:  " + request.f416515e, null);
    }
}
