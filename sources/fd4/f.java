package fd4;

import android.bluetooth.BluetoothHeadset;
import android.provider.Settings;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;
import jt.s0;
import nd4.b0;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a */
    public static final f f227957a = new f();

    /* renamed from: b */
    public static int f227958b;

    /* renamed from: c */
    public static boolean f227959c;

    /* renamed from: d */
    public static boolean f227960d;

    /* renamed from: e */
    public static int f227961e;

    /* renamed from: f */
    public static boolean f227962f;

    /* renamed from: g */
    public static g f227963g;

    static {
        f227959c = Settings.Global.getInt(a3.f181960a.getContentResolver(), "bluetooth_voip_state", 0) == 1;
        f227960d = true;
        f227961e = Integer.MAX_VALUE;
        f227963g = g.f227964d;
    }

    public final boolean a() {
        f227959c = Settings.Global.getInt(a3.f181960a.getContentResolver(), "bluetooth_voip_state", 0) == 1;
        m2.j("MicroMsg.VoIPShortCutAnswerHelper", "checkCanUseShortcutAnswer headSetSupported: " + f227959c + ", deviceSupported: " + f227960d + ", checkVoIPShortcutAnswer: " + b0.e() + ", checkVoIPShortcutSupportForManufacture: " + b0.g(), null);
        return f227959c && f227960d && b0.e() && b0.g();
    }

    public final boolean b() {
        f227959c = Settings.Global.getInt(a3.f181960a.getContentResolver(), "bluetooth_voip_state", 0) == 1;
        m2.j("MicroMsg.VoIPShortCutAnswerHelper", "checkCanUseShortcutAnswerILink headSetSupported: " + f227959c + ", deviceSupported: " + f227960d + ", checkVoIPShortcutAnswer: " + b0.e() + ", checkVoIPShortcutSupportForManufacture: " + b0.g(), null);
        return f227959c && f227960d && b0.e() && b0.g();
    }

    public final void c() {
        if (!b0.f()) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called this device not support", null);
            return;
        }
        BluetoothHeadset bluetoothHeadsetMa = ((jk.g) ((s0) n0.c(s0.class))).ma(1);
        if (f227961e < 0 && bluetoothHeadsetMa == null) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called accept and set\u3000bl call state active cause not allow", null);
            return;
        }
        if (bluetoothHeadsetMa != null) {
            try {
                Method declaredMethod = bluetoothHeadsetMa.getClass().getDeclaredMethod("voipCallStateChange", Integer.TYPE, String.class, String.class);
                if (declaredMethod != null) {
                    declaredMethod.invoke(bluetoothHeadsetMa, 0, a3.f181960a.getPackageName(), "");
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called accept and set\u3000bl call state active", null);
                return;
            }
        }
        f227961e = 0;
        f227963g = g.f227967g;
        m2.j("MicroMsg.VoIPShortCutAnswerHelper", "voip called accept come and set\u3000bl call state active", null);
    }

    public final void d() {
        if (!b0.f()) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called this device not support", null);
            return;
        }
        BluetoothHeadset bluetoothHeadsetMa = ((jk.g) ((s0) n0.c(s0.class))).ma(1);
        if (bluetoothHeadsetMa == null) {
            return;
        }
        try {
            bluetoothHeadsetMa.getClass().getDeclaredMethod("voipCallStateChange", Integer.TYPE, String.class, String.class).invoke(bluetoothHeadsetMa, 7, a3.f181960a.getPackageName(), "");
            f227961e = 7;
            f227963g = g.f227968h;
            m2.j("MicroMsg.VoIPShortCutAnswerHelper", "happened in voip called cancel and set\u3000bl call state disconnected", null);
        } catch (Exception unused) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called cancel and set\u3000bl call state disconnected", null);
        }
        f227962f = false;
    }

    public final boolean e() {
        if (!b0.f()) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called this device not support", null);
            return false;
        }
        BluetoothHeadset bluetoothHeadsetMa = ((jk.g) ((s0) n0.c(s0.class))).ma(1);
        if (f227961e < 4 && bluetoothHeadsetMa == null) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in on voip calling come call cause not allow", null);
            return false;
        }
        if (bluetoothHeadsetMa != null) {
            try {
                Method declaredMethod = bluetoothHeadsetMa.getClass().getDeclaredMethod("voipCallStateChange", Integer.TYPE, String.class, String.class);
                if (declaredMethod != null) {
                    declaredMethod.invoke(bluetoothHeadsetMa, 4, a3.f181960a.getPackageName(), "");
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in on voip calling come call", null);
                f227960d = false;
                return false;
            }
        }
        m2.j("MicroMsg.VoIPShortCutAnswerHelper", "voip calling come and set\u3000bl call state incoming", null);
        f227961e = 4;
        f227963g = g.f227965e;
        f227960d = true;
        return true;
    }

    public final boolean f() {
        if (!b0.f()) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called this device not support", null);
            return false;
        }
        BluetoothHeadset bluetoothHeadsetMa = ((jk.g) ((s0) n0.c(s0.class))).ma(1);
        if (f227961e < 2 && bluetoothHeadsetMa == null) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in on voip dialing cause not allow", null);
            return false;
        }
        if (bluetoothHeadsetMa != null) {
            try {
                Method declaredMethod = bluetoothHeadsetMa.getClass().getDeclaredMethod("voipCallStateChange", Integer.TYPE, String.class, String.class);
                if (declaredMethod != null) {
                    declaredMethod.invoke(bluetoothHeadsetMa, 0, a3.f181960a.getPackageName(), "");
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in on voip dialing come call", null);
                f227960d = false;
                return false;
            }
        }
        m2.j("MicroMsg.VoIPShortCutAnswerHelper", "voip dialing come and set\u3000bl call state incoming", null);
        f227961e = 0;
        f227963g = g.f227966f;
        f227960d = true;
        return true;
    }

    public final void g(boolean z16) {
        if (!b0.e()) {
            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called this device not support", null);
        } else {
            if (((jk.g) ((s0) n0.c(s0.class))).ma(1) == null) {
                return;
            }
            if (z16) {
                f();
            } else {
                e();
            }
        }
    }
}
