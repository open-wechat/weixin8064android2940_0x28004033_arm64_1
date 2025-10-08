package wi;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dh.m;
import eo.r0;
import java.util.Collections;
import java.util.Map;
import tq4.lf;

/* loaded from: classes11.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static Map f392172a = Collections.emptyMap();

    public static void a() {
        String strValueOf;
        try {
            strValueOf = r0.b(Build.FINGERPRINT, ProtocolPackage.ServerEncoding);
        } catch (Throwable unused) {
            strValueOf = String.valueOf(lf.f366626g);
        }
        String string = e().getString("batt_amp_last_fp", null);
        m2.s("MicroMsg.battery.PowerManagerCompat", "checkIfExpired: curr=" + strValueOf + ", last=" + string, null);
        if (strValueOf.equals(string) || TextUtils.isEmpty(strValueOf)) {
            return;
        }
        m2.s("MicroMsg.battery.PowerManagerCompat", "Expired!", null);
        e().clear();
        e().putString("batt_amp_last_fp", strValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(java.lang.String r16, java.lang.String r17, java.lang.String r18, f4.i r19) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wi.i.b(java.lang.String, java.lang.String, java.lang.String, f4.i):void");
    }

    public static Boolean c(Context context) {
        int i16 = e().getInt("batt_amp_micro_pos", 0);
        int i17 = e().getInt("batt_amp_micro_neg", 0);
        if (i17 >= 0 && i16 > i17) {
            return Boolean.TRUE;
        }
        m2.s("MicroMsg.battery.PowerManagerCompat", "isMicroAmp low specs: " + m.h(context) + ", " + i16 + " vs " + i17, null);
        if (m.w(context)) {
            return null;
        }
        long jH = m.h(context);
        if (jH == -1) {
            return null;
        }
        return Boolean.valueOf(jH > ((long) 1000));
    }

    public static Boolean d(Context context) {
        int i16 = e().getInt("batt_amp_uncharge_pos", 0);
        int i17 = e().getInt("batt_amp_uncharge_neg", 0);
        if (i17 >= 0 && i16 > i17) {
            return Boolean.TRUE;
        }
        m2.s("MicroMsg.battery.PowerManagerCompat", "isPositiveInCharge low specs: " + m.h(context) + ", " + i16 + " vs " + i17, null);
        if (m.w(context)) {
            return null;
        }
        long jH = m.h(context);
        if (jH == -1) {
            return null;
        }
        return Boolean.valueOf(jH > 0);
    }

    public static r4 e() {
        return r4.H("MicroMsg.battery.PowerManagerCompat");
    }

    public static long f(long j16, long j17) {
        long j18 = (Math.abs(j16) <= j17 || c(a3.f181960a) == null) ? 1L : 1000L;
        if (j16 > 0 && d(a3.f181960a) != null) {
            j18 *= -1;
        }
        return j16 / j18;
    }
}
