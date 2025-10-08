package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoicePlayStopEvent;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoicePlaySpeedUpSpeed;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceSpeakerSeek;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.ui.chatting.component.vk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class w0 implements com.tencent.mm.modelbase.x0, com.tencent.mm.modelbase.y0, com.tencent.mm.modelbase.z0, com.tencent.mm.modelbase.b1, com.tencent.mm.modelbase.w0, dw0.k, com.tencent.mm.sdk.platformtools.s7, nt0.m7 {
    public static w0 U;

    /* renamed from: J */
    public final boolean f193235J;
    public zh1.x K;
    public BallInfo L;
    public boolean M;
    public final com.tencent.matrix.lifecycle.h N;
    public final com.tencent.mm.modelbase.a1 P;
    public final IListener Q;
    public final zh1.c0 R;
    public final com.tencent.mm.sdk.platformtools.q3 S;
    public boolean T;

    /* renamed from: e */
    public List f193237e;

    /* renamed from: h */
    public com.tencent.mm.modelbase.c1 f193240h;

    /* renamed from: o */
    public com.tencent.mm.storage.i8 f193244o;

    /* renamed from: q */
    public nx4.c f193246q;

    /* renamed from: r */
    public Context f193247r;

    /* renamed from: s */
    public vk f193248s;

    /* renamed from: t */
    public final SensorController f193249t;

    /* renamed from: u */
    public boolean f193250u;

    /* renamed from: v */
    public final com.tencent.mm.sdk.platformtools.u7 f193251v;

    /* renamed from: y */
    public boolean f193254y;

    /* renamed from: z */
    public int f193255z;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.r4 f193236d = com.tencent.mm.sdk.platformtools.r4.M("voice_continue_play_info");

    /* renamed from: f */
    public dw0.u0 f193238f = null;

    /* renamed from: g */
    public boolean f193239g = false;

    /* renamed from: i */
    public long f193241i = -1;

    /* renamed from: m */
    public long f193242m = -1;

    /* renamed from: n */
    public long f193243n = -1;

    /* renamed from: p */
    public long f193245p = -1;

    /* renamed from: w */
    public long f193252w = -1;

    /* renamed from: x */
    public long f193253x = -1;
    public String A = "";
    public boolean B = true;
    public boolean C = false;
    public long D = 0;
    public long E = 0;
    public boolean F = false;
    public boolean G = false;
    public float H = 1.0f;
    public final float I = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Pa(new RepairerConfigVoicePlaySpeedUpSpeed());

    public w0(nx4.c cVar, vk vkVar, String str) {
        this.f193235J = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigVoiceSpeakerSeek()) == 1;
        this.M = false;
        this.N = new x0(this);
        this.P = new y0(this);
        AutoPlay$3 autoPlay$3 = new AutoPlay$3(this, com.tencent.mm.app.b0.f50648d);
        this.Q = autoPlay$3;
        this.R = new a1(this);
        this.S = new b1(this, Looper.getMainLooper());
        this.T = false;
        this.f193247r = cVar.g();
        this.f193246q = cVar;
        this.f193248s = vkVar;
        if (this.f193249t == null) {
            this.f193249t = new SensorController(this.f193247r.getApplicationContext());
        }
        if (this.f193251v == null) {
            this.f193251v = new com.tencent.mm.sdk.platformtools.u7(this.f193247r.getApplicationContext());
        }
        f(str);
        autoPlay$3.alive();
        com.tencent.mm.booter.b bVar = (com.tencent.mm.booter.b) nt0.n8.c();
        bVar.getClass();
        ((ArrayList) bVar.f60394a).add(this);
    }

    public final void A() {
        final vk vkVar = this.f193248s;
        if (vkVar != null) {
            if (Looper.getMainLooper().isCurrentThread()) {
                vkVar.q0();
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.w0$$b
                @Override // java.lang.Runnable
                public final void run() {
                    vkVar.q0();
                }
            });
        }
    }

    public boolean B(long j16) {
        wk.h hVar;
        com.tencent.mm.modelbase.c1 c1Var = this.f193240h;
        if (c1Var == null || (hVar = ((vk.j) c1Var).f383660a) == null) {
            return false;
        }
        return hVar.seek(j16);
    }

    public final void C(final BallInfo ballInfo) {
        if (Looper.getMainLooper().isCurrentThread()) {
            D(ballInfo);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.w0$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f193256d.D(ballInfo);
            }
        });
    }

    public final void D(BallInfo ballInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "setBallInfo: " + ballInfo, null);
        if (ballInfo == null && this.L == null) {
            return;
        }
        if (this.K == null) {
            this.K = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        }
        zh1.x xVar = this.K;
        if (xVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoPlay", "setBallInfo: float ball service is null", null);
            return;
        }
        Context context = this.f193247r;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        com.tencent.matrix.lifecycle.h hVar = this.N;
        zh1.c0 c0Var = this.R;
        if (ballInfo != null) {
            if (this.f193241i >= 0) {
                ballInfo.H = 32768;
                Resources resources = context.getResources();
                float f16 = this.H;
                int i16 = R.drawable.cya;
                ballInfo.f87649v = resources.getDrawable(f16 > 1.0f ? R.drawable.cya : R.drawable.cy_);
                Resources resources2 = context.getResources();
                if (this.H <= 1.0f) {
                    i16 = R.drawable.cy_;
                }
                ballInfo.f87650w = resources2.getDrawable(i16);
            } else {
                ballInfo.H = 65536;
                ballInfo.f87649v = context.getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f3);
                ballInfo.f87650w = context.getResources().getDrawable(R.raw.chatfrom_voice_playing_new_f3);
            }
            if (this.K.p0(ballInfo) != null) {
                this.K.Q(ballInfo);
            } else {
                this.K.a0(ballInfo.f87634d, c0Var);
                AppUIForegroundOwner.INSTANCE.addLifecycleCallback(hVar);
                vk.j jVar = (vk.j) this.f193240h;
                jVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SceneVoicePlayer", "setOnBackPlayInterruptListener() called with: onBackPlayInterruptListener = [" + this + "]", null);
                jVar.f383666g = this;
                ballInfo.f87636f = 2;
                this.K.v(ballInfo);
                wy4.r.f418218f = true;
            }
        } else if (xVar.p0(this.L) != null) {
            this.K.n0(this.L.f87634d, c0Var);
            this.K.P(this.L);
            vk.j jVar2 = (vk.j) this.f193240h;
            jVar2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SceneVoicePlayer", "setOnBackPlayInterruptListener() called with: onBackPlayInterruptListener = [null]", null);
            jVar2.f383666g = null;
            AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(hVar);
        }
        this.L = ballInfo;
    }

    public final void E(long j16) {
        if (this.L != null) {
            this.f193242m = j16;
        } else {
            this.f193242m = -1L;
        }
        this.f193241i = j16;
        if (j16 == -1) {
            this.f193245p = -1L;
        }
    }

    public final void F(boolean z16) {
        nx4.c cVar = this.f193246q;
        if (cVar != null) {
            cVar.e().G0(z16);
        }
    }

    public void G(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.AutoPlay", "speakerOn has been set %s", Boolean.valueOf(z16));
        this.f193250u = z16;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:194|(4:196|(1:198)|207|(0))(2:199|(1:205))|235|206|207|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:239|189|(6:194|(4:196|(1:198)|207|(0))(2:199|(1:205))|235|206|207|(0))(1:193)|237|208|209|(0)) */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01d6 A[Catch: all -> 0x023c, TryCatch #3 {all -> 0x023c, blocks: (B:189:0x01a6, B:191:0x01aa, B:193:0x01bc, B:194:0x01d6, B:196:0x01e1, B:199:0x01fd, B:201:0x0205, B:203:0x0209, B:205:0x0215), top: B:239:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(com.tencent.mm.storage.i8 r17, boolean r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.w0.H(com.tencent.mm.storage.i8, boolean):void");
    }

    public void I() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "stopBackPlay() called", null);
        C(null);
        this.f193243n = -1L;
        this.f193244o = null;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoPlay", "destroyBack: ", null);
        w0 w0Var = U;
        U = null;
        if (w0Var != null) {
            w0Var.J(true);
            w0Var.r();
        }
    }

    public void J(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "stop play", null);
        com.tencent.mm.sdk.platformtools.f3.b("keep_app_silent");
        u();
        com.tencent.mm.modelbase.c1 c1Var = this.f193240h;
        ((vk.j) c1Var).f383669j = true;
        ((vk.j) c1Var).g(false);
        this.f193238f = null;
        I();
    }

    public void K() {
        com.tencent.mm.modelbase.c1 c1Var = this.f193240h;
        if (c1Var == null || !((vk.j) c1Var).b()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "switchSpeaker, isSpeakerOn: %b, isPlaying: %b", Boolean.valueOf(this.f193250u), Boolean.valueOf(((vk.j) this.f193240h).b()));
        ((vk.j) this.f193240h).e(this.f193250u);
    }

    @Override // com.tencent.mm.modelbase.y0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoPlay", "voice play error", null);
        J(true);
        s();
    }

    @Override // nt0.m7
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "phone or record stop, resume and do nothing", null);
        this.G = false;
    }

    @Override // nt0.m7
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.AutoPlay", "phone comming or record start, stop play", new Object[0]);
        this.G = true;
        if (m()) {
            return;
        }
        J(true);
        g();
        y();
    }

    public void d(int i16) {
        com.tencent.mm.storage.i8 item;
        if (this.f193247r == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoPlay", "context is null", null);
            return;
        }
        nx4.c cVar = this.f193246q;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoPlay", "add next failed: null mChattingContext", null);
            return;
        }
        int count = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).getCount();
        if (i16 < 0 || i16 >= count || (item = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f193246q.f315255c.a(hx4.w.class))).getItem(i16)) == null) {
            return;
        }
        if (item.e3() && item.J0() == 0 && !dw0.x0.n(item) && !dw0.x0.o(item)) {
            e(item);
        }
        d(i16 + 1);
    }

    public void e(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return;
        }
        if (!nt0.n8.b().F() && this.f193246q != null) {
            if (this.f193237e.isEmpty()) {
                return;
            }
            ((LinkedList) this.f193237e).clear();
            tw4.u7.k(this.f193247r, this.f193246q.f315264l.getContentView());
            return;
        }
        int size = ((LinkedList) this.f193237e).size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((com.tencent.mm.storage.i8) ((LinkedList) this.f193237e).get(i16)).getMsgId() == i8Var.getMsgId()) {
                return;
            }
        }
        if (this.f193254y || this.f193237e.isEmpty()) {
            ((LinkedList) this.f193237e).add(i8Var);
        }
        ((LinkedList) this.f193237e).size();
    }

    public void f(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "changeTalker, isResumeFromDisableScreen: %b", Boolean.valueOf(this.C));
        if (this.C || this.f193247r == null) {
            return;
        }
        this.A = str;
        if (str == null) {
            this.A = "";
        }
        this.f193237e = new LinkedList();
        this.f193239g = false;
        u();
        E(-1L);
        this.f193250u = false;
        this.f193252w = -1L;
        this.f193254y = false;
        this.f193255z = 0;
        com.tencent.mm.modelbase.c1 c1Var = this.f193240h;
        com.tencent.mm.modelbase.a1 a1Var = this.P;
        if (c1Var != null) {
            ((ArrayList) ((vk.j) c1Var).f383671l).remove(a1Var);
        }
        boolean zY4 = com.tencent.mm.storage.d3.y4(str);
        float f16 = this.I;
        if (zY4) {
            this.f193255z = 1;
            this.f193240h = new vk.j(this.f193247r, 1, f16);
        } else {
            this.f193255z = 0;
            this.f193240h = new vk.j(this.f193247r, 0, f16);
        }
        ((ArrayList) ((vk.j) this.f193240h).f383671l).add(a1Var);
    }

    public void g() {
        if (1 == com.tencent.mm.sdk.platformtools.m2.g()) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        }
        this.f193243n = -1L;
        this.f193244o = null;
        ((LinkedList) this.f193237e).clear();
    }

    public void h(int i16, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null || !i8Var.e3()) {
            return;
        }
        long j16 = new dw0.u0(i8Var.j()).f216729b;
        if (j16 == 0 && i8Var.J0() == 0) {
            return;
        }
        if (i8Var.S0() == 1 && i8Var.J0() == 1) {
            return;
        }
        if (i8Var.J0() == 0 && j16 == -1) {
            return;
        }
        g();
        I();
        Boolean bool = (Boolean) nt0.n8.b().q().l(4115, null);
        if (bool == null || !bool.booleanValue()) {
            nt0.n8.b().q().w(4115, Boolean.TRUE);
            this.f193246q.V(R.raw.icons_filled_ear, R.color.g, this.f193247r.getString(R.string.b4s), 4000L);
        }
        if (((vk.j) this.f193240h).b() && i8Var.getMsgId() == this.f193241i) {
            this.F = true;
            J(true);
            return;
        }
        e(i8Var);
        if (i8Var.J0() == 0 && !dw0.x0.n(i8Var)) {
            d(i16 + 1);
        }
        s();
    }

    public void i(int i16, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return;
        }
        g();
        Boolean bool = (Boolean) nt0.n8.b().q().l(4115, null);
        if (bool == null || !bool.booleanValue()) {
            nt0.n8.b().q().w(4115, Boolean.TRUE);
            this.f193246q.V(R.raw.icons_filled_ear, R.color.g, this.f193247r.getString(R.string.b4s), 4000L);
        }
        if (((vk.j) this.f193240h).b() && i8Var.getMsgId() == this.f193241i) {
            J(true);
            return;
        }
        e(i8Var);
        if (i8Var.J0() == 0 && !dw0.x0.n(i8Var)) {
            d(i16 + 1);
        }
        s();
    }

    public void j(int i16, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return;
        }
        g();
        Boolean bool = (Boolean) nt0.n8.b().q().l(4115, null);
        if (bool == null || !bool.booleanValue()) {
            nt0.n8.b().q().w(4115, Boolean.TRUE);
            this.f193246q.V(R.raw.icons_filled_ear, R.color.g, this.f193247r.getString(R.string.b4s), 4000L);
        }
        if (((vk.j) this.f193240h).b() && i8Var.getMsgId() == this.f193241i) {
            J(true);
            return;
        }
        e(i8Var);
        if (i8Var.J0() == 0 && !dw0.x0.n(i8Var)) {
            d(i16 + 1);
        }
        s();
    }

    @Override // com.tencent.mm.modelbase.z0
    public void k(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoPlay", "voice play pause. %b", Boolean.valueOf(z16));
        onStop();
    }

    public void l() {
        this.f193239g = false;
        if (m()) {
            return;
        }
        s();
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public void l1(boolean z16) {
        StringBuilder sb6 = new StringBuilder("onSensorEvent, isON:");
        sb6.append(z16);
        sb6.append("  hasSkip:");
        sb6.append(this.T);
        sb6.append(" tick:");
        long j16 = this.f193252w;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - j16);
        sb6.append("  lt:");
        sb6.append(this.f193252w);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", sb6.toString(), null);
        if (this.T) {
            this.T = !z16;
            return;
        }
        if (this.f193247r == null) {
            this.f193249t.a();
            return;
        }
        nx4.c cVar = this.f193246q;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "isScreenOn: %s", Boolean.valueOf(cVar != null ? cVar.e().f199239i : false));
        if (!z16) {
            long j17 = this.f193252w;
            if (j17 != -1 && SystemClock.elapsedRealtime() - j17 > 400) {
                this.T = true;
                return;
            }
        }
        this.T = false;
        this.f193240h.getClass();
        if (nf1.f.ma()) {
            return;
        }
        vk vkVar = this.f193248s;
        if (vkVar != null ? vkVar.f188255e : this.M) {
            G(false);
            if (this.f193241i != -1) {
                F(z16);
                this.C = z16;
            } else {
                F(true);
                this.C = true;
            }
            K();
            return;
        }
        if (this.f193241i != -1) {
            nx4.c cVar2 = this.f193246q;
            if ((cVar2 != null ? cVar2.e().f199239i : false) == z16) {
                return;
            }
            F(z16);
            this.C = z16;
            new com.tencent.mm.sdk.platformtools.e4(new d1(this, z16), false).c(50L, 50L);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "onSensorEvent, isResumeFromDisableScreen:%b", Boolean.valueOf(this.C));
    }

    public boolean m() {
        return this.f193242m >= 0 || this.L != null;
    }

    public boolean n() {
        return ((vk.j) this.f193240h).b();
    }

    public final void o() {
        com.tencent.mm.sdk.platformtools.x3.h(new c1(this));
    }

    @Override // com.tencent.mm.modelbase.x0
    public void onCompletion() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "voice play completion isSpeakerOn %b, %d, %d", Boolean.valueOf(this.f193250u), Long.valueOf(this.f193241i), Long.valueOf(this.E));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15160, Long.valueOf(this.f193241i), Long.valueOf(this.E), Long.valueOf(this.E), 0);
        if (this.f193247r != null || m()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "stop play complete", null);
            com.tencent.mm.sdk.platformtools.f3.b("keep_app_silent");
            A();
            x();
            if (this.f193237e.isEmpty()) {
                y();
            }
            o();
            E(-1L);
            wy4.r.f418213a.a();
            A();
            t(false, false);
        }
    }

    @Override // com.tencent.mm.modelbase.b1
    public void onStop() {
        Long lValueOf = Long.valueOf(this.f193241i);
        Long lValueOf2 = Long.valueOf(this.E);
        long j16 = this.D;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoPlay", "voice play stop. %d, %d, %d, %b, %b, %s", lValueOf, lValueOf2, Long.valueOf(System.currentTimeMillis() - j16), Boolean.valueOf(this.G), Boolean.valueOf(this.F), new com.tencent.mm.sdk.platformtools.c4());
        long j17 = this.f193241i;
        if (j17 > 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[4];
            objArr[0] = Long.valueOf(j17);
            objArr[1] = Long.valueOf(this.E);
            int i16 = 2;
            objArr[2] = Long.valueOf(System.currentTimeMillis() - this.D);
            if (this.G) {
                i16 = 3;
            } else if (this.F) {
                i16 = 1;
            }
            objArr[3] = Integer.valueOf(i16);
            g0Var.c(15160, objArr);
        }
        this.G = false;
        this.F = false;
        A();
        u();
        x();
        if (this.f193237e.isEmpty()) {
            y();
        }
        o();
        E(-1L);
        wy4.r.f418213a.a();
        this.C = false;
        F(true);
        I();
    }

    public void p(com.tencent.mm.storage.i8 i8Var) {
        if (!(this.B && this.f193237e.isEmpty()) && i8Var != null && i8Var.e3() && i8Var.J0() != 1 && i8Var.V0() != null && i8Var.V0().equals(this.f193246q.v()) && nt0.n8.e().f66676n && this.f193246q.f315261i) {
            if (dw0.x0.o(i8Var)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoPlay", "should not in this setData", null);
                return;
            }
            e(i8Var);
            if (this.f193239g || ((vk.j) this.f193240h).b() || !com.tencent.mm.sdk.platformtools.x8.U0(this.f193247r)) {
                return;
            }
            s();
        }
    }

    public void q(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "onBackPlayInterrupt() called with: pause = [" + z16 + "]", null);
        if (z16) {
            BallInfo ballInfo = this.L;
            if (ballInfo != null) {
                this.f193243n = this.f193242m;
                Iterator it = this.f193237e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                    if (i8Var.getMsgId() == this.f193243n) {
                        this.f193244o = i8Var;
                        break;
                    }
                }
            }
            this.G = false;
            this.F = false;
            A();
            u();
            y();
            E(-1L);
            o();
            this.C = false;
            F(true);
            if (ballInfo != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "onPause: back playing", null);
                C(ballInfo);
                y();
                return;
            }
            return;
        }
        BallInfo ballInfo2 = this.L;
        if (ballInfo2 == null || this.f193243n < 0 || this.f193244o == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoPlay", "resumeBackPlay: resume, but no pausedBackPlayingVoiceId or ball info", null);
        } else {
            boolean zN = n();
            com.tencent.mm.sdk.platformtools.r4 r4Var = this.f193236d;
            if (zN) {
                w();
                z();
                E(this.f193243n);
                r4Var.putLong("current_interrupt_msg_id-" + this.A, 0L);
                o();
                C(ballInfo2);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoPlay", "onBackPlayInterrupt: resume, but player is playing", null);
            nx4.c cVar = this.f193246q;
            int iM0 = cVar != null ? ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).M0(this.f193244o) : 0;
            if (iM0 >= 0) {
                com.tencent.mm.storage.i8 i8Var2 = this.f193244o;
                if (i8Var2 != null && i8Var2.e3()) {
                    long j16 = new dw0.u0(i8Var2.j()).f216729b;
                    if ((j16 != 0 || i8Var2.J0() != 0) && ((i8Var2.S0() != 1 || i8Var2.J0() != 1) && (i8Var2.J0() != 0 || j16 != -1))) {
                        boolean z17 = ((LinkedList) this.f193237e).size() > 1;
                        g();
                        if (((vk.j) this.f193240h).b() && i8Var2.getMsgId() == this.f193241i) {
                            this.F = true;
                            J(true);
                        } else {
                            e(i8Var2);
                            if (i8Var2.J0() == 0 && z17) {
                                d(iM0 + 1);
                            }
                            s();
                            long j17 = this.f193253x;
                            if (j17 > 0 && B(j17)) {
                                r4Var.putLong("current_interrupt_msg_id-" + this.A, 0L);
                            }
                        }
                    }
                }
                C(ballInfo2);
                return;
            }
        }
        C(null);
        this.f193243n = -1L;
        this.f193244o = null;
    }

    public void r() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "AutoPlay release", null);
        com.tencent.mm.sdk.platformtools.u7 u7Var = this.f193251v;
        if (u7Var != null) {
            u7Var.b();
        }
        ((vk.j) this.f193240h).f383672m.getClass();
        nf1.f.f310832h.m("music");
        this.f193247r = null;
        this.C = false;
        this.f193246q = null;
        this.f193248s = null;
        this.Q.dead();
        ((ArrayList) ((com.tencent.mm.booter.b) nt0.n8.c()).f60394a).remove(this);
    }

    public void s() {
        t(true, false);
    }

    public final void t(boolean z16, boolean z17) throws Throwable {
        com.tencent.mm.storage.i8 i8VarS1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "play next: size: %s needAudioFocus: %s", Integer.valueOf(((LinkedList) this.f193237e).size()), Boolean.valueOf(z16));
        int size = ((LinkedList) this.f193237e).size();
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.S;
        if (size <= 0) {
            q3Var.sendEmptyMessageDelayed(0, 1000L);
            I();
            return;
        }
        com.tencent.mm.modelbase.c1 c1Var = this.f193240h;
        if (c1Var != null) {
            ((vk.j) c1Var).f383669j = z16;
            ((vk.j) c1Var).f383668i = z16;
        }
        if (!z17) {
            this.H = 1.0f;
        }
        boolean z18 = !z17;
        try {
            ((LinkedList) this.f193237e).size();
            if (((LinkedList) this.f193237e).size() <= 0) {
                q3Var.sendEmptyMessageDelayed(0, 1000L);
                return;
            }
            long createTime = ((com.tencent.mm.storage.i8) ((LinkedList) this.f193237e).get(0)).getCreateTime();
            int size2 = ((LinkedList) this.f193237e).size();
            int i16 = 0;
            for (int i17 = 1; i17 < size2; i17++) {
                if (createTime > ((com.tencent.mm.storage.i8) ((LinkedList) this.f193237e).get(i17)).getCreateTime()) {
                    createTime = ((com.tencent.mm.storage.i8) ((LinkedList) this.f193237e).get(i17)).getCreateTime();
                    i16 = i17;
                }
            }
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) ((LinkedList) this.f193237e).get(i16);
            if (i8Var == null || (i8VarS1 = sn0.g0.S1(i8Var.V0(), i8Var.getMsgId())) == null || !i8VarS1.e3()) {
                return;
            }
            H(i8Var, z18);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AutoPlay", e16, "", new Object[0]);
        }
    }

    public final void u() {
        if (this.f193241i < 0 || this.f193253x <= 2500) {
            return;
        }
        String str = this.f193241i + "";
        String str2 = this.f193253x + "," + System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f193236d;
        r4Var.putString(str, str2);
        r4Var.putLong("current_interrupt_msg_id-" + this.A, this.f193241i);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "[voice interrupt] record id: " + str + " info: " + str2 + this.A, null);
    }

    public final void v(com.tencent.mm.storage.i8 i8Var) {
        BallInfo ballInfo = this.L;
        if (ballInfo != null) {
            boolean zE4 = com.tencent.mm.storage.d3.E4(i8Var.V0());
            Object[] objArr = new Object[2];
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String strG0 = i8Var.G0();
            String strV0 = zE4 ? i8Var.V0() : null;
            ((o53.a) u0Var).getClass();
            objArr[0] = nt0.x1.d(strG0, strV0);
            objArr[1] = String.format(com.tencent.mm.sdk.platformtools.a3.j(R.string.huk), Integer.valueOf((int) dw0.x0.m(this.f193238f.f216729b)));
            ballInfo.f87651x = String.format("%s\uff1a%s", objArr);
            C(ballInfo);
        }
    }

    public final void w() {
        SensorController sensorController = this.f193249t;
        if (sensorController.f181941h) {
            return;
        }
        sensorController.b(this);
        if (this.f193251v.a(new e1(this))) {
            this.f193252w = 0L;
        } else {
            this.f193252w = -1L;
        }
    }

    public final void x() {
        int size = ((LinkedList) this.f193237e).size();
        int i16 = -1;
        for (int i17 = 0; i17 < size; i17++) {
            if (((com.tencent.mm.storage.i8) ((LinkedList) this.f193237e).get(i17)).getMsgId() == this.f193241i) {
                i16 = i17;
            }
        }
        if (i16 != -1) {
            ((LinkedList) this.f193237e).remove(i16);
        }
        ((LinkedList) this.f193237e).size();
        if (((LinkedList) this.f193237e).size() == 0) {
            new VoicePlayStopEvent().b(Looper.getMainLooper());
        }
    }

    public final void y() {
        try {
            SensorController sensorController = this.f193249t;
            if (sensorController != null) {
                sensorController.a();
            }
            com.tencent.mm.sdk.platformtools.u7 u7Var = this.f193251v;
            if (u7Var != null) {
                u7Var.b();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AutoPlay", e16, "reset sensor error: %s", e16.getMessage());
        }
    }

    public final void z() {
        final vk vkVar = this.f193248s;
        if (vkVar != null) {
            if (Looper.getMainLooper().isCurrentThread()) {
                vkVar.f186947d.M(true);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.chatting.w0$$c
                @Override // java.lang.Runnable
                public final void run() {
                    vkVar.f186947d.M(true);
                }
            });
        }
    }
}
