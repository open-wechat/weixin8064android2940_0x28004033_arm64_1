package ns1;

import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.game.report.k;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class b {

    /* renamed from: a */
    public static final HashMap f314001a = new HashMap();

    /* renamed from: b */
    public static final List f314002b = new ArrayList();

    /* renamed from: c */
    public static final HashMap f314003c = new HashMap();

    public static int a(Context context) {
        if (w4.p(context)) {
            return 4;
        }
        if (w4.q(context)) {
            return 5;
        }
        int i16 = w4.i(context);
        if (i16 == -1) {
            return 255;
        }
        if (i16 == 0) {
            return 1;
        }
        if (i16 != 5) {
            return i16 != 6 ? 6 : 3;
        }
        return 2;
    }

    public static void b(String str, int i16, int i17, String str2, String str3, String str4, String str5) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        td0.b bVarA = td0.b.a(10737, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis), 1, str, Integer.valueOf(i16), Integer.valueOf(i17), 0, 0, str2, "", str3, Integer.valueOf(a(a3.f181960a)), 0, 1, str4, str5);
        ((com.tencent.mm.game.report.c) td0.a.a()).getClass();
        k.a(bVarA);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(int r26, ns1.c r27) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ns1.b.c(int, ns1.c):void");
    }

    public static void d(String str, long j16, long j17) {
        if (x8.K0(str)) {
            return;
        }
        if ("appid_is_empty".equals(str)) {
            g0.INSTANCE.idkeyStat(860L, j16, j17, false);
        } else {
            iv4.a.a(new a(str, j16, j17));
        }
    }

    public static void e(long j16, int i16) {
        f314001a.put(Long.valueOf(j16), Integer.valueOf(i16));
    }

    public static String f(String str) {
        if (x8.K0(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, rv.f32703b);
        } catch (Exception e16) {
            m2.e("MicroMsg.FileDownloadReportUtil", e16.getMessage(), null);
            return "";
        }
    }
}
