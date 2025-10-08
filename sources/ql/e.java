package ql;

import android.media.AudioManager;
import android.text.format.Time;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.f3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.HashSet;
import java.util.Set;
import nt0.w1;
import rg0.j1;

/* loaded from: classes9.dex */
public class e {

    /* renamed from: b, reason: collision with root package name */
    public static final Set f337860b;

    /* renamed from: c, reason: collision with root package name */
    public static final Time f337861c;

    /* renamed from: a, reason: collision with root package name */
    public boolean f337862a;

    static {
        HashSet hashSet = new HashSet();
        f337860b = hashSet;
        hashSet.add("readerapp");
        hashSet.add("blogapp");
        hashSet.add("newsapp");
        f337861c = new Time();
    }

    public static boolean f(StringBuilder sb6) {
        boolean zH = ho.b.h();
        int ringerMode = ((AudioManager) a3.f181960a.getSystemService("audio")).getRingerMode();
        if (ringerMode == 0) {
            zH = false;
        }
        if (sb6 != null) {
            sb6.append("ShakeMode=");
            sb6.append(zH);
            sb6.append("; ");
            sb6.append("RingMode=");
            sb6.append(ringerMode);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is Shake Mode: %B, System AudioManager Mode: %d", Boolean.valueOf(zH), Integer.valueOf(ringerMode));
        }
        return zH;
    }

    public static boolean h() {
        Time time = f337861c;
        time.setToNow();
        if (ho.b.n(time.hour, time.minute, a3.f181960a)) {
            return false;
        }
        m2.s("MicroMsg.Notification.Silent.Handle", "no shake & sound notification during background deactive time", null);
        return true;
    }

    public static boolean i(StringBuilder sb6) {
        boolean zB = ho.b.b();
        if (sb6 != null) {
            sb6.append("SoundMode=");
            sb6.append(zB);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is Sound Mode: %B", Boolean.valueOf(zB));
        }
        return zB;
    }

    public final boolean a(boolean[] zArr, boolean z16) {
        boolean z17 = !z16;
        zArr[0] = zArr[0] & z16;
        zArr[1] = z16 & zArr[1];
        return z17;
    }

    public final boolean b(String str, StringBuilder sb6) {
        boolean zContains = ((HashSet) f3.f182063a).contains("keep_chatting_silent" + str);
        if (sb6 != null) {
            sb6.append("SoundLocked=");
            sb6.append(zContains);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is Sound NOT Lock: %b", Boolean.valueOf(zContains));
        }
        return zContains;
    }

    public boolean c(String str, i8 i8Var, StringBuilder sb6) {
        boolean z16 = false;
        if (ho.l.d(str)) {
            if (!(i8Var == null ? false : i8Var.v2(w1.s()))) {
                z16 = true;
            }
        }
        if (sb6 != null) {
            sb6.append("MustMute=");
            sb6.append(z16);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is NOT Must Mute: %B", Boolean.valueOf(!z16));
        }
        return z16;
    }

    public boolean d(int i16, StringBuilder sb6) {
        boolean z16 = (i16 & 2) != 0;
        if (sb6 != null) {
            sb6.append("ServiceRequestShake=");
            sb6.append(z16);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is Service Request Shake: %B", Boolean.valueOf(z16));
        }
        return z16;
    }

    public boolean e(int i16, StringBuilder sb6) {
        boolean z16 = (i16 & 2) != 0;
        if (sb6 != null) {
            sb6.append("ServiceRequestSound=");
            sb6.append(z16);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is Service Request Sound: %B", Boolean.valueOf(z16));
        }
        return z16;
    }

    public boolean g(String str, StringBuilder sb6) {
        boolean zContains = ((HashSet) f337860b).contains(str);
        if (sb6 != null) {
            sb6.append("SildeUser=");
            sb6.append(zContains);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is NOT Siler User: %B", Boolean.valueOf(!zContains));
        }
        return zContains;
    }

    public boolean j() {
        try {
            VoipEvent voipEvent = new VoipEvent();
            voipEvent.f52286g.f214525b = 2;
            voipEvent.e();
            return voipEvent.f52287h.f214616b;
        } catch (Exception e16) {
            m2.n("MicroMsg.Notification.Silent.Handle", e16, "", new Object[0]);
            return false;
        }
    }

    public boolean k(int i16, String str, StringBuilder sb6) {
        boolean zBooleanValue = true;
        if (i16 == 50 || i16 == 53) {
            if (ho.l.f(str)) {
                zBooleanValue = ((Boolean) j1.u().d().l(73217, Boolean.TRUE)).booleanValue();
            } else if (ho.l.g(str)) {
                zBooleanValue = ((Boolean) j1.u().d().l(73218, Boolean.TRUE)).booleanValue();
            }
        }
        if (sb6 != null) {
            sb6.append("VoipNeedSound=");
            sb6.append(zBooleanValue);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check is Voip Need Sound: %B", Boolean.valueOf(zBooleanValue));
        }
        return zBooleanValue;
    }

    public boolean l(boolean z16, long j16, StringBuilder sb6) {
        this.f337862a = false;
        if (((HashSet) f3.f182063a).contains("keep_app_silent")) {
            this.f337862a = true;
        } else if (System.currentTimeMillis() > j16 && System.currentTimeMillis() < j16 + 5000) {
            this.f337862a = z16;
        }
        if (sb6 != null) {
            sb6.append("RefreshSilent=");
            sb6.append(this.f337862a);
            sb6.append("; ");
        } else {
            m2.j("MicroMsg.Notification.Silent.Handle", "check Refresh Keep is NOT Silent: %B", Boolean.valueOf(!this.f337862a));
        }
        return this.f337862a;
    }
}
