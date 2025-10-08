package com.tencent.mm.plugin.voip.model;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.PowerManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.ui.VideoActivity;
import java.lang.ref.WeakReference;
import wq4.op6;

/* loaded from: classes13.dex */
public abstract class n implements p1 {

    /* renamed from: d, reason: collision with root package name */
    public final bd4.y f166703d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.g0 f166704e;

    /* renamed from: f, reason: collision with root package name */
    public final cm3.i f166705f;

    /* renamed from: g, reason: collision with root package name */
    public final fm3.k f166706g;

    /* renamed from: h, reason: collision with root package name */
    public final sa4.b f166707h;

    /* renamed from: i, reason: collision with root package name */
    public de5.c f166708i;

    /* renamed from: m, reason: collision with root package name */
    public de5.c f166709m;

    /* renamed from: n, reason: collision with root package name */
    public op6 f166710n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f166711o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f166712p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f166713q;

    public n(bd4.y floatCardManager) {
        kotlin.jvm.internal.o.g(floatCardManager, "floatCardManager");
        this.f166703d = floatCardManager;
        cm3.c cVar = new cm3.c(cm3.d.f25265d, 0, true);
        cm3.i iVarB = cm3.l.E.b();
        r64.a aVar = iVarB.f25276a;
        if (aVar != null) {
            aVar.f342876l = true;
        }
        this.f166705f = iVarB;
        kotlin.jvm.internal.o.d(aVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RingtonePlayer", "create ringtonePlayer, mediaInfo:" + aVar + ", soundInfo:" + cVar + ", isOutCall:false", null);
        this.f166706g = aVar.f342869e ? new fm3.j(aVar, cVar, false) : new fm3.x(aVar, cVar, false);
        this.f166707h = new sa4.b();
    }

    public static final void u(n nVar, int i16) {
        op6 op6Var = nVar.f166710n;
        if (op6Var == null) {
            return;
        }
        nVar.j(i16, op6Var);
    }

    public final void A(int i16) {
        op6 op6Var = this.f166710n;
        if (op6Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "onCancelInvite, roomId:" + i16, null);
        if (op6Var.f406720d == i16 || i16 == 0) {
            C();
            bd4.z0.c(this.f166703d, false, false, false, 3, null);
            B();
        }
    }

    public void B() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "release", null);
        this.f166710n = null;
        this.f166713q = false;
        this.f166711o = false;
        this.f166712p = false;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f166704e;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        this.f166704e = null;
        de5.c cVar = this.f166708i;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f166708i = null;
        de5.c cVar2 = this.f166709m;
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        this.f166709m = null;
        ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).f(49);
    }

    public final void C() {
        this.f166706g.k();
        this.f166707h.c();
    }

    public final boolean r(op6 roomInfo) {
        Activity activity;
        kotlin.jvm.internal.o.g(roomInfo, "roomInfo");
        if (this.f166710n != null) {
            return false;
        }
        o();
        StringBuilder sb6 = new StringBuilder("acceptIncomingCal, roomInfo:");
        sb6.append(o.a(roomInfo));
        sb6.append(" and ");
        op6 op6Var = this.f166710n;
        sb6.append(op6Var != null ? Integer.valueOf(op6Var.f406726m) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", sb6.toString(), null);
        this.f166710n = roomInfo;
        String str = roomInfo.f406725i;
        boolean zF = f();
        de5.c cVar = this.f166709m;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f166706g.g(0L);
        this.f166706g.f();
        this.f166707h.a(this.f166705f.i(), null);
        this.f166707h.b();
        rd5.u0 u0Var = rd5.t0.f344539d;
        j jVar = new j(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f166709m = t0Var.z(jVar, 8000L, false);
        de5.c cVar2 = this.f166708i;
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        k kVar = new k(this);
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        this.f166708i = t0Var2.z(kVar, 70000L, false);
        Intent intent = new Intent();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        bd4.y yVar = this.f166703d;
        kotlin.jvm.internal.o.d(context);
        long j16 = roomInfo.f406721e;
        int i16 = roomInfo.f406720d;
        kotlin.jvm.internal.o.d(str);
        bd4.y.y(yVar, context, intent, j16, i16, zF, str, false, 3, 64, null);
        Object systemService = context.getSystemService("keyguard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        Object systemService2 = context.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
        WeakReference weakReferenceI = com.tencent.mm.app.x.INSTANCE.i();
        boolean zIsKeyguardLocked = ((KeyguardManager) systemService).isKeyguardLocked();
        boolean zIsInteractive = ((PowerManager) systemService2).isInteractive();
        boolean z16 = (weakReferenceI != null ? (Activity) weakReferenceI.get() : null) instanceof VideoActivity;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "check if show notification, isKeyguardLocked:" + zIsKeyguardLocked + ", isScreenOn:" + zIsInteractive + ", isVideoActivityForeground:" + z16 + ", hasWindowFocus:" + ((weakReferenceI == null || (activity = (Activity) weakReferenceI.get()) == null) ? false : activity.hasWindowFocus()), null);
        if (zIsKeyguardLocked && !zIsInteractive && !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "show incoming call notification", null);
            Intent intent2 = new Intent();
            intent2.setClassName(context, "com.tencent.mm.ui.LauncherUI");
            intent2.addFlags(536870912);
            intent2.addFlags(67108864);
            PendingIntent activity2 = PendingIntent.getActivity(context, 0, intent2, eo.g0.a(134217728));
            ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
            Bitmap bitmapB = com.tencent.mm.modelavatar.g.b(str, false, 20, null);
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strC = nt0.x1.c(str);
            if (strC == null) {
                strC = "";
            }
            String string = context.getResources().getString(zF ? R.string.kdd : R.string.kdi, strC);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            s3.j0 j0Var = new s3.j0(context, po4.a.b());
            j0Var.f351600j = 1;
            j0Var.f351608r = "call";
            long jCurrentTimeMillis = System.currentTimeMillis();
            Notification notification = j0Var.B;
            notification.when = jCurrentTimeMillis;
            j0Var.f351597g = activity2;
            notification.icon = R.drawable.c7v;
            j0Var.j(bitmapB);
            j0Var.g(strC);
            j0Var.f(string);
            j0Var.h(2, true);
            j0Var.h(16, true);
            Notification notificationC = j0Var.c();
            kotlin.jvm.internal.o.f(notificationC, "build(...)");
            ((com.tencent.mm.booter.notification.x) ed3.g.f220516a).m(49, notificationC, true);
        }
        i(roomInfo);
        return true;
    }

    public abstract void s();

    public final boolean w(boolean z16) {
        if (!isEnable()) {
            return false;
        }
        boolean zJ = i2.j(com.tencent.mm.sdk.platformtools.a3.f181960a, z16);
        StringBuilder sb6 = new StringBuilder("canAcceptIncomingCall, isVideoCalling:");
        sb6.append(z16);
        sb6.append(", hasPermission:");
        sb6.append(zJ);
        sb6.append(", inviteInfo:");
        op6 op6Var = this.f166710n;
        sb6.append(op6Var != null ? o.a(op6Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", sb6.toString(), null);
        return this.f166710n == null && zJ;
    }

    public final boolean y() {
        op6 op6Var = this.f166710n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "checkStartAcceptVoIP, roomInfo:" + op6Var + ", hasCleanVoipMgr:" + this.f166711o + ", hasReleaseCamera:" + this.f166712p, null);
        if (op6Var == null || !this.f166713q || !a()) {
            return false;
        }
        h(op6Var);
        B();
        return true;
    }

    public final void z() {
        op6 op6Var = this.f166710n;
        if (op6Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "onAccept, roomInfo:" + o.a(op6Var), null);
        if (!n(false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "directly accept", null);
            bd4.z0.c(this.f166703d, false, false, false, 3, null);
            C();
            h(op6Var);
            op6 op6Var2 = this.f166710n;
            if (op6Var2 != null) {
                j(2, op6Var2);
            }
            B();
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
        r1Var.t(is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.k_t));
        r1Var.j(is4.a.r(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f46319sg));
        r1Var.i(new l(this));
        r1Var.m(R.string.k_s);
        r1Var.k(is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.f36137vo));
        r1Var.l(new m(this, op6Var));
        this.f166704e = r1Var.q();
        op6 op6Var3 = this.f166710n;
        if (op6Var3 == null) {
            return;
        }
        j(7, op6Var3);
    }
}
