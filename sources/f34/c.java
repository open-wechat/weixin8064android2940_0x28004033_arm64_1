package f34;

import aa0.r;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import rd5.t0;
import z90.m;
import z90.n;

/* loaded from: classes8.dex */
public final class c extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f225776e = "MBJsApiSetDownloadingSpeed";

    @Override // l23.c0
    public String f() {
        return "setDownloadingSpeed";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("appId");
        double dOptDouble = data.optDouble(TPReportKeys.Common.COMMON_NETWORK_SPEED);
        m2.j(this.f225776e, "[gameload] setDownloadingSpeed appId:" + strOptString + ",speed:" + dOptDouble, null);
        r rVar = (r) n0.c(r.class);
        o.d(strOptString);
        n nVar = (n) rVar;
        nVar.getClass();
        ((t0) t0.f344539d).h(new m(nVar, strOptString, dOptDouble), "MicroMsg.MagicGameLoadingFeatureService");
        r().invoke(k());
    }
}
