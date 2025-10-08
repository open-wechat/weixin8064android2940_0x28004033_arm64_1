package u75;

import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import com.tencent.mm.R;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class m4 extends s85.a {

    /* renamed from: b, reason: collision with root package name */
    public c4 f371052b;

    /* renamed from: c, reason: collision with root package name */
    public int f371053c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final x75.k f371054d = new x75.k(new k4(this));

    /* renamed from: e, reason: collision with root package name */
    public Network f371055e;

    /* renamed from: f, reason: collision with root package name */
    public ConnectivityManager.NetworkCallback f371056f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f371057g;

    public m4() {
        kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(new kotlinx.coroutines.w0("VoipMPCore")));
        this.f371057g = new LinkedList();
    }

    @Override // s85.a
    public de4.a R() {
        ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).getClass();
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        int streamVolume = ((AudioManager) systemService).getStreamVolume(0);
        int i16 = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).f280458n;
        de4.a aVar = new de4.a();
        aVar.f210603o = 0;
        boolean[] zArr = aVar.f210612x;
        zArr[9] = true;
        aVar.f210600i = i16;
        zArr[6] = true;
        aVar.f210606r = 0;
        zArr[12] = true;
        aVar.f210601m = 0;
        zArr[7] = true;
        aVar.f210595d = 0;
        zArr[1] = true;
        aVar.f210597f = 0;
        zArr[3] = true;
        aVar.f210598g = 0;
        zArr[4] = true;
        aVar.f210611w = 0;
        zArr[17] = true;
        aVar.f210607s = streamVolume;
        zArr[13] = true;
        aVar.f210599h = i16;
        zArr[5] = true;
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec  */
    @Override // s85.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U(int r20, java.nio.ByteBuffer r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.m4.U(int, java.nio.ByteBuffer, int, int, int, int):void");
    }

    @Override // s85.a
    public void c(int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        x0(i16, false);
    }

    @Override // s85.a
    public void c0(boolean z16) {
        ld4.b bVar = this.f371054d.f421359b;
        if (!z16) {
            bVar.a();
            return;
        }
        bVar.f297891b.b(bVar.f297892c);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenSensorController", "enable()", null);
    }

    @Override // s85.a
    public boolean g() {
        return false;
    }

    @Override // s85.a
    public boolean m(de4.e eVar) {
        StringBuilder sb6 = new StringBuilder("deviceRouteToAsync -> ");
        sb6.append(eVar != null ? eVar.b() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", sb6.toString(), null);
        if (eVar == null) {
            return false;
        }
        int i16 = eVar.b().f210671d;
        this.f371054d.getClass();
        ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).lb(i16, true);
        return true;
    }

    @Override // s85.a
    public ArrayList r() {
        this.f371054d.getClass();
        List<jt.r0> listOb = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).ob();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listOb, 10));
        for (jt.r0 r0Var : listOb) {
            de4.e eVar = new de4.e();
            eVar.c(r0Var.f284107d);
            eVar.e(r0Var.f284105b);
            eVar.f(de4.f.a(r0Var.f284104a));
            eVar.d(false);
            arrayList.add(eVar);
        }
        ArrayList arrayList2 = new ArrayList();
        ph5.n0.M0(arrayList, arrayList2);
        return arrayList2;
    }

    @Override // s85.a
    public de4.e s() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "getCurrentDevice call ", null);
        this.f371054d.getClass();
        jt.r0 r0VarFa = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).fa();
        de4.e eVar = new de4.e();
        eVar.c(r0VarFa.f284107d);
        String string = r0VarFa.f284105b;
        if (string == null) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.a6p);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        eVar.e(string);
        eVar.f(de4.f.a(r0VarFa.f284104a));
        eVar.d(true);
        return eVar;
    }

    @Override // s85.a
    public void t0(de4.g gVar) {
        this.f371054d.getClass();
        if (gVar == de4.g.RINGING_CALLER || gVar == de4.g.CALLING_CALLEE || gVar == de4.g.CALLING_CALLER) {
            bv4.m mVarC = bv4.n0.c(jt.s0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            jt.s0.kg((jt.s0) mVarC, 3, null, 2, null);
        }
    }

    public final void w0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "try to UnregisterCellularNetwork", null);
        if (eo.h.c(21)) {
            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (this.f371056f != null) {
                StringBuilder sb6 = new StringBuilder("unregister networkcallback hashCode: ");
                ConnectivityManager.NetworkCallback networkCallback = this.f371056f;
                sb6.append(networkCallback != null ? networkCallback.hashCode() : 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", sb6.toString(), null);
                try {
                    ConnectivityManager.NetworkCallback networkCallback2 = this.f371056f;
                    kotlin.jvm.internal.o.d(networkCallback2);
                    connectivityManager.unregisterNetworkCallback(networkCallback2);
                } catch (Exception unused) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "unregisterNetworkCallback Error", null);
                }
                this.f371056f = null;
                this.f371055e = null;
            }
        }
    }

    public final void x0(int i16, boolean z16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "start bindSocket " + i16 + " ToNetwork " + this.f371055e + " rebind " + z16, null);
        if (i16 == -1) {
            w0();
        }
        if (!z16) {
            this.f371057g.add(Integer.valueOf(i16));
        }
        if (this.f371055e == null || !eo.h.c(23)) {
            return;
        }
        FileDescriptor fileDescriptor = new FileDescriptor();
        try {
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            declaredField.setInt(fileDescriptor, i16);
            Network network = this.f371055e;
            if (network != null) {
                network.bindSocket(fileDescriptor);
            }
            Objects.toString(this.f371055e);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMP.CoreV1", "bindSocketToNetwork Error", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean y0() {
        /*
            r4 = this;
            fd4.f r0 = fd4.f.f227957a
            boolean r0 = r0.a()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L32
            v55.c1 r0 = v55.c1.f378898a
            com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPBluetoothQuickAcceptEnable r3 = new com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPBluetoothQuickAcceptEnable
            r3.<init>()
            int r0 = r0.g(r3)
            r3 = -1
            if (r0 == r3) goto L2d
            if (r0 == r1) goto L2b
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.c0 r3 = iw1.c0.clicfg_ilink_bluetooth_quick_accept_enable
            oy1.e r0 = (oy1.e) r0
            boolean r0 = r0.Na(r3, r2)
            goto L2e
        L2b:
            r0 = r1
            goto L2e
        L2d:
            r0 = r2
        L2e:
            if (r0 == 0) goto L32
            r0 = r1
            goto L33
        L32:
            r0 = r2
        L33:
            if (r0 == 0) goto L3a
            boolean r0 = fd4.f.f227962f
            if (r0 != 0) goto L3a
            goto L3b
        L3a:
            r1 = r2
        L3b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.m4.y0():boolean");
    }
}
