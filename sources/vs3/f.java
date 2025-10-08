package vs3;

import android.os.Bundle;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import o20.g;
import ru0.p;

/* loaded from: classes4.dex */
public final class f implements ru0.d {

    /* renamed from: d, reason: collision with root package name */
    public final or4.b f385901d;

    /* renamed from: e, reason: collision with root package name */
    public final String f385902e;

    /* renamed from: f, reason: collision with root package name */
    public final long f385903f;

    /* renamed from: g, reason: collision with root package name */
    public final ru0.e f385904g;

    public f(or4.b bVar, String str, long j16) {
        ((n20.e) ((g) n0.c(g.class))).getClass();
        this.f385904g = p.d();
        this.f385903f = j16;
        this.f385901d = bVar;
        this.f385902e = str;
    }

    @Override // ru0.d
    public boolean m6(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18, Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onGetLocation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
        m2.j("GeoServerRequester", "the onGetLocation is called, the longitude is " + f16, null);
        try {
            SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
            if (Looper.myLooper() != null) {
                ((p) this.f385904g).k(this);
            } else {
                new q3(Looper.getMainLooper()).post(new e(this));
            }
            SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("result", z16);
            bundle2.putDouble("latitude", f17);
            bundle2.putDouble("longitude", f16);
            bundle2.putDouble(TPReportKeys.Common.COMMON_NETWORK_SPEED, d16);
            bundle2.putDouble("accuracy", d17);
            or4.b bVar = this.f385901d;
            if (bVar != null) {
                bVar.CLIENT_CALL(this.f385902e, Long.valueOf(this.f385903f), bundle2);
            }
        } catch (Throwable unused) {
            m2.e("GeoServerRequester", "there is something wrong in onGetLocation", null);
        }
        SnsMethodCalculate.markEndTimeMs("onGetLocation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
        return false;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        SnsMethodCalculate.markStartTimeMs("onGetLocation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
        SnsMethodCalculate.markEndTimeMs("onGetLocation", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
        return false;
    }
}
