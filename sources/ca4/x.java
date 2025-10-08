package ca4;

import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.matrix.traffic.TrafficPlugin;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import rd5.t0;

/* loaded from: classes11.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static TrafficPlugin f21445a = null;

    /* renamed from: b, reason: collision with root package name */
    public static ui.a f21446b = null;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f21447c = false;

    /* renamed from: d, reason: collision with root package name */
    public static volatile boolean f21448d = false;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f21449e = true;

    /* renamed from: f, reason: collision with root package name */
    public static final DateFormat f21450f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.CHINA);

    /* renamed from: g, reason: collision with root package name */
    public static long f21451g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static int f21452h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static boolean f21453i = w4.z(a3.f181960a);

    /* renamed from: j, reason: collision with root package name */
    public static boolean f21454j = false;

    /* renamed from: k, reason: collision with root package name */
    public static int f21455k = 0;

    /* renamed from: l, reason: collision with root package name */
    public static long f21456l = 0;

    /* renamed from: m, reason: collision with root package name */
    public static long f21457m = 0;

    /* renamed from: n, reason: collision with root package name */
    public static String f21458n = null;

    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(int r29) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ca4.x.a(int):void");
    }

    public static void b() {
        if (f21454j) {
            f21456l += f21457m;
            if (f21453i || !AppExplicitBackgroundOwner.INSTANCE.isBackground() || (f21457m < 20971520 && f21456l < 314572800)) {
                f21455k = 0;
                f21456l = 0L;
                return;
            }
            int i16 = f21455k + 1;
            f21455k = i16;
            if (i16 >= 10) {
                ql3.f.INSTANCE.c(24883, com.tencent.mm.app.z.f51272c, "kill-self", Long.valueOf(f21456l), f21458n, 110, f21450f.format(new Date()), r4.G().getString("webview_url_prefs_url", null), String.valueOf(f21457m), com.tencent.mm.sdk.platformtools.z.f182620e);
                m2.s("MatrixTrafficCollector", "Try to kill self after 30s, because current process cost too much mobile traffic at background.", null);
                ((t0) t0.f344539d).j(new x$$b(), 30000L);
            }
            m2.j("MatrixTrafficCollector", "unsafeCount=%d, totalTraffic=%d, currentTraffic=%d", Integer.valueOf(f21455k), Long.valueOf(f21456l), Long.valueOf(f21457m));
            if (f21455k == 1) {
                f21458n = f21450f.format(new Date());
            }
        }
    }
}
