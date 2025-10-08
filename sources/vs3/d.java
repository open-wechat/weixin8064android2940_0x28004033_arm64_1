package vs3;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.ArrayMap;
import bv3.g0;
import bv4.n0;
import com.tencent.mm.plugin.sns.model.t;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import h70.j;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import pp4.b0;
import pp4.u;
import rx3.m;

/* loaded from: classes4.dex */
public final class d implements t, b0 {

    /* renamed from: a, reason: collision with root package name */
    public final Reference f385894a;

    /* renamed from: b, reason: collision with root package name */
    public final c f385895b;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f385897d;

    /* renamed from: e, reason: collision with root package name */
    public String f385898e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f385899f = new a(this);

    /* renamed from: c, reason: collision with root package name */
    public final q3 f385896c = new q3(Looper.getMainLooper());

    public d(Context context, c cVar) {
        this.f385894a = new WeakReference(context);
        this.f385895b = cVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        if (obj instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) obj;
                bundle.setClassLoader(d.class.getClassLoader());
                int i16 = 0;
                boolean zB = c2.b(bundle, "result", false);
                double dN = g0.n(bundle, "latitude", 0.0d);
                double dN2 = g0.n(bundle, "longitude", 0.0d);
                double dN3 = g0.n(bundle, "accuracy", 0.0d);
                double dN4 = g0.n(bundle, TPReportKeys.Common.COMMON_NETWORK_SPEED, 0.0d);
                if (!zB) {
                    i16 = 2;
                }
                d(i16, zB ? "get_location:ok" : "get_location:failed", dN, dN2, dN4, dN3);
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
    }

    public final void c(int i16, String str, double d16, double d17, double d18, double d19) {
        SnsMethodCalculate.markStartTimeMs("doCallback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        try {
            if (!this.f385897d) {
                this.f385897d = true;
                if (this.f385895b != null) {
                    ArrayMap arrayMap = new ArrayMap();
                    arrayMap.put("ret", Integer.valueOf(i16));
                    arrayMap.put("err_msg", str);
                    if (i16 == 0) {
                        arrayMap.put("latitude", Double.valueOf(d16));
                        arrayMap.put("longitude", Double.valueOf(d17));
                        arrayMap.put(TPReportKeys.Common.COMMON_NETWORK_SPEED, Double.valueOf(d18));
                        arrayMap.put("accuracy", Double.valueOf(d19));
                    }
                    ((m) this.f385895b).a(arrayMap);
                }
                this.f385896c.removeCallbacks(this.f385899f);
            }
        } catch (Throwable unused) {
            m2.e("GeoClientRequester", "the do Callback has something wrong", null);
        }
        SnsMethodCalculate.markEndTimeMs("doCallback", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
    }

    public final void d(int i16, String str, double d16, double d17, double d18, double d19) {
        SnsMethodCalculate.markStartTimeMs("doCallbackInUIThread", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        if (Looper.getMainLooper() == Looper.myLooper()) {
            c(i16, str, d16, d17, d18, d19);
        } else {
            this.f385896c.post(new b(this, i16, str, d16, d17, d18, d19));
        }
        SnsMethodCalculate.markEndTimeMs("doCallbackInUIThread", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
    }

    public final boolean e() {
        SnsMethodCalculate.markStartTimeMs("requestPermission", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        Context context = (Context) this.f385894a.get();
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("requestPermission", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
            return false;
        }
        ((g70.f) ((j) n0.c(j.class))).getClass();
        if (u.d(context, "android.permission.ACCESS_FINE_LOCATION", true)) {
            SnsMethodCalculate.markEndTimeMs("requestPermission", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
            return true;
        }
        ((g70.f) ((j) n0.c(j.class))).getClass();
        u.j(context, 1, this, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, null, null);
        SnsMethodCalculate.markEndTimeMs("requestPermission", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:5:0x000d, B:7:0x0012, B:10:0x0018, B:12:0x001d, B:15:0x0029, B:16:0x0034), top: B:20:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #0 {all -> 0x004b, blocks: (B:5:0x000d, B:7:0x0012, B:10:0x0018, B:12:0x001d, B:15:0x0029, B:16:0x0034), top: B:20:0x000d }] */
    @Override // pp4.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRequestPermissionsResult(int r13, java.lang.String[] r14, int[] r15) {
        /*
            r12 = this;
            java.lang.String r14 = "onRequestPermissionsResult"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoClientRequester"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r14, r0)
            r1 = 1
            if (r13 != r1) goto L4b
            if (r15 == 0) goto L1b
            int r13 = r15.length     // Catch: java.lang.Throwable -> L4b
            r2 = 0
            r3 = r2
        L10:
            if (r3 >= r13) goto L1b
            r4 = r15[r3]     // Catch: java.lang.Throwable -> L4b
            if (r4 == 0) goto L18
            r1 = r2
            goto L1b
        L18:
            int r3 = r3 + 1
            goto L10
        L1b:
            if (r1 == 0) goto L34
            java.lang.String r13 = r12.f385898e     // Catch: java.lang.Throwable -> L4b
            java.lang.String r15 = "start"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r15, r0)     // Catch: java.lang.Throwable -> L4b
            if (r13 != 0) goto L29
            java.lang.String r13 = ""
        L29:
            com.tencent.mm.plugin.sns.model.AdLandingPagesProxy r1 = com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.getInstance()     // Catch: java.lang.Throwable -> L4b
            r1.geoLocation(r13, r12)     // Catch: java.lang.Throwable -> L4b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r15, r0)     // Catch: java.lang.Throwable -> L4b
            goto L4b
        L34:
            java.lang.String r13 = "doCallbackWithoutPermission"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r13, r0)     // Catch: java.lang.Throwable -> L4b
            r2 = 1
            java.lang.String r3 = "get_location:no_permission"
            r4 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r1 = r12
            r1.d(r2, r3, r4, r6, r8, r10)     // Catch: java.lang.Throwable -> L4b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r13, r0)     // Catch: java.lang.Throwable -> L4b
        L4b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vs3.d.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
