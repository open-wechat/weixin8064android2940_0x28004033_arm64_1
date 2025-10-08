package hv4;

import ah0.v;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.w4;
import ha0.f;
import hv4.k;
import kotlin.jvm.internal.o;

@cv4.b
/* loaded from: classes11.dex */
public final class k extends w implements ha0.e {

    /* renamed from: e */
    public static final TelephonyManager f265353e;

    /* renamed from: f */
    public static final AudioManager f265354f;

    /* renamed from: h */
    public static final int f265356h;

    /* renamed from: i */
    public static int f265357i;

    /* renamed from: n */
    public static int f265359n;

    /* renamed from: o */
    public static int f265360o;

    /* renamed from: p */
    public static ha0.f f265361p;

    /* renamed from: d */
    public static final k f265352d = new k();

    /* renamed from: g */
    public static final int[] f265355g = new int[2];

    /* renamed from: m */
    public static final q3 f265358m = new q3("getSignalStrength");

    /* renamed from: q */
    public static final oh5.g f265362q = oh5.h.a(h.f265350d);

    /* renamed from: r */
    public static final oh5.g f265363r = oh5.h.a(i.f265351d);

    static {
        int i16 = 2;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.tencent.mm.telephony.feature.TelephonyFeatureService$NetChangedBroadcastReceiver
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.g(context, "context");
                o.g(intent, "intent");
                if (o.b(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
                    k.f265352d.getClass();
                    f fVar = k.f265361p;
                    if (fVar != null) {
                        fVar.b(intent);
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        a3.f181960a.registerReceiver(broadcastReceiver, intentFilter);
        Object systemService = a3.f181960a.getSystemService("phone");
        o.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        f265353e = (TelephonyManager) systemService;
        Object systemService2 = a3.f181960a.getSystemService("audio");
        o.e(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        f265354f = (AudioManager) systemService2;
        Object systemService3 = a3.f181960a.getSystemService("connectivity");
        o.e(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService3).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            try {
                m2.j("MicroMsg.TelephonyFeatureService", "getNetType: %s %s", Integer.valueOf(activeNetworkInfo.getType()), Integer.valueOf(activeNetworkInfo.getSubtype()));
                int i17 = 4;
                if (activeNetworkInfo.getType() == 1) {
                    i16 = i17;
                } else if (activeNetworkInfo.getType() == 9) {
                    i16 = 7;
                } else if (activeNetworkInfo.getType() == 0) {
                    int subtype = activeNetworkInfo.getSubtype();
                    switch (subtype) {
                        case 0:
                            i17 = 2;
                            break;
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                            i17 = 1;
                            break;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            i17 = 3;
                            break;
                        case 13:
                        case 18:
                        case 19:
                            i17 = 5;
                            break;
                        case 20:
                            i17 = 6;
                            break;
                    }
                    m2.j("MicroMsg.TelephonyFeatureService", "steve: subType:%s, getMobileType(2G/3G/4G/...): %s ", Integer.valueOf(subtype), Integer.valueOf(i17));
                    i16 = i17;
                }
            } catch (NullPointerException e16) {
                m2.n("MicroMsg.TelephonyFeatureService", e16, "", new Object[0]);
            }
        }
        f265356h = i16;
        v.V(e.f265349d);
    }

    public final void aa(int i16) {
        int[] iArr = f265355g;
        if (i16 != 4) {
            if (i16 != 5) {
                return;
            }
            f265359n += iArr[0];
            f265360o++;
            m2.j("MicroMsg.TelephonyFeatureService", "mSignalStrength 4G" + iArr[0] + " and index is " + f265360o, null);
            return;
        }
        if (w4.y(a3.f181960a)) {
            try {
                iArr[1] = v0.f182545a.h();
            } catch (Exception unused) {
                iArr[1] = 0;
                m2.j("MicroMsg.TelephonyFeatureService", "error happened in get wifi info", null);
            }
            f265359n += iArr[1];
            f265360o++;
            m2.j("MicroMsg.TelephonyFeatureService", "mSignalStrength WIFI " + iArr[1] + " and index is " + f265360o, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean da() {
        /*
            r4 = this;
            r0 = 31
            boolean r0 = eo.h.a(r0)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L15
            android.telephony.TelephonyManager r0 = hv4.k.f265353e
            if (r0 == 0) goto L13
            int r0 = r0.getCallState()
            goto L35
        L13:
            r0 = r2
            goto L35
        L15:
            android.media.AudioManager r0 = hv4.k.f265354f
            if (r0 == 0) goto L21
            int r3 = r0.getMode()
            if (r3 != r1) goto L21
            r3 = r1
            goto L22
        L21:
            r3 = r2
        L22:
            if (r3 == 0) goto L26
            r0 = r1
            goto L35
        L26:
            r3 = 2
            if (r0 == 0) goto L31
            int r0 = r0.getMode()
            if (r0 != r3) goto L31
            r0 = r1
            goto L32
        L31:
            r0 = r2
        L32:
            if (r0 == 0) goto L13
            r0 = r3
        L35:
            if (r0 == 0) goto L38
            goto L39
        L38:
            r1 = r2
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: hv4.k.da():boolean");
    }
}
