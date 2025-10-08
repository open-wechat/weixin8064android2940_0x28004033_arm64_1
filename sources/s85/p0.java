package s85;

import android.app.Activity;
import android.app.KeyguardManager;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.VoIPShortcutAnswerReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.VoipButtonStatusStruct;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPAdaptiveRotate;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPNewComingVolume;
import com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPTrafficSavingEnable;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.tools.pb;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.voipmp.v2.sensor.VoIPMPSystemStatusController$screenStateReceiver$2$1;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import io.flutter.view.TextureRegistry;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import nt0.f8;
import nt0.w7;

/* loaded from: classes13.dex */
public final class p0 extends a {

    /* renamed from: J */
    public static final int f353941J;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public di5.a G;
    public boolean H;
    public boolean I;

    /* renamed from: d */
    public de4.a0 f353944d;

    /* renamed from: e */
    public de4.n f353945e;

    /* renamed from: j */
    public q95.e f353950j;

    /* renamed from: m */
    public WeakReference f353953m;

    /* renamed from: q */
    public boolean f353957q;

    /* renamed from: r */
    public boolean f353958r;

    /* renamed from: t */
    public q2 f353960t;

    /* renamed from: v */
    public boolean f353962v;

    /* renamed from: w */
    public int f353963w;

    /* renamed from: x */
    public long f353964x;

    /* renamed from: y */
    public long f353965y;

    /* renamed from: z */
    public boolean f353966z;

    /* renamed from: b */
    public de4.t f353942b = de4.t.MP_ROOM_TYPE_VOICE;

    /* renamed from: c */
    public de4.s f353943c = de4.s.MP_ROOM_ROLE_CALLER;

    /* renamed from: f */
    public final t85.t f353946f = new t85.t();

    /* renamed from: g */
    public final p95.e f353947g = new p95.e();

    /* renamed from: h */
    public final a95.r f353948h = new a95.r();

    /* renamed from: i */
    public final y85.h f353949i = new y85.h();

    /* renamed from: k */
    public final q95.l f353951k = new q95.l();

    /* renamed from: l */
    public final w85.c f353952l = new w85.c();

    /* renamed from: n */
    public final x85.h f353954n = new x85.h();

    /* renamed from: o */
    public final p95.g f353955o = new p95.g();

    /* renamed from: p */
    public final v85.f f353956p = new v85.f(null, new n(this), 1, null);

    /* renamed from: s */
    public final AtomicInteger f353959s = new AtomicInteger(0);

    /* renamed from: u */
    public final kotlinx.coroutines.sync.d f353961u = kotlinx.coroutines.sync.l.a(false, 1, null);
    public final w E = new w(this);
    public final o0 F = new o0(this);

    static {
        vj0.b.h();
        f353941J = 119;
    }

