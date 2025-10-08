package com.tencent.mm.plugin.voip.widget;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.voip.ui.a1;
import com.tencent.mm.plugin.voip.ui.c1;
import com.tencent.mm.plugin.voip.ui.t0;
import com.tencent.mm.plugin.voip.ui.y0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.d3;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import nd4.n0;
import nd4.p0;
import nt0.l8;
import nt0.x1;
import p53.u0;
import rg0.j1;
import s3.j0;
import tq4.lf;

/* loaded from: classes13.dex */
public class k implements com.tencent.mm.plugin.voip.ui.f, ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.voip.ui.g f167117d;

    /* renamed from: e, reason: collision with root package name */
    public BaseSmallView f167118e;

    /* renamed from: f, reason: collision with root package name */
    public e4 f167119f;

    /* renamed from: h, reason: collision with root package name */
    public final PowerManager.WakeLock f167121h;

    /* renamed from: m, reason: collision with root package name */
    public final d3 f167123m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f167124n;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f167126p;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f167130t;

    /* renamed from: y, reason: collision with root package name */
    public PowerManager.WakeLock f167135y;

    /* renamed from: g, reason: collision with root package name */
    public boolean f167120g = false;

    /* renamed from: i, reason: collision with root package name */
    public int f167122i = -1;

    /* renamed from: o, reason: collision with root package name */
    public long f167125o = -1;

    /* renamed from: q, reason: collision with root package name */
    public long f167127q = -1;

    /* renamed from: r, reason: collision with root package name */
    public boolean f167128r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f167129s = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f167131u = false;

    /* renamed from: v, reason: collision with root package name */
    public final View.OnClickListener f167132v = new l(this);

    /* renamed from: w, reason: collision with root package name */
    public int f167133w = -1;

    /* renamed from: x, reason: collision with root package name */
    public boolean f167134x = false;

    public k(com.tencent.mm.plugin.voip.ui.g gVar, int i16, d3 d3Var, boolean z16, boolean z17, boolean z18) {
        this.f167130t = false;
        m2.j("MicroMsg.Voip.NewVoipSmallWindow", "initState: %s, talker: %s, isVideoCall: %b", n0.d(i16), d3Var.h1(), Boolean.valueOf(z16));
        this.f167123m = d3Var;
        this.f167117d = gVar;
        this.f167124n = z16;
        this.f167126p = z17;
        this.f167130t = z18;
        B1(0, i16);
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) a3.f181960a.getSystemService("power")).newWakeLock(536870922, "MicroMsg.Voip.NewVoipSmallWindow");
        this.f167121h = wakeLockNewWakeLock;
        ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "<init>", "(Lcom/tencent/mm/plugin/voip/ui/IVoipUIListener;ILcom/tencent/mm/storage/Contact;ZZZ)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        wakeLockNewWakeLock.acquire();
        ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "<init>", "(Lcom/tencent/mm/plugin/voip/ui/IVoipUIListener;ILcom/tencent/mm/storage/Contact;ZZZ)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void A5(int i16, String str) {
        if (i16 == 235) {
            return;
        }
        if (i16 == 233) {
            yc4.v.fa().f166574a.f166394a.f166478x.Q1.f166676m = 1;
        } else if (i16 == 237) {
            cv0.c.i();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    @Override // com.tencent.mm.plugin.voip.ui.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void B1(final int r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = nd4.n0.d(r7)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.Voip.NewVoipSmallWindow"
            java.lang.String r2 = "newState: %s "
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            int r0 = r5.f167122i
            r2 = 0
            if (r7 != r0) goto L1b
            java.lang.String r6 = "state unchange"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r2)
            return
        L1b:
            r5.f167122i = r7
            r3 = -1
            r0 = 1
            switch(r7) {
                case 0: goto L4f;
                case 1: goto L2b;
                case 2: goto L4f;
                case 3: goto L2b;
                case 4: goto L4f;
                case 5: goto L2b;
                case 6: goto L4f;
                case 7: goto L2b;
                case 8: goto L27;
                default: goto L23;
            }
        L23:
            switch(r7) {
                case 256: goto L4f;
                case 257: goto L2b;
                case 258: goto L4f;
                case 259: goto L2b;
                case 260: goto L4f;
                case 261: goto L2b;
                case 262: goto L27;
                default: goto L26;
            }
        L26:
            goto L82
        L27:
            r5.b(r0)
            goto L82
        L2b:
            r5.h()
            boolean r7 = r5.f167129s
            if (r7 != 0) goto L82
            java.lang.String r7 = "showVoiceTalking"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r2)
            r5.f167129s = r0
            long r0 = r5.f167127q
            int r7 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r7 != 0) goto L46
            long r0 = java.lang.System.currentTimeMillis()
            r5.f167127q = r0
        L46:
            com.tencent.mm.plugin.voip.widget.k$$a r7 = new com.tencent.mm.plugin.voip.widget.k$$a
            r7.<init>(r6)
            r5.c(r7)
            goto L82
        L4f:
            r5.h()
            boolean r6 = r5.f167128r
            if (r6 != 0) goto L82
            java.lang.String r6 = "showVideoTalking"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r2)
            r5.f167128r = r0
            long r6 = r5.f167127q
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 != 0) goto L6a
            long r6 = java.lang.System.currentTimeMillis()
            r5.f167127q = r6
        L6a:
            com.tencent.mm.plugin.voip.ui.g r6 = r5.f167117d
            if (r6 == 0) goto L71
            r6.c()
        L71:
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r7 = 2131779134(0x7f105e3e, float:1.9189816E38)
            java.lang.String r6 = r6.getString(r7)
            com.tencent.mm.plugin.voip.widget.k$$c r7 = new com.tencent.mm.plugin.voip.widget.k$$c
            r7.<init>()
            r5.c(r7)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.widget.k.B1(int, int):void");
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void J2(boolean z16) {
        yc4.v.da().c(true);
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public Context J4() {
        return null;
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void L(int i16) {
        int i17 = this.f167133w;
        if (i17 != -1 && i17 != i16) {
            t0 t0VarDa = yc4.v.da();
            if (t0VarDa.f166945a != null && !t0VarDa.f166948d) {
                ((rd5.t0) rd5.t0.f344539d).A("showIcon");
                ((rd5.t0) rd5.t0.f344539d).h(new c1(t0VarDa, i16), "showIcon");
            }
        }
        com.tencent.mm.plugin.voip.ui.g gVar = this.f167117d;
        if (gVar != null) {
            gVar.L(i16);
        }
        this.f167133w = i16;
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void M4(boolean z16) {
        m2.j("MicroMsg.Voip.NewVoipSmallWindow", "uninit", null);
        if (this.f167131u) {
            return;
        }
        this.f167131u = true;
        if (-1 != this.f167127q) {
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(this.f167128r ? 2 : 3);
            objArr[1] = Long.valueOf((System.currentTimeMillis() - this.f167127q) / 1000);
            objArr[2] = Integer.valueOf(this.f167130t ? 1 : 2);
            g0Var.c(11620, objArr);
        }
        PowerManager.WakeLock wakeLock = this.f167121h;
        if (wakeLock != null && wakeLock.isHeld()) {
            m2.j("MicroMsg.Voip.NewVoipSmallWindow", "release waklock", null);
            PowerManager.WakeLock wakeLock2 = this.f167121h;
            ie0.a.c(wakeLock2, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "uninit", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock2.release();
            ie0.a.f(wakeLock2, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "uninit", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        }
        b(z16);
        e4 e4Var = this.f167119f;
        if (e4Var != null) {
            e4Var.d();
        }
        m2.j("MicroMsg.Voip.NewVoipSmallWindow", "uninit..cancel notification..", null);
        PowerManager.WakeLock wakeLock3 = this.f167135y;
        if (wakeLock3 == null || !wakeLock3.isHeld()) {
            return;
        }
        PowerManager.WakeLock wakeLock4 = this.f167135y;
        ie0.a.c(wakeLock4, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "uninit", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        wakeLock4.release();
        ie0.a.f(wakeLock4, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "uninit", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        this.f167135y = null;
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void R2() {
        yc4.v.da().c(false);
    }

    public String a() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j16 = this.f167125o;
        int i16 = (int) (jCurrentTimeMillis - j16);
        if (j16 == -1) {
            i16 = 0;
        }
        String str = i16 >= 3600 ? String.format(Locale.US, "%d:%02d:%02d", Integer.valueOf(i16 / 3600), Integer.valueOf((i16 % 3600) / 60), Integer.valueOf(i16 % 60)) : i16 >= 600 ? String.format(Locale.US, "%d:%02d", Integer.valueOf(i16 / 60), Integer.valueOf(i16 % 60)) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(i16 / 60), Integer.valueOf(i16 % 60));
        return x8.K0(str) ? "00:00" : str;
    }

    public final void b(boolean z16) {
        m2.j("MicroMsg.Voip.NewVoipSmallWindow", "removeSmallView isFinish: %b", Boolean.valueOf(z16));
        ((x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(40);
        e4 e4Var = this.f167119f;
        if (e4Var != null) {
            e4Var.d();
        }
        if (z16) {
            t0 t0VarDa = yc4.v.da();
            if (t0VarDa.f166945a != null) {
                t0VarDa.f166948d = true;
                ((rd5.t0) rd5.t0.f344539d).A("showIcon");
                ((rd5.t0) rd5.t0.f344539d).B(new y0(t0VarDa));
            } else {
                t0VarDa.a(true);
            }
        } else {
            yc4.v.da().a(false);
        }
        BaseSmallView baseSmallView = this.f167118e;
        if (baseSmallView == null || z16) {
            return;
        }
        baseSmallView.j();
        if (this.f167118e.getParent() != null) {
            ((ViewGroup) this.f167118e.getParent()).removeAllViews();
        }
        this.f167118e = null;
    }

    public void c(final di5.l lVar) {
        String str = yc4.v.fa().f166574a.f166414u;
        boolean z16 = yc4.v.fa().f166574a.f166415v;
        if (TextUtils.isEmpty(str)) {
            m2.s("MicroMsg.Voip.NewVoipSmallWindow", "null talkName", null);
        } else {
            ((or2.e) bv4.n0.c(or2.e.class)).b4(a3.f181960a, str, z16, new di5.l() { // from class: com.tencent.mm.plugin.voip.widget.k$$d
                @Override // di5.l
                public final Object invoke(Object obj) {
                    Intent intent = (Intent) obj;
                    k kVar = this.f167141d;
                    kVar.getClass();
                    if (intent == null) {
                        return null;
                    }
                    intent.putExtra("Voip_CallRoomKey", yc4.v.fa().n());
                    intent.putExtra("Voip_Call_From", 3);
                    intent.putExtra("Voip_User", kVar.f167123m.h1());
                    intent.putExtra("Voip_Outcall", kVar.f167126p);
                    intent.putExtra("Voip_VideoCall", kVar.f167124n);
                    intent.putExtra("Voip_Is_Talking", kVar.f167134x);
                    lVar.invoke(intent);
                    return null;
                }
            });
        }
    }

    public final void d() {
        m2.j("MicroMsg.Voip.NewVoipSmallWindow", "setVideoTalkingView", null);
        BaseSmallView baseSmallView = this.f167118e;
        if (baseSmallView != null) {
            baseSmallView.setStatus(this.f167122i);
            this.f167118e.setConnectSec(this.f167125o);
            this.f167118e.setVoipUIListener(this.f167117d);
            Context context = a3.f181960a;
            float fP = yc4.v.fa().p(true);
            int height = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight() / 5;
            this.f167118e.h((int) (height * fP), height);
            this.f167118e.setOnClickListener(this.f167132v);
            m2.j("MicroMsg.Voip.NewVoipSmallWindow", "now add to view..", null);
            m2.j("MicroMsg.Voip.NewVoipSmallWindow", "steve: showMiniSmallView decMode:%d, beautyCmd:%d", 0, 0);
        }
    }

    public final void e(Intent intent) {
        m2.j("MicroMsg.Voip.NewVoipSmallWindow", "showMini", null);
        yc4.v.da().d(intent, this.f167124n, false, new o(this, intent));
        if (yc4.v.fa().f166588o) {
            return;
        }
        yc4.v.fa().f166588o = true;
        if (System.currentTimeMillis() - j1.u().d().s(327950, 0L) > 86400000) {
            j1.u().d().A(327950, System.currentTimeMillis());
            StringBuilder sb6 = new StringBuilder("\n#client.version=");
            sb6.append(lf.f366626g);
            sb6.append("\n#accinfo.revision=");
            sb6.append(z.f182620e);
            sb6.append("\n#accinfo.build=");
            sb6.append(z.f182618c);
            sb6.append(":");
            sb6.append(z.f182617b);
            sb6.append(":");
            sb6.append(a0.f181947b);
            sb6.append("\n");
            Date date = new Date();
            sb6.append("#accinfo.uploadTime=" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSZ", Locale.getDefault()).format(date));
            sb6.append("\n#accinfo.content:\n");
            Intent intent2 = new Intent();
            intent2.setClassName(a3.f181961b, "com.tencent.mm.sandbox.monitor.ExceptionMonitorBroadcastReceiver");
            intent2.setAction("uncatch_exception");
            intent2.putExtra("exceptionWriteSdcard", false);
            intent2.putExtra("exceptionPid", Process.myPid());
            l8 l8Var = l8.f314322c;
            String strA = l8Var.a("login_weixin_username", "");
            if (x8.K0(strA)) {
                strA = l8Var.a("login_user_name", "never_login_crash");
            }
            intent2.putExtra("userName", strA);
            intent2.putExtra("tag", "float_window_permission");
            intent2.putExtra("exceptionMsg", Base64.encodeToString((sb6.toString() + "have not permission to showing floating window\n").getBytes(), 2));
            a3.f181960a.sendBroadcast(intent2);
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void e4(String str) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void f() {
    }

    public void g(Intent intent, String str, String str2, String str3, boolean z16) {
        m2.j("MicroMsg.Voip.NewVoipSmallWindow", "showNotification..show notification..tickContent:" + str + ",title:" + str2 + ",content:" + str3 + ",breathEffect:" + z16, null);
        StringBuilder sb6 = new StringBuilder("breathEffect ");
        sb6.append(z16);
        m2.m("MicroMsg.Voip.NewVoipSmallWindow", sb6.toString(), new Object[0]);
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 40, intent, eo.g0.a(134217728));
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(str);
        j0Var.B.when = System.currentTimeMillis();
        j0Var.g(str2);
        j0Var.f(str3);
        j0Var.f351597g = activity;
        j0Var.B.icon = R.drawable.c7v;
        j0Var.h(2, true);
        ((x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).m(40, p0.b(j0Var), false);
    }

    public final void h() {
        int i16 = this.f167122i;
        if (i16 == 261 || i16 == 7 || i16 == 260 || i16 == 6) {
            this.f167134x = true;
            e4 e4Var = this.f167119f;
            if (e4Var != null) {
                e4Var.d();
            }
            e4 e4Var2 = new e4("timerCounter", (d4) new n(this), true);
            this.f167119f = e4Var2;
            e4Var2.c(1000L, 1000L);
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void j5(long j16) {
        this.f167125o = j16;
        BaseSmallView baseSmallView = this.f167118e;
        if (baseSmallView != null) {
            baseSmallView.setConnectSec(j16);
            return;
        }
        int i16 = this.f167122i;
        if (261 == i16 || 7 == i16) {
            final String string = a3.f181960a.getString(R.string.kdl);
            c(new di5.l() { // from class: com.tencent.mm.plugin.voip.widget.k$$b
                @Override // di5.l
                public final Object invoke(Object obj) {
                    String str = string;
                    Intent intent = (Intent) obj;
                    k kVar = this.f167137d;
                    kVar.getClass();
                    u0 u0Var = (u0) bv4.n0.c(u0.class);
                    String strH1 = kVar.f167123m.h1();
                    ((o53.a) u0Var).getClass();
                    kVar.g(intent, str, x1.c(strH1), str, false);
                    return null;
                }
            });
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void setScreenEnable(boolean z16) {
        m2.s("MicroMsg.Voip.NewVoipSmallWindow", "setScreenEnable: " + z16, null);
        if (!z16) {
            if (this.f167135y == null) {
                this.f167135y = ((PowerManager) a3.f181960a.getSystemService("power")).newWakeLock(32, "wechat:screen small-window-lock");
            }
            if (this.f167135y.isHeld()) {
                return;
            }
            PowerManager.WakeLock wakeLock = this.f167135y;
            ie0.a.c(wakeLock, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "setScreenEnable", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLock.acquire();
            ie0.a.f(wakeLock, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "setScreenEnable", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            return;
        }
        PowerManager.WakeLock wakeLock2 = this.f167135y;
        if (wakeLock2 == null || !wakeLock2.isHeld()) {
            return;
        }
        PowerManager.WakeLock wakeLock3 = this.f167135y;
        ie0.a.c(wakeLock3, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "setScreenEnable", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        wakeLock3.release();
        ie0.a.f(wakeLock3, "com/tencent/mm/plugin/voip/widget/NewVoipSmallWindow", "setScreenEnable", "(Z)V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        this.f167135y = null;
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void u() {
        t0 t0VarDa = yc4.v.da();
        if (t0VarDa.f166945a == null || t0VarDa.f166948d) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).A("showIcon");
        ((rd5.t0) rd5.t0.f344539d).h(new a1(t0VarDa), "showIcon");
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void x1() {
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void y(int i16) {
        BaseSmallView baseSmallView = this.f167118e;
        if (baseSmallView != null) {
            baseSmallView.e(i16);
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.f
    public void z(boolean z16) {
        yc4.v.da().e(z16);
    }
}
