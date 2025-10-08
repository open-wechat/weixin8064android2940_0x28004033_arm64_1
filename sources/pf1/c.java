package pf1;

import android.content.Context;
import android.media.AudioManager;
import bv4.n0;
import cf1.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;
import eo.h;
import h70.j;
import kotlin.jvm.internal.o;
import nf1.e;
import nf1.f;
import pp4.u;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f326869a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f326870b = false;

    /* renamed from: c, reason: collision with root package name */
    public static int f326871c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f326872d = true;

    /* renamed from: e, reason: collision with root package name */
    public static boolean f326873e;

    public static final int c(AudioManager audioManager) {
        o.g(audioManager, "audioManager");
        if (!f326869a.b() || !f326872d) {
            return -1;
        }
        e eVar = f.f310832h;
        m2.o("MicroMsg.BluetoothUtil", "dkbt begin tryStartBluetooth %s", eVar.f());
        boolean z16 = false;
        if (!audioManager.isBluetoothScoAvailableOffCall()) {
            m2.j("MicroMsg.BluetoothUtil", "start bluetooth failed by isBluetoothScoAvailableOffCall false", null);
        } else if (!p5.fa()) {
            if (!g.a(audioManager)) {
                boolean z17 = x8.f182599a;
                m2.j("MicroMsg.BluetoothUtil", "BluetoothUtil am.isBluetoothScoOn is false and startBluetoothSco, stack: %s", new c4());
                ie0.a.c(audioManager, "com/tencent/mm/plugin/audio/util/BluetoothUtil", "doStartBluetooth", "(Landroid/media/AudioManager;)Z", "android/media/AudioManager_EXEC_", "startBluetoothSco", "()V");
                audioManager.startBluetoothSco();
                ie0.a.f(audioManager, "com/tencent/mm/plugin/audio/util/BluetoothUtil", "doStartBluetooth", "(Landroid/media/AudioManager;)Z", "android/media/AudioManager_EXEC_", "startBluetoothSco", "()V");
            }
            z16 = true;
        }
        m2.j("MicroMsg.BluetoothUtil", "dkbt end tryStartBluetooth %s ret:%s", eVar.f(), Boolean.valueOf(z16));
        if (!z16) {
            return -1;
        }
        eVar.f();
        boolean zI = eVar.i();
        if (zI) {
            audioManager.setBluetoothScoOn(true);
            f326870b = true;
        }
        m2.j("MicroMsg.BluetoothUtil", "isBluetoothOn: %b", Boolean.valueOf(zI));
        return zI ? 1 : 0;
    }

    public final boolean a() {
        if (h.a(31)) {
            return true;
        }
        j jVar = (j) n0.c(j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        return u.d(context, "android.permission.BLUETOOTH_CONNECT", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:3:0x0006, B:17:0x0039, B:19:0x0049, B:22:0x0050, B:24:0x0056, B:26:0x005c, B:28:0x0062, B:31:0x0069, B:32:0x006d, B:34:0x0073, B:39:0x0086, B:41:0x008c, B:43:0x0098, B:15:0x0031, B:7:0x000e, B:10:0x0015), top: B:48:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:3:0x0006, B:17:0x0039, B:19:0x0049, B:22:0x0050, B:24:0x0056, B:26:0x005c, B:28:0x0062, B:31:0x0069, B:32:0x006d, B:34:0x0073, B:39:0x0086, B:41:0x008c, B:43:0x0098, B:15:0x0031, B:7:0x000e, B:10:0x0015), top: B:48:0x0006, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.BluetoothUtil"
            java.lang.String r1 = "dkbt isConnectHeadset() = "
            r2 = 0
            r3 = 0
            boolean r4 = r9.a()     // Catch: java.lang.Exception -> L9e
            if (r4 != 0) goto Ld
            return r3
        Ld:
            r4 = 1
            boolean r5 = r9.a()     // Catch: java.lang.Exception -> L31
            if (r5 != 0) goto L15
            goto L2f
        L15:
            android.bluetooth.BluetoothAdapter r5 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()     // Catch: java.lang.Exception -> L31
            int r5 = r5.getProfileConnectionState(r4)     // Catch: java.lang.Exception -> L31
            java.lang.String r6 = "isConnectHeadset getProfileConnectionState: %s"
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L31
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Exception -> L31
            r7[r3] = r8     // Catch: java.lang.Exception -> L31
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r7)     // Catch: java.lang.Exception -> L31
            r6 = 2
            if (r5 != r6) goto L2f
            r5 = r4
            goto L37
        L2f:
            r5 = r3
            goto L37
        L31:
            java.lang.String r5 = "dkbt exception in isConnectDevice()"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r5, r2)     // Catch: java.lang.Exception -> L9e
            goto L2f
        L37:
            if (r5 != 0) goto L49
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L9e
            r4.<init>(r1)     // Catch: java.lang.Exception -> L9e
            r4.append(r5)     // Catch: java.lang.Exception -> L9e
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Exception -> L9e
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)     // Catch: java.lang.Exception -> L9e
            return r3
        L49:
            android.bluetooth.BluetoothAdapter r1 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()     // Catch: java.lang.Exception -> L9e
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r5 = r1.isEnabled()     // Catch: java.lang.Exception -> L9e
            if (r5 != 0) goto L5c
            java.lang.String r1 = "dkbt !adp.isEnabled()"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)     // Catch: java.lang.Exception -> L9e
            return r3
        L5c:
            java.util.Set r1 = r1.getBondedDevices()     // Catch: java.lang.Exception -> L9e
            if (r1 == 0) goto L98
            int r5 = r1.size()     // Catch: java.lang.Exception -> L9e
            if (r5 != 0) goto L69
            goto L98
        L69:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L9e
        L6d:
            boolean r5 = r1.hasNext()     // Catch: java.lang.Exception -> L9e
            if (r5 == 0) goto L83
            java.lang.Object r5 = r1.next()     // Catch: java.lang.Exception -> L9e
            android.bluetooth.BluetoothDevice r5 = (android.bluetooth.BluetoothDevice) r5     // Catch: java.lang.Exception -> L9e
            int r5 = r5.getBondState()     // Catch: java.lang.Exception -> L9e
            r6 = 12
            if (r5 != r6) goto L6d
            r1 = r4
            goto L84
        L83:
            r1 = r3
        L84:
            if (r1 != 0) goto L8c
            java.lang.String r1 = "dkbt hasBond == false"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)     // Catch: java.lang.Exception -> L9e
            return r3
        L8c:
            java.lang.String r1 = "isBluetoothCanUse: %b"
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> L9e
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L9e
            r5[r3] = r6     // Catch: java.lang.Exception -> L9e
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)     // Catch: java.lang.Exception -> L9e
            return r4
        L98:
            java.lang.String r1 = "dkbt setDev == null || setDev.size() == 0"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Exception -> L9e
            return r3
        L9e:
            r1 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r2, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: pf1.c.b():boolean");
    }
}
