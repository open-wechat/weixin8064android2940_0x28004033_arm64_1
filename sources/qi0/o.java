package qi0;

import android.content.Intent;
import com.tencent.mm.live.core.mini.LiveForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a */
    public static final o f337218a = new o();

    /* renamed from: b */
    public static boolean f337219b;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi0.o.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void b() {
        boolean z16;
        m2.j("MicroMsg.LiveMiniNotificationHelper", "unBindForegroundServiceIfNeed, isBindForegroundService:" + f337219b, null);
        if (eo.h.c(26) && f337219b) {
            try {
                Intent intent = new Intent();
                intent.setClass(a3.f181960a, LiveForegroundService.class);
                a3.f181960a.stopService(intent);
                z16 = true;
            } catch (Exception e16) {
                m2.n("MicroMsg.LiveMiniNotificationHelper", e16, "unBind foreground service error: %s", e16.getMessage());
                z16 = false;
            }
            if (z16) {
                f337219b = false;
            }
        }
    }
}