    public static final void w0(p0 p0Var, int i16) {
        p0Var.getClass();
        int iG = v55.c1.f378898a.g(new RepairerConfigVoIPTrafficSavingEnable());
        boolean zNa = false;
        if (iG != -1) {
            if (iG != 1) {
                zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_ilink_voip_traffic_saving_enable, false);
            } else {
                zNa = true;
            }
        }
        if (!zNa) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "Traffic saving is disable", null);
            return;
        }
        m2.j("MicroMsg.VoIPMP.CoreV2", "Traffic saving is enable, changeFloatingWindowStatus: " + i16, null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN).clear();
        byteBufferAllocateDirect.putShort((short) i16);
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(f353941J, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
    }

    public static final void x0(p0 p0Var) throws Resources.NotFoundException {
        p0Var.getClass();
        if (!(qy1.d.g().c(new RepairerConfigVoIPMPAdaptiveRotate()) == 1 && com.tencent.mm.plugin.voipmp.platform.f0.f167272b.n())) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "adpative rotate is not enable", null);
            return;
        }
        if (((s95.o) bv4.n0.c(s95.o.class)).x4()) {
            if (p0Var.f353942b == de4.t.MP_ROOM_TYPE_VIDEO && p0Var.f353945e == de4.n.MAIN_UI_TALKING) {
                ad4.c cVar = ad4.b.f2556a;
                cVar.k2(4, false, p0Var.f353956p.a());
                cVar.G0();
            }
        }
    }

    @Override // s85.a
    public void A(String str, boolean z16, int i16, int i17, int i18, long j16, int i19) {
        m2.j("MicroMsg.VoIPMP.CoreV2", "insertMsg() called with: toUser = " + str + ", caller = " + z16 + ", roomType = " + i16 + ", timeInSec = " + i17 + ", inviteId = " + i18 + ", roomId = " + j16 + ", msgType = " + i19, null);
        if (str != null) {
            ((s95.o) bv4.n0.c(s95.o.class)).Pg(str, z16, i16, i17, i18, j16, i19);
        }
    }

    public final boolean A0() {
        return this.f353962v && this.f353963w != 0;
    }

    @Override // s85.a
    public void B(String str, boolean z16, String str2, long j16, long j17) {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B0() {
        /*
            r7 = this;
            a95.r r0 = r7.f353948h
            r0.b()
            v85.f r0 = r7.f353956p
            r0.getClass()
            android.content.Context r1 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r1 = com.tencent.mm.ui.nk.l(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto L23
            r4 = 2
            if (r1 == r4) goto L20
            r4 = 3
            if (r1 == r4) goto L1d
            goto L26
        L1d:
            r1 = 270(0x10e, float:3.78E-43)
            goto L27
        L20:
            r1 = 180(0xb4, float:2.52E-43)
            goto L27
        L23:
            r1 = 90
            goto L27
        L26:
            r1 = r2
        L27:
            r0.f380250b = r1
            v85.a r4 = r0.f380256h
            r4.getClass()
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.lang.String r6 = "accelerometer_rotation"
            int r5 = android.provider.Settings.System.getInt(r5, r6, r2)
            if (r5 != 0) goto L3d
            r2 = r3
        L3d:
            r0.f380252d = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "initCurrentOri: uiRotate "
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r1 = ", systemRotateLocked = "
            r2.append(r1)
            boolean r1 = r0.f380252d
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "MicroMsg.VoIPMPDeviceController"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r5)
            v63.d r1 = r0.f380257i
            r1.enable()
            android.net.Uri r1 = android.provider.Settings.System.getUriFor(r6)
            android.content.ContentResolver r0 = r0.f380255g
            r0.registerContentObserver(r1, r3, r4)
            java.lang.String r0 = "device controller started"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)
            r7.G0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.p0.B0():void");
    }

    @Override // s85.a
    public void C(String str, String str2, boolean z16, int i16, long j16) {
        if (str == null || str2 == null) {
            return;
        }
        SparseArray sparseArray = u85.b.f371552a;
        com.tencent.mm.plugin.voip.model.c2.c(str, str2, z16, i16);
    }

    public final boolean C0() {
        de4.n nVar = this.f353945e;
        return nVar != null && nVar == de4.n.MAIN_UI_INVITED;
    }

    @Override // s85.a
    public boolean D() {
        Activity activity;
        Context context = a3.f181960a;
        Object systemService = context.getSystemService("keyguard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        Object systemService2 = context.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService2;
        boolean zIsKeyguardLocked = ((KeyguardManager) systemService).isKeyguardLocked();
        WeakReference weakReference = this.f353953m;
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
            activity.hasWindowFocus();
        }
        if (zIsKeyguardLocked) {
            StringBuilder sb6 = new StringBuilder("isKeyguardLocked in ilink ");
            WeakReference weakReference2 = this.f353953m;
            sb6.append(weakReference2 != null ? (Activity) weakReference2.get() : null);
            m2.j("MicroMsg.VoIPMP.CoreV2", sb6.toString(), null);
            return false;
        }
        if (powerManager.isInteractive()) {
            return true;
        }
        StringBuilder sb7 = new StringBuilder("isInteractive in ilink ");
        WeakReference weakReference3 = this.f353953m;
        sb7.append(weakReference3 != null ? (Activity) weakReference3.get() : null);
        m2.j("MicroMsg.VoIPMP.CoreV2", sb7.toString(), null);
        return false;
    }

    public final boolean D0() {
        int i16 = this.f353963w;
        return i16 == 1 || i16 == 3 || i16 == 5;
    }

    @Override // s85.a
    public void E(ArrayList arrayList, String str) {
        WeakReference weakReference = this.f353953m;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        if (arrayList == null || activity == null) {
            return;
        }
        m2.j("MicroMsg.VoIPMP.CoreV2", "before add member is " + arrayList, null);
        ((FragmentActivity) activity).getActivityResultRegistry().e("MicroMsg.VoIPMP.CoreV2", new r85.a(), new t(arrayList)).a(arrayList, null);
    }

    public final void E0(TextureRegistry flutterTextureRegisterHelper) {
        kotlin.jvm.internal.o.g(flutterTextureRegisterHelper, "flutterTextureRegisterHelper");
        this.f353958r = true;
        m2.j("MicroMsg.VoIPMP.CoreV2", "attach engine", null);
        this.f353948h.d(flutterTextureRegisterHelper);
    }

    @Override // s85.a
    public boolean F(de4.t tVar) {
        if (tVar == null) {
            return true;
        }
        ((s95.o) bv4.n0.c(s95.o.class)).Ag(tVar);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F0() {
        /*
            r9 = this;
            qy1.d r0 = qy1.d.g()
            com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPAdaptiveRotate r1 = new com.tencent.mm.repairer.config.ilink_voip.RepairerConfigVoIPMPAdaptiveRotate
            r1.<init>()
            int r0 = r0.c(r1)
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L1b
            com.tencent.mm.plugin.voipmp.platform.f0 r0 = com.tencent.mm.plugin.voipmp.platform.f0.f167272b
            boolean r0 = r0.n()
            if (r0 == 0) goto L1b
            r0 = r2
            goto L1c
        L1b:
            r0 = r1
        L1c:
            java.lang.String r3 = "MicroMsg.VoIPMP.CoreV2"
            v85.f r4 = r9.f353956p
            r5 = 0
            if (r0 == 0) goto L4e
            java.lang.Class<s95.o> r0 = s95.o.class
            bv4.m r0 = bv4.n0.c(r0)
            s95.o r0 = (s95.o) r0
            int r6 = r4.b()
            r0.c6(r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "send changed ori:"
            r0.<init>(r6)
            int r6 = r4.b()
            r0.append(r6)
            java.lang.String r6 = " to flutter ui"
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r5)
            goto L53
        L4e:
            java.lang.String r0 = "adpative rotate is not enable"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r5)
        L53:
            a95.r r0 = r9.f353948h
            b95.g0 r6 = r0.f1927f
            if (r6 == 0) goto L5f
            rd4.a r6 = r6.f13581f
            if (r6 == 0) goto L5f
            boolean r1 = r6.f344459a
        L5f:
            int r6 = r4.b()
            r7 = 90
            r8 = 4
            if (r6 == r7) goto L77
            r7 = 180(0xb4, float:2.52E-43)
            if (r6 == r7) goto L75
            r7 = 270(0x10e, float:3.78E-43)
            if (r6 == r7) goto L72
            r1 = r2
            goto L7c
        L72:
            if (r1 == 0) goto L79
            goto L7b
        L75:
            r1 = 3
            goto L7c
        L77:
            if (r1 == 0) goto L7b
        L79:
            r1 = 2
            goto L7c
        L7b:
            r1 = r8
        L7c:
            com.tencent.mm.plugin.voipmp.platform.f0 r6 = com.tencent.mm.plugin.voipmp.platform.f0.f167272b
            boolean r6 = r6.m()
            if (r6 == 0) goto L85
            goto L89
        L85:
            boolean r4 = r4.f380252d
            if (r4 != 0) goto L8a
        L89:
            r2 = r1
        L8a:
            a95.a1 r0 = r0.f1923b
            if (r0 == 0) goto Lc5
            c95.c r0 = r0.f1829s
            if (r0 == 0) goto Lc5
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocateDirect(r8)
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN
            r4.order(r6)
            byte r6 = (byte) r2
            r4.put(r6)
            r6 = 21
            int r7 = r4.capacity()
            int r0 = r0.b(r6, r4, r7)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "setOri: "
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r2 = " ret "
            r4.append(r2)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.String r2 = "MicroMsg.ILinkVoIPEngineOp"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)
        Lc5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "send changed ori_"
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = " to remote"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.p0.F0():void");
    }

    @Override // s85.a
    public void G(int i16, de4.t tVar, long j16, long j17, String str, ArrayList arrayList, boolean z16) {
        de4.t tVar2 = tVar;
        m2.j("MicroMsg.VoIPMP.CoreV2", "launchInComingCardAsync: " + i16 + " : " + tVar2 + " : " + j16 + " : " + j17 + " : " + str + " : " + arrayList + " : " + z16, null);
        s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (tVar2 == null) {
            tVar2 = de4.t.MP_ROOM_TYPE_VIDEO;
        }
        oVar.yh(context, i16, tVar2, j16, j17, str == null ? "" : str, arrayList, z16);
        this.f353963w = 2;
        this.f353964x = j16;
        this.f353965y = j17;
        this.f353966z = false;
        w wVar = this.E;
        wVar.getClass();
        wVar.f354009a = this;
        a95.r rVar = this.f353948h;
        rVar.getClass();
        rVar.f1936o = wVar;
        this.f353962v = true;
        boolean z17 = pb.f197343a;
        pb.f197343a = true;
        o0 observer = this.F;
        kotlin.jvm.internal.o.g(observer, "observer");
        ArrayList arrayList2 = (ArrayList) pb.f197344b;
        if (arrayList2.contains(observer)) {
            return;
        }
        arrayList2.add(observer);
    }

    public final void G0() {
        if (!(qy1.d.g().c(new RepairerConfigVoIPMPAdaptiveRotate()) == 1 && com.tencent.mm.plugin.voipmp.platform.f0.f167272b.n())) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "adpative rotate is not enable", null);
            return;
        }
        s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
        v85.f fVar = this.f353956p;
        oVar.a2(fVar.c());
        m2.j("MicroMsg.VoIPMP.CoreV2", "send changed local ui ori:" + fVar.c() + " to flutter ui", null);
    }

    @Override // s85.a
    public void H(de4.t tVar, boolean z16) {
        bv4.m mVarC = bv4.n0.c(s95.o.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s95.o.Rc((s95.o) mVarC, context, false, 2, null);
        m2.j("MicroMsg.VoIPMP.CoreV2", "launchPageAsync succ ", null);
    }

    public final void H0() {
        if (!(qy1.d.g().c(new RepairerConfigVoIPMPAdaptiveRotate()) == 1 && com.tencent.mm.plugin.voipmp.platform.f0.f167272b.n())) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "adpative rotate is not enable", null);
            return;
        }
        s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
        v85.f fVar = this.f353956p;
        oVar.bg(fVar.f380253e);
        m2.j("MicroMsg.VoIPMP.CoreV2", "send chenged remote ori:" + fVar.f380253e + " to flutter ui", null);
    }

    @Override // s85.a
    public void I(String str, de4.t tVar) {
        cm3.i iVar;
        if (tVar == null || str == null) {
            return;
        }
        WeakReference weakReference = this.f353953m;
        v vVar = new v(tVar);
        p95.e eVar = this.f353947g;
        eVar.getClass();
        jd4.q.f279509n = true;
        if ((str.length() == 0) || (iVar = (cm3.i) tl3.f0.f365504d.getValue()) == null) {
            return;
        }
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null) {
            return;
        }
        androidx.lifecycle.o lifecycle = appCompatActivity.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        eVar.f325899g = jm3.q.b(appCompatActivity, lifecycle, "", iVar, 1L, 9, 0, "", false, false, new p95.c(iVar, vVar, appCompatActivity, str, eVar), null, 2112, null);
    }

    public final void I0() {
        if (!(qy1.d.g().c(new RepairerConfigVoIPMPAdaptiveRotate()) == 1 && com.tencent.mm.plugin.voipmp.platform.f0.f167272b.n())) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "adpative rotate is not enable", null);
            return;
        }
        s95.o oVar = (s95.o) bv4.n0.c(s95.o.class);
        v85.f fVar = this.f353956p;
        oVar.h5(fVar.f380252d);
        m2.j("MicroMsg.VoIPMP.CoreV2", "send changed systemRotate locked:" + fVar.f380253e + " to flutter ui", null);
    }

    @Override // s85.a
    public void J(String str, de4.t tVar) {
        if (str != null) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "markUserNotSupport() called with: wxUsername = " + str + ", videoCall = " + tVar, null);
            ((z75.d0) ((s95.n) bv4.n0.c(s95.n.class))).ma(str);
            if (tVar == de4.t.MP_ROOM_TYPE_VIDEO) {
                yc4.v.fa().L(a3.f181960a, str);
            } else {
                yc4.v.fa().N(a3.f181960a, str);
            }
        }
    }

    public final void J0(int i16, de4.t roomType, long j16, int i17, String toUser, ArrayList arrayList, boolean z16) {
        kotlin.jvm.internal.o.g(roomType, "roomType");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new m0(this, i16, roomType, j16, i17, toUser, arrayList, z16, null), 3, null);
    }

    @Override // s85.a
    public boolean K() {
        this.f353946f.f();
        if (!A0()) {
            return false;
        }
        if (D0()) {
            y0();
            return false;
        }
        long j16 = this.f353964x;
        long j17 = this.f353965y;
        long j18 = this.f353942b.f210766d;
        boolean z16 = this.f353966z;
        long j19 = this.f353963w;
        VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
        voipButtonStatusStruct.f58780d = j16;
        voipButtonStatusStruct.f58781e = j17;
        voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
        voipButtonStatusStruct.p(String.valueOf(2));
        voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
        voipButtonStatusStruct.f58786j = j19;
        voipButtonStatusStruct.f58785i = System.currentTimeMillis();
        voipButtonStatusStruct.q("");
        voipButtonStatusStruct.k();
        return false;
    }

    @Override // s85.a
    public void L() {
        m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - android - onAudioMenuLoadingFinishAync", null);
        if (A0()) {
            if (D0()) {
                y0();
                return;
            }
            long j16 = this.f353964x;
            long j17 = this.f353965y;
            long j18 = this.f353942b.f210766d;
            boolean z16 = this.f353966z;
            long j19 = this.f353963w;
            String strValueOf = String.valueOf(this.f353946f.e().f284105b);
            VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
            voipButtonStatusStruct.f58780d = j16;
            voipButtonStatusStruct.f58781e = j17;
            voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
            voipButtonStatusStruct.p(String.valueOf(21));
            voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
            voipButtonStatusStruct.f58786j = j19;
            voipButtonStatusStruct.f58785i = System.currentTimeMillis();
            voipButtonStatusStruct.q(strValueOf);
            voipButtonStatusStruct.k();
        }
    }

    @Override // s85.a
    public void M() {
        m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - android - onBeforeToggleAudioMenuAsync", null);
        if (A0()) {
            if (D0()) {
                y0();
                return;
            }
            long j16 = this.f353964x;
            long j17 = this.f353965y;
            long j18 = this.f353942b.f210766d;
            boolean z16 = this.f353966z;
            long j19 = this.f353963w;
            String strValueOf = String.valueOf(this.f353946f.e().f284105b);
            VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
            voipButtonStatusStruct.f58780d = j16;
            voipButtonStatusStruct.f58781e = j17;
            voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
            voipButtonStatusStruct.p(String.valueOf(18));
            voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
            voipButtonStatusStruct.f58786j = j19;
            voipButtonStatusStruct.f58785i = System.currentTimeMillis();
            voipButtonStatusStruct.q(strValueOf);
            voipButtonStatusStruct.k();
        }
    }

    @Override // s85.a
    public void N(long j16, de4.t tVar, long j17, long j18) {
        m2.j("MicroMsg.VoIPMP.CoreV2", "onInviteSuccessAsync: " + tVar + " : " + j17 + " : " + j18, null);
        this.f353963w = 1;
        this.f353964x = j17;
        this.f353965y = j18;
        this.f353966z = true;
        w wVar = this.E;
        wVar.getClass();
        wVar.f354009a = this;
        a95.r rVar = this.f353948h;
        rVar.getClass();
        rVar.f1936o = wVar;
        this.f353962v = true;
        y0();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0043  */
    @Override // s85.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void O(java.util.ArrayList r19) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.p0.O(java.util.ArrayList):void");
    }

    @Override // s85.a
    public void P(boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - onNotifyCallerBeforeInitAudioAsync: " + z16, null);
        if (z16) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - ILink BluetoothQuickAccept Caller Scene", null);
            fd4.f fVar = fd4.f.f227957a;
            if (nd4.b0.f()) {
                BluetoothHeadset bluetoothHeadsetMa = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).ma(1);
                if (fd4.f.f227961e >= 2 || bluetoothHeadsetMa != null) {
                    if (bluetoothHeadsetMa != null) {
                        try {
                            Method declaredMethod = bluetoothHeadsetMa.getClass().getDeclaredMethod("voipCallStateChange", Integer.TYPE, String.class, String.class);
                            if (declaredMethod != null) {
                                declaredMethod.invoke(bluetoothHeadsetMa, 2, a3.f181960a.getPackageName(), "");
                            }
                        } catch (Exception unused) {
                            m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in on voip dialing come call", null);
                        }
                    }
                    m2.j("MicroMsg.VoIPShortCutAnswerHelper", "voip dialing come and set\u3000bl call state incoming", null);
                } else {
                    m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in on voip dialing cause not allow", null);
                }
            } else {
                m2.e("MicroMsg.VoIPShortCutAnswerHelper", "error happened in voip called this device not support", null);
            }
            fd4.f.f227957a.f();
            this.f353946f.g(de4.n.MAIN_UI_INVITING);
        }
    }

    @Override // s85.a
    public void Q(long j16) {
        if (A0()) {
            long j17 = this.f353964x;
            long j18 = this.f353965y;
            long j19 = this.f353942b.f210766d;
            boolean zG = g();
            boolean z16 = this.f353966z;
            VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
            voIPShortcutAnswerReportStruct.f58752d = j17;
            voIPShortcutAnswerReportStruct.f58753e = j18;
            voIPShortcutAnswerReportStruct.f58754f = (int) j19;
            voIPShortcutAnswerReportStruct.f58755g = zG ? 1 : 0;
            voIPShortcutAnswerReportStruct.f58757i = z16 ? 4 : 3;
            voIPShortcutAnswerReportStruct.o();
            voIPShortcutAnswerReportStruct.k();
        }
    }

    @Override // s85.a
    public de4.a R() {
        t85.a aVar;
        t85.t tVar = this.f353946f;
        wk.w wVar = ((t85.k) tVar.c()).f362404a;
        int i16 = wVar != null ? wVar.f392673a : 0;
        int i17 = wVar != null ? wVar.f392677e : 0;
        int iB = wVar != null ? wVar.b() : 0;
        t85.c cVarB = tVar.b();
        if (cVarB != null) {
            com.tencent.mm.plugin.voip.model.e eVar = ((t85.y) cVarB).f362428a;
            aVar = new t85.a(eVar != null ? eVar.L : 0, 0, eVar != null ? eVar.M : 0);
        } else {
            aVar = null;
        }
        ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).getClass();
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        int streamVolume = ((AudioManager) systemService).getStreamVolume(0);
        int i18 = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).f280458n;
        de4.a aVar2 = new de4.a();
        aVar2.f210603o = 0;
        boolean[] zArr = aVar2.f210612x;
        zArr[9] = true;
        aVar2.f210600i = i18;
        zArr[6] = true;
        aVar2.f210606r = iB;
        zArr[12] = true;
        aVar2.f210601m = i17;
        zArr[7] = true;
        aVar2.f210595d = i16;
        zArr[1] = true;
        aVar2.f210597f = i16;
        zArr[3] = true;
        aVar2.f210598g = aVar != null ? aVar.f362391a : 0;
        zArr[4] = true;
        aVar2.f210611w = aVar != null ? aVar.f362392b : 0;
        zArr[17] = true;
        aVar2.f210607s = streamVolume;
        zArr[13] = true;
        aVar2.f210599h = i18;
        zArr[5] = true;
        return aVar2;
    }

    @Override // s85.a
    public void S() {
        m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - android - onSwitchAudioDeviceByMenuAsync", null);
        this.C = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x01ff  */
    @Override // s85.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T(boolean r20, int r21, de4.s r22, de4.t r23, de4.a0 r24, de4.a0 r25, java.util.ArrayList r26, de4.n r27, de4.d r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.p0.T(boolean, int, de4.s, de4.t, de4.a0, de4.a0, java.util.ArrayList, de4.n, de4.d):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x00ed A[EDGE_INSN: B:231:0x00ed->B:161:0x00ed BREAK  A[LOOP:0: B:151:0x00cd->B:232:?], SYNTHETIC] */
    @Override // s85.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U(int r20, java.nio.ByteBuffer r21, int r22, int r23, int r24, int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.p0.U(int, java.nio.ByteBuffer, int, int, int, int):void");
    }

    @Override // s85.a
    public void V() {
        a95.r rVar = this.f353948h;
        if (rVar.f1927f == null) {
            m2.j("MicroMsg.VoIPMPRenderController", "start render ", null);
            rVar.b();
        }
        a95.a1 a1Var = rVar.f1923b;
        if (a1Var != null) {
            a1Var.e(false);
        }
        b95.g0 g0Var = rVar.f1927f;
        if (g0Var != null) {
            g0Var.c(false);
        }
        m2.j("MicroMsg.VoIPMPRenderController", "cameraHelper?.startCamera()", null);
        b95.g0 g0Var2 = rVar.f1927f;
        if (g0Var2 != null) {
            g0Var2.e(false);
        }
        a95.a1 a1Var2 = rVar.f1923b;
        if (a1Var2 != null) {
            a1Var2.f1817g = new a95.q(rVar);
        }
        if (A0()) {
            if (D0()) {
                y0();
                return;
            }
            long j16 = this.f353964x;
            long j17 = this.f353965y;
            long j18 = this.f353942b.f210766d;
            boolean z16 = this.f353966z;
            long j19 = this.f353963w;
            VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
            voipButtonStatusStruct.f58780d = j16;
            voipButtonStatusStruct.f58781e = j17;
            voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
            voipButtonStatusStruct.p(String.valueOf(5));
            voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
            voipButtonStatusStruct.f58786j = j19;
            voipButtonStatusStruct.f58785i = System.currentTimeMillis();
            voipButtonStatusStruct.q("");
            voipButtonStatusStruct.k();
        }
    }

    @Override // s85.a
    public void W(boolean z16) {
        a95.r rVar = this.f353948h;
        rVar.getClass();
        m2.j("MicroMsg.VoIPMPRenderController", "pauseCamera() called with: pause = " + z16, null);
        if (rVar.f1927f == null) {
            m2.j("MicroMsg.VoIPMPRenderController", "start render ", null);
            rVar.b();
        }
        b95.g0 g0Var = rVar.f1927f;
        if (((g0Var == null || g0Var.b()) ? false : true) && !z16) {
            m2.j("MicroMsg.VoIPMPRenderController", "pauseCamera start", null);
            b95.g0 g0Var2 = rVar.f1927f;
            if (g0Var2 != null) {
                g0Var2.e(false);
            }
        }
        b95.g0 g0Var3 = rVar.f1927f;
        if (g0Var3 != null) {
            g0Var3.c(z16);
        }
        a95.a1 a1Var = rVar.f1923b;
        if (a1Var != null) {
            a1Var.e(z16);
        }
        b95.g0 g0Var4 = rVar.f1927f;
        if (g0Var4 != null) {
            g0Var4.f();
        }
    }

    @Override // s85.a
    public void X() {
        StringBuilder sb6 = new StringBuilder("pauseRing: ringing ");
        p95.e eVar = this.f353947g;
        sb6.append(eVar.f325897e);
        m2.j("MicroMsg.VoIPMPRingtoneController", sb6.toString(), null);
        if (eVar.f325897e) {
            ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ga();
        }
    }

    @Override // s85.a
    public void Y(int i16) {
        a95.a1 a1Var;
        ConcurrentHashMap concurrentHashMap;
        a95.r rVar = this.f353948h;
        rVar.getClass();
        m2.j("MicroMsg.VoIPMPRenderController", "release texture for " + i16, null);
        b95.g0 g0Var = rVar.f1927f;
        if (g0Var != null) {
            g0Var.c(false);
        }
        a95.a1 a1Var2 = rVar.f1923b;
        if (a1Var2 != null) {
            a1Var2.e(false);
        }
        a95.a1 a1Var3 = rVar.f1923b;
        if (a1Var3 != null && (concurrentHashMap = a1Var3.f1822l) != null) {
            concurrentHashMap.clear();
        }
        a95.i iVar = rVar.f1922a;
        if (iVar != null) {
            m2.j("MicroMsg.ILinkVoIP.FlutterTextureManager", "releaseTexture " + i16, null);
            SparseArray sparseArray = iVar.f1868b;
            a95.a aVar = (a95.a) sparseArray.get(i16);
            if (aVar != null) {
                a95.e eVar = iVar.f1872f;
                if (eVar != null && (a1Var = ((a95.p) eVar).f1911a.f1923b) != null) {
                    a1Var.g(i16, aVar);
                }
                aVar.f1804d.release();
            }
            sparseArray.delete(i16);
        }
        rVar.f1927f = null;
    }

    @Override // s85.a
    public void Z() {
        this.f353948h.e();
    }

    @Override // s85.a
    public void a(String surfaceId) {
        kotlin.jvm.internal.o.g(surfaceId, "surfaceId");
        m2.e("MicroMsg.VoIPMP.CoreV2", "Unimplemented @harrishzhou", null);
    }

    @Override // s85.a
    public void a0() {
        fm3.v vVarDa;
        StringBuilder sb6 = new StringBuilder("resumeRing: ringing ");
        p95.e eVar = this.f353947g;
        sb6.append(eVar.f325897e);
        m2.j("MicroMsg.VoIPMPRingtoneController", sb6.toString(), null);
        if (eVar.f325897e && (vVarDa = ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).da()) != null) {
            vVarDa.d(cm3.b.f25259g);
        }
    }

    @Override // s85.a
    public void b(int i16) {
        a95.r rVar = this.f353948h;
        rVar.getClass();
        m2.j("MicroMsg.VoIPMPRenderController", "bindSelfMid: " + i16, null);
        rVar.f1939r = i16;
        b95.g0 g0Var = rVar.f1927f;
        if (g0Var != null) {
            g0Var.a(i16);
        }
        a95.i iVar = rVar.f1922a;
        if (iVar != null) {
            iVar.f1871e = rVar.f1939r;
        }
    }

    @Override // s85.a
    public void b0() {
        p95.e eVar = this.f353947g;
        de5.c cVar = eVar.f325901i;
        if (cVar != null) {
            cVar.cancel(false);
        }
        float fPa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Pa(new RepairerConfigVoIPMPNewComingVolume());
        eVar.f325903k.a(fPa, fPa);
        eVar.f325903k.g(0L);
        eVar.f325903k.f();
        eVar.f325900h.a(eVar.f325902j.i(), null);
        eVar.f325900h.b();
        rd5.u0 u0Var = rd5.t0.f344539d;
        p95.a aVar = new p95.a(eVar);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        eVar.f325901i = t0Var.z(aVar, 8000L, false);
    }

    @Override // s85.a
    public void c(int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        this.f353949i.c(i16, false);
    }

    @Override // s85.a
    public void c0(boolean z16) {
        q95.e eVar = this.f353950j;
        if (eVar != null) {
            if (eVar.f334012d == z16) {
                m2.e("MicroMsg.VoIPMPSensorController", "repeat", null);
                return;
            }
            eVar.f334012d = z16;
            if (!z16) {
                eVar.a();
                return;
            }
            eVar.f334010b = ((u7) ((oh5.n) eVar.f334014f).getValue()).a(new q95.a(eVar)) ? 0L : -1L;
            ((SensorController) ((oh5.n) eVar.f334013e).getValue()).b(eVar.f334015g);
            m2.j("MicroMsg.VoIPMPSensorController", "enable()", null);
        }
    }

    @Override // s85.a
    public void d(ArrayList arrayList) {
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.e(arrayList, j.f353907a);
    }

    @Override // s85.a
    public void d0(long j16, int i16, int i17, int i18) {
        m2.e("MicroMsg.VoIPMP.CoreV2", "Unimplemented @harrishzhou", null);
    }

    @Override // s85.a
    public void e(de4.j jVar) {
        if (A0() && !this.B) {
            if (this.f353966z) {
                if (this.f353963w >= 4) {
                    long j16 = this.f353964x;
                    long j17 = this.f353965y;
                    long j18 = this.f353942b.f210766d;
                    boolean zG = g();
                    boolean z16 = this.B;
                    boolean z17 = this.f353966z;
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct.f58752d = j16;
                    voIPShortcutAnswerReportStruct.f58753e = j17;
                    voIPShortcutAnswerReportStruct.f58754f = (int) j18;
                    voIPShortcutAnswerReportStruct.f58755g = zG ? 1 : 0;
                    voIPShortcutAnswerReportStruct.f58756h = z16 ? 1 : 0;
                    voIPShortcutAnswerReportStruct.f58757i = z17 ? 6 : 1;
                    voIPShortcutAnswerReportStruct.o();
                    voIPShortcutAnswerReportStruct.k();
                } else {
                    long j19 = this.f353964x;
                    long j26 = this.f353965y;
                    long j27 = this.f353942b.f210766d;
                    boolean zG2 = g();
                    boolean z18 = this.B;
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct2 = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct2.f58752d = j19;
                    voIPShortcutAnswerReportStruct2.f58753e = j26;
                    voIPShortcutAnswerReportStruct2.f58754f = (int) j27;
                    voIPShortcutAnswerReportStruct2.f58755g = zG2 ? 1 : 0;
                    voIPShortcutAnswerReportStruct2.f58756h = z18 ? 1 : 0;
                    voIPShortcutAnswerReportStruct2.f58757i = 5;
                    voIPShortcutAnswerReportStruct2.o();
                    voIPShortcutAnswerReportStruct2.k();
                }
            } else if (this.f353963w >= 4) {
                long j28 = this.f353964x;
                long j29 = this.f353965y;
                long j36 = this.f353942b.f210766d;
                boolean zG3 = g();
                boolean z19 = this.B;
                boolean z26 = this.f353966z;
                VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct3 = new VoIPShortcutAnswerReportStruct();
                voIPShortcutAnswerReportStruct3.f58752d = j28;
                voIPShortcutAnswerReportStruct3.f58753e = j29;
                voIPShortcutAnswerReportStruct3.f58754f = (int) j36;
                voIPShortcutAnswerReportStruct3.f58755g = zG3 ? 1 : 0;
                voIPShortcutAnswerReportStruct3.f58756h = z19 ? 1 : 0;
                voIPShortcutAnswerReportStruct3.f58757i = z26 ? 6 : 1;
                voIPShortcutAnswerReportStruct3.o();
                voIPShortcutAnswerReportStruct3.k();
            } else {
                int i16 = jVar == null ? -1 : g.f353894b[jVar.ordinal()];
                if (i16 == 1) {
                    long j37 = this.f353964x;
                    long j38 = this.f353965y;
                    long j39 = this.f353942b.f210766d;
                    boolean zG4 = g();
                    boolean z27 = this.f353966z;
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct4 = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct4.f58752d = j37;
                    voIPShortcutAnswerReportStruct4.f58753e = j38;
                    voIPShortcutAnswerReportStruct4.f58754f = (int) j39;
                    voIPShortcutAnswerReportStruct4.f58755g = zG4 ? 1 : 0;
                    voIPShortcutAnswerReportStruct4.f58757i = z27 ? 4 : 3;
                    voIPShortcutAnswerReportStruct4.o();
                    voIPShortcutAnswerReportStruct4.k();
                } else if (i16 == 2) {
                    long j46 = this.f353964x;
                    long j47 = this.f353965y;
                    long j48 = this.f353942b.f210766d;
                    boolean zG5 = g();
                    boolean z28 = this.B;
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct5 = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct5.f58752d = j46;
                    voIPShortcutAnswerReportStruct5.f58753e = j47;
                    voIPShortcutAnswerReportStruct5.f58754f = (int) j48;
                    voIPShortcutAnswerReportStruct5.f58755g = zG5 ? 1 : 0;
                    voIPShortcutAnswerReportStruct5.f58756h = z28 ? 1 : 0;
                    voIPShortcutAnswerReportStruct5.f58757i = 2;
                    voIPShortcutAnswerReportStruct5.o();
                    voIPShortcutAnswerReportStruct5.k();
                }
            }
        }
        this.f353963w = 5;
        y0();
        this.f353963w = 0;
        this.f353964x = 0L;
        this.f353965y = 0L;
        this.f353966z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.f353962v = false;
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new k(this, null), 3, null);
        fd4.f fVar = fd4.f.f227957a;
        fd4.f.f227963g = fd4.g.f227964d;
        fd4.e.f227955e.set(false);
        boolean z29 = pb.f197343a;
        pb.f197343a = false;
        o0 observer = this.F;
        kotlin.jvm.internal.o.g(observer, "observer");
        ((ArrayList) pb.f197344b).remove(observer);
    }

    @Override // s85.a
    public void e0(boolean z16) {
        Activity activity;
        m2.j("MicroMsg.VoIPMP.CoreV2", "setSplitScreen() called with: split = " + z16, null);
        WeakReference weakReference = this.f353953m;
        if (weakReference == null || (activity = (Activity) weakReference.get()) == null) {
            m2.e("MicroMsg.VoIPMP.CoreV2", "setSplitScreen: activity is null", null);
            return;
        }
        if (z16) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "split screen", null);
            vd.g(activity.getTaskId(), 2);
            WeakReference weakReference2 = this.f353953m;
            ui.i(weakReference2 != null ? (Activity) weakReference2.get() : null, true, true);
            return;
        }
        m2.j("MicroMsg.VoIPMP.CoreV2", "merge screen", null);
        vd.g(activity.getTaskId(), 0);
        WeakReference weakReference3 = this.f353953m;
        ui.a(weakReference3 != null ? (Activity) weakReference3.get() : null, true, true);
    }

    @Override // s85.a
    public boolean f(de4.t tVar) {
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a)) {
            return true;
        }
        h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
        Context context = a3.f181960a;
        ((g70.f) iVar).Fa(context, 9, context.getString(R.string.kbt), new l(this, tVar), po4.a.a());
        return false;
    }

    @Override // s85.a
    public void f0(boolean z16) {
        this.f353948h.f(z16);
        if (A0()) {
            if (D0()) {
                y0();
                return;
            }
            long j16 = this.f353964x;
            long j17 = this.f353965y;
            long j18 = this.f353942b.f210766d;
            boolean z17 = this.f353966z;
            long j19 = this.f353963w;
            int i16 = z16 ? 7 : 8;
            VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
            voipButtonStatusStruct.f58780d = j16;
            voipButtonStatusStruct.f58781e = j17;
            voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
            voipButtonStatusStruct.p(String.valueOf(i16));
            voipButtonStatusStruct.f58783g = z17 ? 1L : 2L;
            voipButtonStatusStruct.f58786j = j19;
            voipButtonStatusStruct.f58785i = System.currentTimeMillis();
            voipButtonStatusStruct.q("");
            voipButtonStatusStruct.k();
        }
    }

    @Override // s85.a
    public void g0(String str) {
        if (str != null) {
            ((s95.o) bv4.n0.c(s95.o.class)).showFinishCallFloatCard(str);
        }
    }

    @Override // s85.a
    public void h(String str) {
        String string;
        z85.b.f442850a.a();
        i8 i8Var = new i8();
        i8Var.setType(50);
        i8Var.h1(System.currentTimeMillis());
        i8Var.C1(6);
        i8Var.p1(2);
        i8Var.G1(str);
        if (ho.b.a()) {
            string = "[" + a3.f181960a.getString(R.string.mdh) + ']';
        } else {
            string = a3.f181960a.getString(R.string.mdi);
            kotlin.jvm.internal.o.d(string);
        }
        i8Var.g1(string);
        w7 w7Var = ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d;
        kotlin.jvm.internal.o.e(w7Var, "null cannot be cast to non-null type com.tencent.mm.model.IOnNewMsgNotify");
        ((f8) w7Var).a(i8Var);
    }

    @Override // s85.a
    public void h0(de4.t tVar) {
        int i16 = tVar == de4.t.MP_ROOM_TYPE_VIDEO ? R.string.lfi : R.string.lhu;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(a3.f181960a);
        r1Var.g(a3.f181960a.getString(i16));
        r1Var.n(a3.f181960a.getString(R.string.lo7));
        r1Var.r();
    }

    @Override // s85.a
    public boolean i(String str, de4.t tVar) {
        if (str != null) {
            return ((s95.o) bv4.n0.c(s95.o.class)).f9(str, tVar == de4.t.MP_ROOM_TYPE_VIDEO);
        }
        return false;
    }

    @Override // s85.a
    public void i0(String str) {
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new n0(this, str, null), 3, null);
    }

    @Override // s85.a
    public boolean j() {
        StringBuilder sb6 = new StringBuilder("checkVirtualBackgroundState: enable ");
        a95.r rVar = this.f353948h;
        sb6.append(rVar.f1925d);
        m2.j("MicroMsg.VoIPMPRenderController", sb6.toString(), null);
        return rVar.f1925d;
    }

    @Override // s85.a
    public void j0(String str) {
        if (str == null) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(a3.f181960a);
            r1Var.g(a3.f181960a.getString(R.string.lo8));
            r1Var.n(a3.f181960a.getString(R.string.lo7));
            r1Var.r();
            return;
        }
        m2.j("MicroMsg.VoIPMP.CoreV2", "unsafe talking, need verification ".concat(str), null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
        tw4.f.g(a3.f181960a);
    }

    @Override // s85.a
    public void k() {
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new m(null), 3, null);
    }

    @Override // s85.a
    public boolean k0(boolean z16, int i16, int i17, int i18) throws IllegalStateException {
        long j16 = i16;
        long j17 = i17;
        long j18 = i18;
        t85.t tVar = this.f353946f;
        tVar.getClass();
        m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", "putModelMd5() called with: sampleRate = " + j16, null);
        StringBuilder sb6 = new StringBuilder();
        com.tencent.mm.plugin.voip.model.t1 t1Var = com.tencent.mm.plugin.voip.model.t1.f166754a;
        t1Var.c(sb6, 112, j16 <= 16000 ? 3 : 4);
        if (sb6.length() > 0) {
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            byte[] bArrK = wk5.i0.k(string);
            com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrK.length);
            byteBufferAllocateDirect.put(bArrK);
            f0Var.C(951, byteBufferAllocateDirect, bArrK.length);
        }
        StringBuilder sb7 = new StringBuilder();
        t1Var.c(sb7, 112, 13);
        if (sb7.length() > 0) {
            String string2 = sb7.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            byte[] bArrK2 = wk5.i0.k(string2);
            com.tencent.mm.plugin.voipmp.platform.f0 f0Var2 = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(bArrK2.length);
            byteBufferAllocateDirect2.put(bArrK2);
            f0Var2.C(970, byteBufferAllocateDirect2, bArrK2.length);
        }
        if (j16 <= 16000) {
            StringBuilder sb8 = new StringBuilder();
            t1Var.c(sb8, 112, 7);
            if (sb8.length() > 0) {
                String string3 = sb8.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                byte[] bArrK3 = wk5.i0.k(string3);
                com.tencent.mm.plugin.voipmp.platform.f0 f0Var3 = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
                ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(bArrK3.length);
                byteBufferAllocateDirect3.put(bArrK3);
                f0Var3.C(952, byteBufferAllocateDirect3, bArrK3.length);
            }
        }
        boolean zCa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Ca();
        int iFa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).fa();
        int iGa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ga();
        m2.j("MicroMsg.AudioPlayerImpl", "WaveHAid, flag:%s, type:%s, device:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa));
        if (zCa) {
            byte[] bArr = {(byte) (iFa & 255), (byte) ((iFa >> 8) & 255), (byte) ((iFa >> 16) & 255), (byte) ((iFa >> 24) & 255), (byte) (iGa & 255), (byte) ((iGa >> 8) & 255), (byte) ((iGa >> 16) & 255), (byte) ((iGa >> 24) & 255)};
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX, ByteBuffer.allocateDirect(8).order(ByteOrder.LITTLE_ENDIAN).put(bArr), 8);
            m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", "WaveHAid, params:%d,%d,%d,%d,%d,%d,%d,%d, size:%d, buffer:%d,%d", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[5]), Byte.valueOf(bArr[6]), Byte.valueOf(bArr[7]), 8, Byte.valueOf(byteBufferWrap.get()), Byte.valueOf(byteBufferWrap.get()));
        }
        m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", "startPlay() called with: speakerOn = " + z16 + ", sampleRate = " + j16 + ", channels = " + j17 + ", frameDuration = " + j18 + ", curPlayer= " + tVar.b(), null);
        t85.y yVar = (t85.y) tVar.b();
        yVar.getClass();
        m2.j("MicroMsg.AudioPlayerImpl", "release: ", null);
        com.tencent.mm.plugin.voip.model.e eVar = yVar.f362428a;
        if (eVar != null) {
            eVar.e();
        }
        com.tencent.mm.plugin.voip.model.e eVar2 = yVar.f362428a;
        if (eVar2 != null) {
            eVar2.f();
        }
        yVar.f362428a = null;
        tVar.f362416f = z16;
        t85.y yVar2 = (t85.y) tVar.b();
        yVar2.f362430c = tVar.f362417g;
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(r3.a(null, 1, null))), null, null, new t85.x(yVar2, (int) j16, z16, (int) j17, (int) j18, new t85.p(), null), 3, null);
        return true;
    }

    @Override // s85.a
    public void l() {
        a95.r rVar = this.f353948h;
        rVar.getClass();
        m2.j("MicroMsg.VoIPMPRenderController", "closeCamera", null);
        b95.g0 g0Var = rVar.f1927f;
        if (g0Var != null) {
            m2.j("MicroMsg.ILinkVoIPCameraHelper", "stopCamera: ", null);
            g0Var.f13587o = false;
            rd4.a aVar = g0Var.f13581f;
            if (aVar != null) {
                aVar.e();
            }
        }
        if (A0()) {
            if (D0()) {
                y0();
                return;
            }
            long j16 = this.f353964x;
            long j17 = this.f353965y;
            long j18 = this.f353942b.f210766d;
            boolean z16 = this.f353966z;
            long j19 = this.f353963w;
            VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
            voipButtonStatusStruct.f58780d = j16;
            voipButtonStatusStruct.f58781e = j17;
            voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
            voipButtonStatusStruct.p(String.valueOf(6));
            voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
            voipButtonStatusStruct.f58786j = j19;
            voipButtonStatusStruct.f58785i = System.currentTimeMillis();
            voipButtonStatusStruct.q("");
            voipButtonStatusStruct.k();
        }
    }

    @Override // s85.a
    public boolean l0(int i16, int i17, int i18, boolean z16) throws IllegalStateException {
        long j16 = i18;
        StringBuilder sb6 = new StringBuilder("startRecord, curRecorder ");
        t85.t tVar = this.f353946f;
        sb6.append(tVar.c());
        m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", sb6.toString(), null);
        ((t85.k) tVar.c()).a();
        t85.f fVarC = tVar.c();
        int i19 = i16;
        int i26 = i17;
        int i27 = (int) j16;
        t85.q qVar = new t85.q();
        t85.r rVar = new t85.r();
        t85.k kVar = (t85.k) fVarC;
        kVar.getClass();
        m2.j("MicroMsg.VoIPMPAudioCapturer", "startRecord() called with: sampleRate = " + i19 + ", channels = " + i26 + ", frameDuration = " + i27 + ", audioDataGetter = " + qVar, null);
        wk.w wVar = new wk.w(i19, i26, 1);
        wVar.g(i27);
        wVar.j(true);
        wVar.f(true);
        wVar.f392685m = -19;
        wVar.h(1, false);
        wVar.i(true);
        wVar.f392697y = new t85.j(kVar, qVar, rVar);
        kVar.f362404a = wVar;
        boolean zK = wVar.k();
        if (z16) {
            tVar.f();
        }
        tVar.f362415e = z16;
        tVar.getClass();
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.u(!z16 && zK, t85.s.f362410a);
        return zK;
    }

    @Override // s85.a
    public boolean m(de4.e eVar) {
        StringBuilder sb6 = new StringBuilder("deviceRouteToAsync -> ");
        sb6.append(eVar != null ? eVar.b() : null);
        m2.j("MicroMsg.VoIPMP.CoreV2", sb6.toString(), null);
        if (eVar == null) {
            this.C = false;
            return false;
        }
        t85.t tVar = this.f353946f;
        String strValueOf = String.valueOf(tVar.e().f284105b);
        jt.r0 r0VarE = tVar.e();
        String str = eVar.f210665h[2] ? eVar.f210662e : "";
        int i16 = eVar.b().f210671d;
        if (i16 == 4) {
            m2.j("MicroMsg.VoIPMP.CoreV2", "krxkli - deviceRouteTo Bluetooth, run now rewriteVoIPShortCutBluetoothStatus", null);
            fd4.f fVar = fd4.f.f227957a;
            int iOrdinal = fd4.f.f227963g.ordinal();
            if (iOrdinal == 0) {
                m2.j("MicroMsg.VoIPShortCutAnswerHelper", "krxkli - rewriteVoIPShortCutBluetoothStatus: VoIPShortCutBluetoothState_Invalid", null);
            } else if (iOrdinal == 1) {
                m2.j("MicroMsg.VoIPShortCutAnswerHelper", "krxkli - rewriteVoIPShortCutBluetoothStatus: VoIPShortCutBluetoothState_CallingCome", null);
                fVar.e();
            } else if (iOrdinal == 2) {
                m2.j("MicroMsg.VoIPShortCutAnswerHelper", "krxkli - rewriteVoIPShortCutBluetoothStatus: VoIPShortCutBluetoothState_Dialing", null);
                fVar.f();
            } else if (iOrdinal == 3) {
                m2.j("MicroMsg.VoIPShortCutAnswerHelper", "krxkli - rewriteVoIPShortCutBluetoothStatus: VoIPShortCutBluetoothState_CalledAccept", null);
                fVar.c();
            } else if (iOrdinal == 4) {
                m2.j("MicroMsg.VoIPShortCutAnswerHelper", "krxkli - rewriteVoIPShortCutBluetoothStatus: VoIPShortCutBluetoothState_CalledCancel", null);
                fVar.d();
            }
        }
        int i17 = eVar.b().f210671d;
        tVar.d().getClass();
        ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).lb(i17, true);
        if (A0()) {
            int i18 = r0VarE.f284104a;
            if (!(i18 != i16)) {
                return true;
            }
            if (D0()) {
                y0();
            } else {
                boolean z16 = this.C;
                if (z16) {
                    str = strValueOf + '#' + str;
                }
                int i19 = z16 ? 19 : 20;
                o95.b bVar = o95.b.f317484a;
                long j16 = this.f353964x;
                long j17 = this.f353965y;
                long j18 = this.f353942b.f210766d;
                boolean z17 = this.f353966z;
                long j19 = this.f353963w;
                kotlin.jvm.internal.o.d(str);
                bVar.a(j16, j17, j18, z17, j19, i19, str);
                if (i18 == 1) {
                    bVar.a(this.f353964x, this.f353965y, this.f353942b.f210766d, this.f353966z, this.f353963w, 4, str);
                } else if (i16 == 1) {
                    bVar.a(this.f353964x, this.f353965y, this.f353942b.f210766d, this.f353966z, this.f353963w, 3, str);
                }
            }
        }
        this.C = false;
        return true;
    }

    @Override // s85.a
    public void m0() {
        a95.r rVar = this.f353948h;
        rVar.getClass();
        m2.j("MicroMsg.VoIPMPRenderController", "start render ", null);
        rVar.b();
    }

    @Override // s85.a
    public void n(boolean z16) {
        p95.e eVar = this.f353947g;
        eVar.f325896d = false;
        m2.j("MicroMsg.VoIPMPRingtoneController", "endRing() called with: speakerOn = " + z16, null);
        Bundle bundle = new Bundle();
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "end");
        bundle.putInt("streamType", nf1.f.f310832h.g(((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).Ca()));
        ((tl3.u) ((tl3.j) bv4.n0.c(tl3.j.class))).ma(tl3.i.ILINK_VOIP, bundle);
        eVar.f325897e = false;
    }

    @Override // s85.a
    public void n0(String str, de4.t tVar, boolean z16) {
        m2.j("MicroMsg.VoIPMP.CoreV2", "startRing() called with: username = " + str + ", roomType = " + tVar + ", roomRole = " + z16, null);
        if (g()) {
            this.f353952l.getClass();
            if ((fd4.f.f227957a.b() && !fd4.f.f227962f) && z16) {
                m2.j("MicroMsg.VoIPMP.CoreV2", "use bluetooth quick connect, block ring", null);
                return;
            }
        }
        if (str != null) {
            boolean z17 = tVar == de4.t.MP_ROOM_TYPE_VIDEO;
            boolean z18 = !z16;
            p95.e eVar = this.f353947g;
            eVar.getClass();
            eVar.f325893a = str;
            eVar.f325894b = z17;
            eVar.f325895c = z18;
            eVar.f325896d = true;
        }
    }

    @Override // s85.a
    public void o(String str, de4.t tVar, boolean z16) {
        m2.o("MicroMsg.VoIPMP.CoreV2", "launchNotify", new Object[0]);
        fd4.f.f227958b = 3;
        if (str == null || tVar == null) {
            return;
        }
        ((s95.o) bv4.n0.c(s95.o.class)).qa(str, tVar);
        q95.l lVar = this.f353951k;
        lVar.getClass();
        m2.j("MicroMsg.VoIPMPSystemStatusController", "registerScreenBroadcastReceiver: ", null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        a3.f181960a.registerReceiver((VoIPMPSystemStatusController$screenStateReceiver$2$1) ((oh5.n) lVar.f334023b).getValue(), intentFilter);
        lVar.f334022a = true;
    }

    @Override // s85.a
    public boolean o0() {
        m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", "stopPlayer, curPlayer " + this.f353946f.b(), null);
        return true;
    }

    @Override // s85.a
    public void p() {
        o oVar = new o(this);
        a95.r rVar = this.f353948h;
        rVar.getClass();
        b95.g0 g0Var = rVar.f1927f;
        if (g0Var == null) {
            oVar.invoke();
            return;
        }
        a95.j jVar = new a95.j(oVar);
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "exchangeCamera: ", null);
        kotlinx.coroutines.l.d(g0Var.f13579d, null, null, new b95.z(g0Var, jVar, null), 3, null);
        m2.j("MicroMsg.VoIPMPRenderController", "flipCamera", null);
    }

    @Override // s85.a
    public boolean p0() {
        StringBuilder sb6 = new StringBuilder("stopRecord, curRecorder ");
        t85.t tVar = this.f353946f;
        sb6.append(tVar.c());
        m2.j("MicroMsg.VoIPMP.VoIPMPAudioController", sb6.toString(), null);
        ((t85.k) tVar.c()).a();
        tVar.getClass();
        com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
        boolean z16 = tVar.f362415e;
        f0Var.u(false, t85.s.f362410a);
        return true;
    }

    @Override // s85.a
    public long q() {
        z85.b bVar = z85.b.f442850a;
        return z85.b.f442852c ^ 1;
    }

    @Override // s85.a
    public void q0() {
        this.f353947g.b();
    }

    @Override // s85.a
    public ArrayList r() {
        this.f353946f.getClass();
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
    public void r0() {
        p95.e eVar = this.f353947g;
        de5.c cVar = eVar.f325901i;
        if (cVar != null) {
            cVar.cancel(false);
        }
        eVar.f325903k.k();
        eVar.f325900h.c();
    }

    @Override // s85.a
    public de4.e s() throws Resources.NotFoundException {
        jt.r0 r0VarE = this.f353946f.e();
        de4.e eVar = new de4.e();
        eVar.c(r0VarE.f284107d);
        String string = r0VarE.f284105b;
        if (string == null) {
            string = a3.f181960a.getResources().getString(R.string.a6p);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        eVar.e(string);
        eVar.f(de4.f.a(r0VarE.f284104a));
        eVar.d(true);
        return eVar;
    }

    @Override // s85.a
    public boolean s0() {
        t85.t tVar = this.f353946f;
        tVar.f362415e = false;
        t85.k kVar = (t85.k) tVar.c();
        kVar.getClass();
        m2.j("MicroMsg.VoIPMPAudioCapturer", "unMuteMicrophone", null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        byteBufferAllocateDirect.put((byte) 1);
        byteBufferAllocateDirect.position(0);
        com.tencent.mm.plugin.voipmp.platform.f0.f167272b.C(413, byteBufferAllocateDirect, 1);
        wk.w wVar = kVar.f362404a;
        if (wVar != null) {
            wVar.n(false);
        }
        if (A0()) {
            if (D0()) {
                y0();
            } else {
                long j16 = this.f353964x;
                long j17 = this.f353965y;
                long j18 = this.f353942b.f210766d;
                boolean z16 = this.f353966z;
                long j19 = this.f353963w;
                VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
                voipButtonStatusStruct.f58780d = j16;
                voipButtonStatusStruct.f58781e = j17;
                voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
                voipButtonStatusStruct.p(String.valueOf(1));
                voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
                voipButtonStatusStruct.f58786j = j19;
                voipButtonStatusStruct.f58785i = System.currentTimeMillis();
                voipButtonStatusStruct.q("");
                voipButtonStatusStruct.k();
            }
        }
        return true;
    }

    @Override // s85.a
    public long t(int i16) {
        m2.e("MicroMsg.VoIPMP.CoreV2", "Unimplemented @harrishzhou", null);
        return 0L;
    }

    @Override // s85.a
    public f u() {
        int[] iArr;
        n95.d dVar;
        a95.r rVar = this.f353948h;
        a95.i iVar = rVar.f1922a;
        int i16 = (iVar != null ? iVar.f1873g : 0) | rVar.f1930i | rVar.f1931j | rVar.f1932k | rVar.f1933l | 0;
        rVar.f1930i = 0;
        rVar.f1931j = 8;
        rVar.f1932k = 0;
        rVar.f1933l = 32;
        a95.a1 a1Var = rVar.f1923b;
        if (a1Var != null) {
            iArr = new int[5];
            int i17 = 0;
            while (true) {
                dVar = a1Var.f1819i;
                if (i17 >= 5) {
                    break;
                }
                dVar.getClass();
                iArr[i17] = 0;
                i17++;
            }
            ConcurrentHashMap concurrentHashMap = dVar.f309463c;
            Set<String> setKeySet = concurrentHashMap.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "<get-keys>(...)");
            int i18 = 0;
            int i19 = -1;
            for (String str : setKeySet) {
                if (concurrentHashMap.get(str) != null && dVar.f309464d != 0) {
                    Integer num = (Integer) concurrentHashMap.get(str);
                    if (num == null) {
                        num = 0;
                    }
                    int iB = fi5.d.b((num.intValue() / dVar.f309464d) * 100);
                    if (iB > 0) {
                        int i26 = iB <= 10 ? 0 : iB <= 20 ? 1 : iB <= 40 ? 2 : iB <= 50 ? 3 : iB <= 80 ? 4 : 5;
                        kotlin.jvm.internal.o.d(str);
                        if (wk5.n0.y(str, "camera", false)) {
                            ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, i26 + 1, 1L);
                            iArr[0] = iB;
                        } else if (wk5.n0.y(str, "local_render", false)) {
                            ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, 7 + i26, 1L);
                            iArr[1] = iB;
                        } else if (wk5.n0.y(str, "process", false)) {
                            ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, 13 + i26, 1L);
                        } else if (wk5.n0.y(str, "decode", false)) {
                            if (i18 > 0) {
                                if (iB > 20) {
                                    i18++;
                                    iArr[3] = iB;
                                }
                                iArr[4] = i18;
                            } else {
                                if (i19 == -1) {
                                    i19 = i26;
                                }
                                iArr[3] = iB;
                                i18 = 1;
                            }
                        }
                    }
                }
            }
            if (i18 > 1) {
                ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, 25L, i18);
            } else if (i19 != -1) {
                ((s95.o) bv4.n0.c(s95.o.class)).u2(2093L, 19 + i19, 1L);
            }
            concurrentHashMap.clear();
            dVar.f309464d = 0;
        } else {
            iArr = new int[5];
            for (int i27 = 0; i27 < 5; i27++) {
                iArr[i27] = 0;
            }
        }
        return new f(iArr[0], iArr[1], iArr[2], iArr[3], i16);
    }

    @Override // s85.a
    public void u0(String str, de4.h hVar) {
    }

    @Override // s85.a
    public de4.z v(int i16) {
        if (this.f353958r) {
            de4.z zVarA = this.f353948h.a(i16);
            m2.j("MicroMsg.VoIPMP.CoreV2", "getRenderTexture for " + i16 + " ret " + zVarA.f210792d, null);
            return zVarA;
        }
        m2.j("MicroMsg.VoIPMP.CoreV2", "no engine !!!", null);
        de4.z zVar = new de4.z();
        zVar.f210794f = 1.0d;
        boolean[] zArr = zVar.f210797i;
        zArr[3] = true;
        zVar.f210793e = 0L;
        zArr[2] = true;
        zVar.f210792d = 0L;
        zArr[1] = true;
        zVar.f210795g = 0.0d;
        zArr[4] = true;
        zVar.f210796h = 0.0d;
        zArr[5] = true;
        return zVar;
    }

    @Override // s85.a
    public void v0(String str) {
        x85.h hVar = this.f353954n;
        if (kotlin.jvm.internal.o.b(hVar.f421547c.f14655k, str)) {
            hVar.f421545a = new h0(this, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0013  */
    @Override // s85.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object w(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.p0.w(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // s85.a
    public void x() {
        ((s95.o) bv4.n0.c(s95.o.class)).Lc();
    }

    @Override // s85.a
    public void y(de4.t tVar, long j16) {
        this.G = null;
        this.H = false;
        x85.h.b(this.f353954n, false, 1, null);
    }

    public final void y0() {
        rd4.a aVar;
        boolean z16 = this.f353942b == de4.t.MP_ROOM_TYPE_VIDEO;
        t85.t tVar = this.f353946f;
        boolean z17 = true ^ tVar.f362415e;
        boolean z18 = tVar.f362416f;
        a95.r rVar = this.f353948h;
        b95.g0 g0Var = rVar.f1927f;
        boolean zB = g0Var != null ? g0Var.b() : false;
        m2.j("MicroMsg.VoIPMPRenderController", "checkVirtualBackgroundState: enable " + rVar.f1925d, null);
        boolean z19 = rVar.f1925d;
        b95.g0 g0Var2 = rVar.f1927f;
        kd4.a aVar2 = new kd4.a(z16, z17, z18, zB, z19, (g0Var2 == null || (aVar = g0Var2.f13581f) == null) ? false : aVar.f344459a, this.A);
        long j16 = this.f353964x;
        long j17 = this.f353965y;
        long j18 = this.f353942b.f210766d;
        boolean z26 = this.f353966z;
        long j19 = this.f353963w;
        String strValueOf = String.valueOf(tVar.e().f284105b);
        VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
        voipButtonStatusStruct.f58780d = j16;
        voipButtonStatusStruct.f58781e = j17;
        voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
        voipButtonStatusStruct.f58783g = z26 ? 1L : 2L;
        voipButtonStatusStruct.p(aVar2.toString());
        voipButtonStatusStruct.f58786j = j19;
        voipButtonStatusStruct.f58785i = System.currentTimeMillis();
        voipButtonStatusStruct.q(strValueOf);
        voipButtonStatusStruct.k();
    }

    @Override // s85.a
    public void z() {
        p95.e eVar = this.f353947g;
        o3 o3Var = eVar.f325899g;
        if (o3Var != null) {
            o3Var.z();
        }
        eVar.f325899g = null;
    }

    public final void z0(int i16) {
        if (A0()) {
            if (D0()) {
                y0();
                return;
            }
            long j16 = this.f353964x;
            long j17 = this.f353965y;
            long j18 = this.f353942b.f210766d;
            boolean z16 = this.f353966z;
            long j19 = this.f353963w;
            String strValueOf = String.valueOf(this.f353946f.e().f284105b);
            VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
            voipButtonStatusStruct.f58780d = j16;
            voipButtonStatusStruct.f58781e = j17;
            voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
            voipButtonStatusStruct.p(String.valueOf(i16));
            voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
            voipButtonStatusStruct.f58786j = j19;
            voipButtonStatusStruct.f58785i = System.currentTimeMillis();
            voipButtonStatusStruct.q(strValueOf);
            voipButtonStatusStruct.k();
        }
    }
}
