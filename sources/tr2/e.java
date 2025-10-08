package tr2;

import android.app.Activity;
import android.content.Context;
import android.os.PowerManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.plugin.voip.ui.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.flutter_voip.AudioDevice;
import com.tencent.pigeon.flutter_voip.AudioRouteInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jt.r0;
import kotlin.jvm.internal.o;
import pr2.g;
import rd5.t0;
import rr2.m;
import sr2.b0;
import sr2.k;
import yc4.v;

/* loaded from: classes12.dex */
public final class e implements f {

    /* renamed from: d, reason: collision with root package name */
    public final m f366734d;

    /* renamed from: e, reason: collision with root package name */
    public r0 f366735e;

    /* renamed from: f, reason: collision with root package name */
    public PowerManager.WakeLock f366736f;

    public e(m voipMgr) {
        o.g(voipMgr, "voipMgr");
        this.f366734d = voipMgr;
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void A5(int i16, String str) {
        if (i16 == 233) {
            v.fa().f166574a.f166394a.f166478x.Q1.f166676m = 1;
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void B1(int i16, int i17) {
        b0.f358301d.o(i16, i17);
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void J2(boolean z16) {
        if (z16) {
            b0.f358301d.n(g.f330219d, null);
        } else {
            b0.f358301d.n(g.f330220e, null);
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public Context J4() {
        Activity activity = this.f366734d.B1;
        if (activity != null) {
            return activity;
        }
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        return context;
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void L(int i16) {
        n0(i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? new r0(i16, a3.f181960a.getResources().getString(R.string.a6p), 0, 4, null) : new r0(i16, a3.f181960a.getResources().getString(R.string.a6m), 0, 4, null) : new r0(i16, a3.f181960a.getResources().getString(R.string.a6o), 0, 4, null) : new r0(i16, a3.f181960a.getResources().getString(R.string.a6n), 0, 4, null) : new r0(i16, a3.f181960a.getResources().getString(R.string.a6p), 0, 4, null));
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void M4(boolean z16) {
        a();
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void R2() {
        b0.f358301d.n(g.f330221f, null);
    }

    public final synchronized void a() {
        PowerManager.WakeLock wakeLock = this.f366736f;
        if (wakeLock == null || !wakeLock.isHeld()) {
            m2.s("MicroMsg.FlutterVoipUI", "repeatedly release screen off wakelock from object: %s, drop this call.", toString());
        } else {
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/flutter/voip/ui/FlutterVoipUI", "turnOnScreen", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock.release();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/flutter/voip/ui/FlutterVoipUI", "turnOnScreen", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            m2.j("MicroMsg.FlutterVoipUI", "after release screen off wakelock from object: %s, isHeld: %s", toString(), Boolean.valueOf(wakeLock.isHeld()));
            this.f366736f = null;
            this.f366734d.getClass();
            b0 b0Var = b0.f358301d;
            ((t0) t0.f344539d).B(new sr2.o(true));
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void e4(String str) {
        if (str != null) {
            b0.f358301d.n(g.f330224i, str);
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void f() {
        boolean z16;
        v.fa().getClass();
        if (v2protocal.f166773j2 < 900 || v2protocal.f166772i2) {
            z16 = false;
        } else {
            z16 = true;
            v2protocal.f166772i2 = true;
        }
        if (z16) {
            b0.f358301d.n(g.f330222g, null);
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void j2(List devices) {
        o.g(devices, "devices");
        b0 b0Var = b0.f358301d;
        ArrayList arrayList = new ArrayList();
        Iterator it = devices.iterator();
        while (it.hasNext()) {
            r0 r0Var = (r0) it.next();
            m2.j("MicroMsg.FlutterVoipService", "onExternalAudioOutputDeviceChanged is " + r0Var.f284104a, null);
            if (r0Var.f284105b != null) {
                int i16 = r0Var.f284104a;
                AudioDevice audioDevice = i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? AudioDevice.SPEAKER : AudioDevice.BLUETOOTH : AudioDevice.HEADSET : AudioDevice.EARPIECE : AudioDevice.SPEAKER;
                String str = r0Var.f284105b;
                o.d(str);
                arrayList.add(new AudioRouteInfo(audioDevice, str));
            }
        }
        ((t0) t0.f344539d).B(new k(arrayList));
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void j5(long j16) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void n0(r0 device) {
        int i16;
        o.g(device, "device");
        if (this.f366735e != null && (i16 = device.f284104a) != 2) {
            if (i16 != 4) {
                if (!this.f366734d.f166337s) {
                    setScreenEnable(true);
                }
            } else if (!this.f366734d.f166337s) {
                setScreenEnable(true);
            }
        }
        m mVar = this.f366734d;
        r0 r0Var = mVar.A;
        if (r0Var != null && device.f284104a != r0Var.f284104a) {
            mVar.x0(device.c(), 20);
        }
        mVar.z0(device);
        b0 b0Var = b0.f358301d;
        int i17 = device.f284104a;
        AudioDevice audioDevice = i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? AudioDevice.SPEAKER : AudioDevice.BLUETOOTH : AudioDevice.HEADSET : AudioDevice.EARPIECE : AudioDevice.SPEAKER;
        String str = device.f284105b;
        if (str == null) {
            str = "";
        }
        ((t0) t0.f344539d).B(new sr2.g(new AudioRouteInfo(audioDevice, str), device));
        this.f366735e = device;
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void setScreenEnable(boolean z16) {
        if (z16) {
            a();
            return;
        }
        synchronized (this) {
            Object systemService = a3.f181960a.getSystemService("power");
            o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager powerManager = (PowerManager) systemService;
            PowerManager.WakeLock wakeLockNewWakeLock = this.f366736f;
            if (wakeLockNewWakeLock == null) {
                wakeLockNewWakeLock = powerManager.newWakeLock(32, "wechat:screen flutter-Lock");
                this.f366736f = wakeLockNewWakeLock;
            }
            PowerManager.WakeLock wakeLock = wakeLockNewWakeLock;
            if (wakeLock.isHeld()) {
                m2.s("MicroMsg.FlutterVoipUI", "repeatedly acquire screen off wakelock from object: %s, drop this call.", toString());
            } else {
                ie0.a.c(wakeLock, "com/tencent/mm/plugin/flutter/voip/ui/FlutterVoipUI", "turnOffScreen", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                wakeLock.acquire();
                ie0.a.f(wakeLock, "com/tencent/mm/plugin/flutter/voip/ui/FlutterVoipUI", "turnOffScreen", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                m2.j("MicroMsg.FlutterVoipUI", "after acquire screen off wakelock from object: %s, isHeld: %s", toString(), Boolean.valueOf(wakeLock.isHeld()));
                this.f366734d.getClass();
                b0 b0Var = b0.f358301d;
                ((t0) t0.f344539d).B(new sr2.o(false));
            }
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void u() {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void x1() {
        b0.f358301d.n(g.f330223h, null);
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void y(int i16) {
        ((t0) t0.f344539d).B(new d(this, i16));
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void z(boolean z16) {
    }
}
