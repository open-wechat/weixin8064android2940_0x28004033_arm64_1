package qh2;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.BroadcastNearbyTabStruct;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.f0;
import nt0.kc;

/* loaded from: classes9.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f337101a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static String f337102b = "";

    public static void c(u uVar, String str, String str2, String str3, String str4, long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, long j36, int i16, Object obj) {
        String string;
        long j37;
        String userName = (i16 & 1) != 0 ? "" : str;
        String country = (i16 & 2) != 0 ? "" : str2;
        String city = (i16 & 4) != 0 ? "" : str3;
        String district = (i16 & 8) != 0 ? "" : str4;
        long j38 = (i16 & 16) != 0 ? 0L : j16;
        long j39 = (i16 & 64) != 0 ? 0L : j18;
        long j46 = (i16 & 128) != 0 ? 0L : j19;
        long j47 = (i16 & 256) != 0 ? 0L : j26;
        long j48 = (i16 & 512) != 0 ? 0L : j27;
        long j49 = (i16 & 1024) != 0 ? 0L : j28;
        long j56 = (i16 & 2048) != 0 ? 0L : j29;
        long j57 = (i16 & 4096) != 0 ? 0L : j36;
        uVar.getClass();
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(country, "country");
        kotlin.jvm.internal.o.g(city, "city");
        kotlin.jvm.internal.o.g(district, "district");
        BroadcastNearbyTabStruct broadcastNearbyTabStruct = new BroadcastNearbyTabStruct();
        if (TextUtils.isEmpty(f337102b)) {
            String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
            if (strYa == null) {
                strYa = "";
            }
            f337102b = strYa;
        }
        long j58 = j47;
        long j59 = j46;
        broadcastNearbyTabStruct.f52748d = broadcastNearbyTabStruct.b("sessionid", f337102b, true);
        broadcastNearbyTabStruct.f52749e = broadcastNearbyTabStruct.b("contextid", x.f337127b, true);
        broadcastNearbyTabStruct.f52750f = broadcastNearbyTabStruct.b("clickTabContextid", x.f337130e, true);
        long j66 = 0;
        broadcastNearbyTabStruct.f52751g = 0L;
        broadcastNearbyTabStruct.f52758n = broadcastNearbyTabStruct.b("nearby_username", userName, true);
        broadcastNearbyTabStruct.f52760p = broadcastNearbyTabStruct.b("country", country, true);
        broadcastNearbyTabStruct.f52759o = broadcastNearbyTabStruct.b("city", city, true);
        try {
            string = wk5.n0.y(district, " - ", false) ? district.subSequence(wk5.n0.I(district, " - ", 0, false, 6, null) + 3, district.length()).toString() : "";
        } catch (Throwable th6) {
            th = th6;
            string = "";
        }
        try {
        } catch (Throwable th7) {
            th = th7;
            m2.e("NearbyPersonReporter", th.toString(), null);
            broadcastNearbyTabStruct.f52752h = j66;
            broadcastNearbyTabStruct.f52753i = broadcastNearbyTabStruct.b("district", string, true);
            broadcastNearbyTabStruct.f52754j = j38;
            broadcastNearbyTabStruct.f52755k = j17;
            broadcastNearbyTabStruct.f52756l = kc.c();
            broadcastNearbyTabStruct.f52757m = j39;
            broadcastNearbyTabStruct.f52761q = j59;
            broadcastNearbyTabStruct.f52762r = j58;
            broadcastNearbyTabStruct.f52763s = j48;
            broadcastNearbyTabStruct.f52764t = j49;
            broadcastNearbyTabStruct.f52765u = j56;
            broadcastNearbyTabStruct.f52766v = j57;
            broadcastNearbyTabStruct.k();
            broadcastNearbyTabStruct.n();
        }
        if (!wk5.n0.y(district, "\u516c\u91cc", false)) {
            if (wk5.n0.y(district, "\u7c73", false)) {
                j37 = Long.parseLong(district.subSequence(0, wk5.n0.I(district, "\u7c73", 0, false, 6, null)).toString());
            }
            broadcastNearbyTabStruct.f52752h = j66;
            broadcastNearbyTabStruct.f52753i = broadcastNearbyTabStruct.b("district", string, true);
            broadcastNearbyTabStruct.f52754j = j38;
            broadcastNearbyTabStruct.f52755k = j17;
            broadcastNearbyTabStruct.f52756l = kc.c();
            broadcastNearbyTabStruct.f52757m = j39;
            broadcastNearbyTabStruct.f52761q = j59;
            broadcastNearbyTabStruct.f52762r = j58;
            broadcastNearbyTabStruct.f52763s = j48;
            broadcastNearbyTabStruct.f52764t = j49;
            broadcastNearbyTabStruct.f52765u = j56;
            broadcastNearbyTabStruct.f52766v = j57;
            broadcastNearbyTabStruct.k();
            broadcastNearbyTabStruct.n();
        }
        j37 = Long.parseLong(district.subSequence(0, wk5.n0.I(district, "\u516c\u91cc", 0, false, 6, null)).toString()) * 1000;
        j66 = j37;
        broadcastNearbyTabStruct.f52752h = j66;
        broadcastNearbyTabStruct.f52753i = broadcastNearbyTabStruct.b("district", string, true);
        broadcastNearbyTabStruct.f52754j = j38;
        broadcastNearbyTabStruct.f52755k = j17;
        broadcastNearbyTabStruct.f52756l = kc.c();
        broadcastNearbyTabStruct.f52757m = j39;
        broadcastNearbyTabStruct.f52761q = j59;
        broadcastNearbyTabStruct.f52762r = j58;
        broadcastNearbyTabStruct.f52763s = j48;
        broadcastNearbyTabStruct.f52764t = j49;
        broadcastNearbyTabStruct.f52765u = j56;
        broadcastNearbyTabStruct.f52766v = j57;
        broadcastNearbyTabStruct.k();
        broadcastNearbyTabStruct.n();
    }

    public final void a(int i16) {
        long j16 = 3;
        switch (i16) {
            case 1:
                j16 = 1;
                break;
            case 2:
                j16 = 2;
                break;
            case 4:
                j16 = 4;
                break;
            case 5:
                j16 = 5;
                break;
            case 6:
                j16 = 6;
                break;
        }
        c(this, null, null, null, null, 0L, 3L, j16, 0L, 0L, 0L, 0L, 0L, 0L, 8095, null);
    }

    public final void b(long j16) {
        c(this, "", null, null, null, 0L, j16, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 8158, null);
    }
}
