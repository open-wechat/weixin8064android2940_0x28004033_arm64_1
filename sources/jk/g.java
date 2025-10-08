package jk;

import android.app.NotificationManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import jt.q0;
import jt.r0;
import jt.s0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.u2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

@cv4.b
/* loaded from: classes13.dex */
public final class g extends bv4.w implements s0, o {

    /* renamed from: e */
    public q2 f280452e;

    /* renamed from: f */
    public r0 f280453f;

    /* renamed from: g */
    public final a f280454g;

    /* renamed from: i */
    public q0 f280456i;

    /* renamed from: m */
    public int f280457m;

    /* renamed from: o */
    public BluetoothHeadset f280459o;

    /* renamed from: h */
    public final i f280455h = new i();

    /* renamed from: n */
    public int f280458n = 3;

    /* renamed from: d */
    public final x0 f280451d = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    public g() {
        a wVar = eo.h.c(31) ? new w() : new j();
        this.f280454g = wVar;
        wVar.d(this);
        ma(1);
    }

    public boolean Ba() {
        a aVar = this.f280454g;
        if (aVar != null ? aVar.k() : false) {
            return !(this.f280457m >= 2);
        }
        return false;
    }

    public boolean Ca() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return cf1.g.b((AudioManager) systemService);
    }

    public boolean Fa() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return ((AudioManager) systemService).getRingerMode() != 2;
    }

    public boolean Ia() {
        a aVar = this.f280454g;
        if (aVar != null) {
            return aVar.a();
        }
        return false;
    }

    public final void Ka(r0 r0Var, boolean z16) {
        this.f280453f = r0Var;
        q0 q0Var = this.f280456i;
        if (q0Var != null) {
            this.f280455h.b(q0Var.f284102b, r0Var, !(this.f280454g instanceof j) ? 1 : 0, z16);
            f4.a aVar = q0Var.f284101a;
            if (aVar != null) {
                r0 r0Var2 = new r0(r0Var.f284104a, r0Var.f284105b, 1);
                String str = r0Var.f284107d;
                kotlin.jvm.internal.o.g(str, "<set-?>");
                r0Var2.f284107d = str;
                aVar.accept(r0Var2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00e5 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Ma(int r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.g.Ma(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void Na(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        boolean z16 = false;
        if ((((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_bluetooth_limited_in_background, false) && this.f280456i == null) ? false : true) {
            if (kotlin.jvm.internal.o.b(intent.getAction(), "android.bluetooth.adapter.action.STATE_CHANGED") && intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1) == 12) {
                z16 = true;
            }
            if ((z16 ? intent : null) != null) {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                BluetoothHeadset bluetoothHeadset = this.f280459o;
                if (defaultAdapter != null && bluetoothHeadset != null) {
                    defaultAdapter.closeProfileProxy(1, bluetoothHeadset);
                    m2.j("MicroMsg.AudioRouteManager", "bt closeProfileProxy " + bluetoothHeadset, null);
                }
                this.f280459o = null;
                ma(1);
            }
            a aVar = this.f280454g;
            if (aVar != null) {
                aVar.f(intent);
            }
        }
    }

    public void Pa(int i16, String str) {
        q0 q0Var = this.f280456i;
        if (q0Var != null) {
            m2.j("MicroMsg.AudioRouteManager", "krxkli - onAudioDeviceActive deviceClass: " + i16 + " deviceName: " + str, null);
            this.f280455h.b(q0Var.f284102b, new r0(i16, str, 4), !(this.f280454g instanceof j) ? 1 : 0, false);
            f4.a aVar = q0Var.f284101a;
            if (aVar != null) {
                aVar.accept(new r0(i16, str, 4));
            }
        }
    }

    public void Ra(int i16, String str, String str2) {
        if (i16 == 4) {
            this.f280457m = 0;
        }
        r0 r0Var = new r0(i16, str, 0, 4, null);
        if (str2 == null) {
            str2 = "";
        }
        r0Var.f284107d = str2;
        r0Var.f284106c = 1;
        Ka(r0Var, false);
    }

    public void Sa(int i16, String str) {
        q0 q0Var = this.f280456i;
        if (q0Var != null) {
            if (i16 == 4) {
                this.f280457m = 0;
            }
            f4.a aVar = q0Var.f284101a;
            if (aVar != null) {
                aVar.accept(new r0(i16, str, 3));
            }
        }
    }

    public void Ta(int i16, String str) {
        f4.a aVar;
        q0 q0Var = this.f280456i;
        if (q0Var != null && (aVar = q0Var.f284101a) != null) {
            aVar.accept(new r0(i16, str, 2));
        }
        r0 r0Var = this.f280453f;
        if (r0Var != null && i16 == r0Var.f284104a) {
            this.f280453f = null;
            if (i16 == 4) {
                this.f280457m = 0;
            }
        }
    }

    public void aa(q0 consumer) {
        kotlin.jvm.internal.o.g(consumer, "consumer");
        int i16 = b.f280435b;
        b.f280434a = ((oy1.e) ((e0) n0.c(e0.class))).Ba(c0.clicfg_android_bluetooth_sco_retry_timeout, 2500L);
        m2.j("MicroMsg.AudioRouteManager", "add listener " + consumer, null);
        this.f280456i = consumer;
    }

    public void cb(q0 consumer) {
        kotlin.jvm.internal.o.g(consumer, "consumer");
        m2.j("MicroMsg.AudioRouteManager", "remove listener " + consumer, null);
        this.f280456i = null;
    }

    public final Object da(int i16, String str, Continuation continuation) {
        f0 f0Var = f0.f319900a;
        if (i16 == 4) {
            if (ya()) {
                this.f280457m = 0;
                m2.j("MicroMsg.AudioRouteManager", "krxkli - onAudioRouteSucc deviceClass: 4 deviceName: " + str, null);
                this.f280457m = 0;
                a aVar = this.f280454g;
                if (aVar != null) {
                    aVar.h(4, str);
                }
            } else {
                Object objMa = Ma(4, str, continuation);
                if (objMa == uh5.a.f373049d) {
                    return objMa;
                }
            }
        }
        return f0Var;
    }

    public r0 fa() {
        m2.j("MicroMsg.AudioRouteManager", "checkCurrentOutputInfo cur " + this.f280453f + " and " + Ca(), null);
        r0 r0Var = this.f280453f;
        if (r0Var == null) {
            return Ba() ? new r0(4, a3.f181960a.getResources().getString(R.string.a6m), 0, 4, null) : Ia() ? new r0(3, a3.f181960a.getResources().getString(R.string.a6o), 0, 4, null) : Ca() ? new r0(1, a3.f181960a.getResources().getString(R.string.a6p), 0, 4, null) : new r0(2, a3.f181960a.getResources().getString(R.string.a6n), 0, 4, null);
        }
        kotlin.jvm.internal.o.d(r0Var);
        return r0Var;
    }

    public boolean ga(List devices) {
        kotlin.jvm.internal.o.g(devices, "devices");
        Iterator it = devices.iterator();
        while (it.hasNext()) {
            int i16 = ((r0) it.next()).f284104a;
            if (i16 != 2 && i16 != 1) {
                return true;
            }
        }
        return false;
    }

    public final void hb() {
        Object systemService = a3.f181960a.getSystemService("notification");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        boolean zIsNotificationPolicyAccessGranted = ((NotificationManager) systemService).isNotificationPolicyAccessGranted();
        m2.j("MicroMsg.AudioRouteManager", "requestPermission() result:%s", Boolean.valueOf(zIsNotificationPolicyAccessGranted));
        if (zIsNotificationPolicyAccessGranted) {
            return;
        }
        try {
            Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", a3.f181961b);
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/audio/manager/AudioRouteManager", "requestPermission", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/audio/manager/AudioRouteManager", "requestPermission", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioRouteManager", "requestPermission() Exception:%s", e16.getMessage());
        }
    }

    public boolean lb(int i16, boolean z16) {
        th5.l lVar;
        m2.o("MicroMsg.AudioRouteManager", "route to Device " + i16, new Object[0]);
        x0 x0Var = this.f280451d;
        if (x0Var != null && (lVar = ((kotlinx.coroutines.internal.h) x0Var).f293145d) != null) {
            u2.e(lVar, null, 1, null);
        }
        this.f280452e = x0Var != null ? kotlinx.coroutines.l.d(x0Var, null, null, new f(i16, this, z16, null), 3, null) : null;
        return true;
    }

    public BluetoothHeadset ma(int i16) {
        if (this.f280459o == null) {
            Object systemService = a3.f181960a.getSystemService("bluetooth");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
            BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
            if (adapter != null) {
                try {
                    adapter.getProfileProxy(a3.f181960a, new c(this, adapter), 1);
                } catch (SecurityException e16) {
                    m2.e("MicroMsg.AudioRouteManager", "getProfileProxy error: " + e16.getMessage(), null);
                }
            }
        }
        return this.f280459o;
    }

    public List ob() {
        r0 r0Var;
        r0 r0Var2;
        ArrayList arrayList = new ArrayList();
        boolean zBa = Ba();
        a aVar = this.f280454g;
        if (zBa) {
            if (aVar == null || (r0Var2 = aVar.f280433b) == null) {
                r0Var2 = new r0(4, a3.f181960a.getResources().getString(R.string.a6m), 0, 4, null);
            }
            arrayList.add(r0Var2);
        }
        boolean z16 = false;
        if (aVar != null && aVar.a()) {
            z16 = true;
        }
        if (z16) {
            if (aVar == null || (r0Var = aVar.f280432a) == null) {
                r0Var = new r0(3, a3.f181960a.getResources().getString(R.string.a6o), 0, 4, null);
            }
            arrayList.add(r0Var);
        }
        arrayList.add(new r0(2, a3.f181960a.getResources().getString(R.string.a6n), 0, 4, null));
        arrayList.add(new r0(1, a3.f181960a.getResources().getString(R.string.a6p), 0, 4, null));
        m2.j("MicroMsg.AudioRouteManager", "current available devices " + arrayList.size(), null);
        return arrayList;
    }

    public void release() {
        th5.l f7257e;
        m2.j("MicroMsg.AudioRouteManager", "release audio route manager ", null);
        q2 q2Var = this.f280452e;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        x0 x0Var = this.f280451d;
        if (x0Var != null && (f7257e = x0Var.getF7257e()) != null) {
            u2.e(f7257e, null, 1, null);
        }
        a aVar = this.f280454g;
        if (aVar != null) {
            aVar.release();
        }
        this.f280457m = 0;
        this.f280458n = 3;
        q0 q0Var = this.f280456i;
        if (q0Var != null) {
            m2.e("MicroMsg.AudioRouteManager", "registeredListeners not null,must be leak ", null);
            this.f280455h.a(q0Var.f284102b, 1, -1);
            this.f280456i = null;
        }
        this.f280453f = null;
    }

    public r0 sa(int i16) {
        return Ba() ? new r0(4, a3.f181960a.getResources().getString(R.string.a6m), 0, 4, null) : Ia() ? new r0(3, a3.f181960a.getResources().getString(R.string.a6o), 0, 4, null) : i16 == 1 ? new r0(1, a3.f181960a.getResources().getString(R.string.a6p), 0, 4, null) : new r0(2, a3.f181960a.getResources().getString(R.string.a6n), 0, 4, null);
    }

    public void sb() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        try {
            ((AudioManager) systemService).adjustVolume(-1, 5);
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioRouteManager", "adjustStreamVolume() Exception: %s", e16.getMessage());
            hb();
        }
    }

    public void vb() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        try {
            ((AudioManager) systemService).adjustVolume(1, 5);
        } catch (Exception e16) {
            m2.e("MicroMsg.AudioRouteManager", "adjustStreamVolume() Exception: %s", e16.getMessage());
            hb();
        }
    }

    public boolean ya() {
        a aVar = this.f280454g;
        if (aVar != null) {
            return aVar.j();
        }
        return false;
    }
}
