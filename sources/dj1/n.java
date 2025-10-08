package dj1;

import aj1.m0;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import yv1.i1;

/* loaded from: classes10.dex */
public final class n {

    /* renamed from: a */
    public final q3 f211904a;

    /* renamed from: b */
    public final aj1.j f211905b;

    /* renamed from: c */
    public final cj1.e f211906c;

    /* renamed from: d */
    public final o f211907d;

    /* renamed from: e */
    public final HashSet f211908e = new HashSet();

    public n(Context context, o oVar, q3 q3Var) {
        this.f211904a = null;
        this.f211905b = null;
        this.f211906c = null;
        this.f211907d = null;
        cj1.e eVar = new cj1.e(q3Var);
        this.f211906c = eVar;
        aj1.j jVar = new aj1.j(q3Var.getSerialTag());
        this.f211905b = jVar;
        e eVar2 = new e(this);
        m2.j("MicroMsg.exdevice.BluetoothLEManager", "------init------", null);
        nh5.a.d(null, context);
        nh5.a.d(null, eVar2);
        if (!jVar.f3914g) {
            jVar.f3914g = true;
            jVar.f3909b = context;
            jVar.f3908a = eVar2;
            aj1.n nVar = aj1.n.f3940i;
            if (nVar == null) {
                nVar = new aj1.n(a3.f181960a);
                aj1.n.f3940i = nVar;
            }
            jVar.f3915h = nVar;
            if (eo.h.c(21)) {
                m0 m0Var = m0.f3933g;
                if (m0Var == null) {
                    m0Var = new m0(a3.f181960a);
                    m0.f3933g = m0Var;
                }
                jVar.f3916i = m0Var;
            }
            if (jVar.c()) {
                ((BluetoothManager) jVar.f3909b.getSystemService("bluetooth")).getAdapter();
            } else {
                m2.s("MicroMsg.exdevice.BluetoothLEManager", "BLE Unsupport!!!", null);
            }
        }
        d dVar = new d(this);
        m2.j("MicroMsg.exdevice.BluetoothChatManager", "------init------", null);
        nh5.a.d(null, context);
        nh5.a.d(null, dVar);
        if (!eVar.f23999g) {
            eVar.f23999g = true;
            eVar.f23993a = dVar;
            eVar.f23996d = context;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.adapter.action.SCAN_MODE_CHANGED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            eVar.f23996d.registerReceiver(eVar.f24000h, intentFilter);
            eVar.f23994b = BluetoothAdapter.getDefaultAdapter();
        }
        this.f211904a = new f(i1.a().f439917b.getSerialTag(), this);
        this.f211907d = oVar;
    }

    public static boolean a(n nVar, int i16, int i17, int i18, Object obj) {
        q3 q3Var = nVar.f211904a;
        return q3Var.sendMessage(q3Var.obtainMessage(i16, i17, i18, obj));
    }

    public void b(long j16, long j17, int i16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***createSession*** deviceId = " + j16 + "aBluetoothVersion = " + i16, null);
        if (i16 == 0) {
            aj1.j jVar = this.f211905b;
            if (jVar == null) {
                m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBLE == null", null);
                return;
            }
            jVar.getClass();
            m2.j("MicroMsg.exdevice.BluetoothLEManager", "------createSession------ macAddr = %d channelId = %d", Long.valueOf(j16), Long.valueOf(j17));
            nh5.a.g(null, jVar.f3914g);
            if (jVar.c()) {
                nh5.a.g(null, jVar.f3911d.post(new aj1.i(jVar, j16, j17)));
                return;
            } else {
                m2.e("MicroMsg.exdevice.BluetoothLEManager", "BLE Unsupport", null);
                return;
            }
        }
        if (i16 != 1) {
            nh5.a.g(null, false);
            return;
        }
        cj1.e eVar = this.f211906c;
        if (eVar == null) {
            m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBC == null", null);
            return;
        }
        eVar.getClass();
        m2.j("MicroMsg.exdevice.BluetoothChatManager", "createSession", null);
        nh5.a.g(null, eVar.f23999g);
        if (eVar.a()) {
            nh5.a.g(null, eVar.f23997e.post(new cj1.d(eVar, j16, j17)));
        } else {
            m2.e("MicroMsg.exdevice.BluetoothChatManager", "BC Unsupport!!!", null);
        }
    }

    public boolean c(int i16, int... iArr) {
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "---scan--- aBluetoothVersion = " + i16, null);
        if (i16 == 0) {
            aj1.j jVar = this.f211905b;
            if (jVar != null) {
                return iArr == null ? jVar.d(true, new int[0]) : jVar.d(true, iArr);
            }
            m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBLE == null", null);
            return false;
        }
        if (i16 != 1) {
            nh5.a.g(null, false);
            return false;
        }
        cj1.e eVar = this.f211906c;
        if (eVar != null) {
            return eVar.b(true);
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKManager", "mMrgBC == null", null);
        return false;
    }
}
