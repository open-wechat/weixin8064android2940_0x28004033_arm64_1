package po4;

import android.text.format.Time;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.h;
import rg0.m;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a */
    public static String f329279a = "";

    /* renamed from: b */
    public static String f329280b = "";

    /* renamed from: c */
    public static String f329281c = "";

    /* renamed from: d */
    public static long f329282d;

    public static String a() {
        if (x8.K0(f329279a)) {
            f329279a = m.w().getString("message_channel_id", "message_channel_new_id");
        }
        return f329279a;
    }

    public static String b() {
        boolean z16;
        if (h.c(26)) {
            Time time = new Time();
            time.setToNow();
            if (ho.b.n(time.hour, time.minute, a3.f181960a)) {
                z16 = false;
            } else {
                m2.s("MicroMsg.NotificationHelper", "no shake & sound notification during background deactive time", null);
                z16 = true;
            }
            if (z16) {
                return "message_dnd_mode_channel_id";
            }
        }
        return a();
    }
}
