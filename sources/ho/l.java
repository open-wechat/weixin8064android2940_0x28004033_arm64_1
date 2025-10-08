package ho;

import android.database.Cursor;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.q3;
import dl.x00;
import java.util.HashMap;
import nt0.b2;
import nt0.e2;
import r53.i3;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class l {
    public static int a(String str) {
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        q3VarGa.getClass();
        StringBuilder sb6 = new StringBuilder("select sum(atCount) from rconversation where unReadCount > 0");
        if (!x8.K0(str)) {
            sb6.append(" and username = '");
            sb6.append(str);
            sb6.append("'");
        }
        sb6.append(" and ");
        sb6.append(q3VarGa.Q());
        Cursor cursorA = q3VarGa.f183699d.a(sb6.toString(), null, 2);
        if (cursorA != null) {
            i = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
            cursorA.close();
        }
        return i;
    }

    public static int b() {
        if (j1.a()) {
            return e2.c(1);
        }
        m2.s("MicroMsg.NotificationConfig", "getUnReadMsgCoun, but mmcore not ready", null);
        return 0;
    }

    public static int c() {
        if (j1.a()) {
            return ((HashMap) e2.e(b2.f314099e)).size();
        }
        m2.s("MicroMsg.NotificationConfig", "getUnReadTalkerCount, but mmcore not ready", null);
        return 0;
    }

    public static boolean d(String str) {
        return b2.O(str) || (d3.E4(str) && !b2.G(str)) || (d3.h4(str) && !b2.G(str));
    }

    public static boolean e() {
        return b.r();
    }

    public static boolean f(String str) {
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 1;
        x00Var.f214524a = str;
        voipEvent.e();
        if (voipEvent.f52287h.f214615a == 2) {
            return true;
        }
        int i16 = i8.f183483g2;
        return str.equals("voip_content_video");
    }

    public static boolean g(String str) {
        VoipEvent voipEvent = new VoipEvent();
        x00 x00Var = voipEvent.f52286g;
        x00Var.f214525b = 1;
        x00Var.f214524a = str;
        voipEvent.e();
        if (voipEvent.f52287h.f214615a == 3) {
            return true;
        }
        int i16 = i8.f183483g2;
        return str.equals("voip_content_voice");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0079 A[PHI: r3
  0x0079: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:86:0x0077, B:79:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair h() {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ho.l.h():android.util.Pair");
    }

    public static void i(boolean z16) {
        b.s().edit().putBoolean("settings_shake", z16).commit();
        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsShake: %B", Boolean.valueOf(z16));
    }

    public static void j(boolean z16) {
        b.s().edit().putBoolean("settings_voip_scene_shake", z16).commit();
        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsShakeInVoip: %B", Boolean.valueOf(z16));
    }

    public static void k(boolean z16) {
        b.s().edit().putBoolean("settings_show_detail", z16).commit();
        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsShowDetail: %B", Boolean.valueOf(z16));
    }

    public static void l(boolean z16) {
        b.s().edit().putBoolean("settings_sound", z16).commit();
        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsSound: %B", Boolean.valueOf(z16));
    }

    public static void m(boolean z16) {
        b.s().edit().putBoolean("settings_voip_scene_sound", z16).commit();
        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveIsSoundInVoip: %B", Boolean.valueOf(z16));
    }

    public static void n(boolean z16) {
        b.s().edit().putBoolean("settings_new_msg_notification", z16).commit();
        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveNewMsgNotification: %B", Boolean.valueOf(z16));
    }

    public static void o(boolean z16) {
        b.s().edit().putBoolean("settings_new_voip_msg_notification", z16).commit();
        m2.j("MicroMsg.NotificationConfig", "[NOTIFICATION SETTINGS]double write : saveNewVoIPMsgNotification: %B", Boolean.valueOf(z16));
    }

    public static void p(int i16) {
        b.s().edit().putInt("notification.status.webonline.push.open", i16).commit();
    }
}
