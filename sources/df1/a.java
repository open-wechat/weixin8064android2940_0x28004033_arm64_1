package df1;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;
import oy1.e;
import vn.c;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: a */
    public static String f210904a;

    /* renamed from: b */
    public static boolean f210905b;

    /* renamed from: c */
    public static int f210906c;

    /* renamed from: d */
    public static String f210907d;

    /* renamed from: e */
    public static long f210908e;

    public static final void a() {
        long j16 = f210908e;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        String str = z.f182616a;
        c cVar = v1.f384935c;
        int iSa = cVar.f384739t;
        if (iSa == -1) {
            iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_audio_bluetooth_forbid_use_sco_refresh_time, 50);
        }
        if (jElapsedRealtime > iSa * 1000) {
            int iSa2 = cVar.f384737s;
            if (iSa2 == -1) {
                iSa2 = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_audio_bluetooth_forbid_use_sco_strategy, 1);
            }
            if (iSa2 == 1) {
                m2.j("MicroMsg.BluetoothMgr", "refresh forbidden time", null);
                pf1.c.f326872d = true;
            }
        }
        f210906c = 0;
    }
}
