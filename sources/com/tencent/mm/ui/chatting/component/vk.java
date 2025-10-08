package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoiceInputStartEvent;
import com.tencent.mm.autogen.events.VoicePlayStopEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.MMFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@ym.c(exportInterface = hx4.e2.class)
/* loaded from: classes7.dex */
public class vk extends a implements hx4.e2, com.tencent.mm.modelbase.u0 {
    public final nt0.b8 A;
    public final IListener B;
    public final IListener C;
    public View D;
    public final com.tencent.mm.pluginsdk.ui.chat.l4 E;
    public final IListener F;
    public final List G;

    /* renamed from: e */
    public boolean f188255e = false;

    /* renamed from: f */
    public final v55.m0 f188256f;

    /* renamed from: g */
    public v55.n0 f188257g;

    /* renamed from: h */
    public boolean f188258h;

    /* renamed from: i */
    public long f188259i;

    /* renamed from: m */
    public WeakReference f188260m;

    /* renamed from: n */
    public final ConcurrentHashMap f188261n;

    /* renamed from: o */
    public boolean f188262o;

    /* renamed from: p */
    public final com.tencent.mm.app.l2 f188263p;

    /* renamed from: q */
    public final AtomicBoolean f188264q;

    /* renamed from: r */
    public int f188265r;

    /* renamed from: s */
    public boolean f188266s;

    /* renamed from: t */
    public Future f188267t;

    /* renamed from: u */
    public long f188268u;

    /* renamed from: v */
    public boolean f188269v;

    /* renamed from: w */
    public long f188270w;

    /* renamed from: x */
    public fl f188271x;

    /* renamed from: y */
    public Future f188272y;

    /* renamed from: z */
    public String f188273z;

    public vk() {
        v55.m0 m0Var = new v55.m0() { // from class: com.tencent.mm.ui.chatting.component.vk$$a
            @Override // v55.m0
            public final Object a() {
                vk vkVar = this.f188274a;
                nx4.c cVar = vkVar.f186947d;
                com.tencent.mm.ui.chatting.w0 w0Var = new com.tencent.mm.ui.chatting.w0(cVar, vkVar, cVar.v());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "getAutoPlayInstance autoPlay=%s", w0Var);
                vkVar.f188273z = vkVar.f186947d.v();
                dw0.z0.f216768d.add(w0Var);
                ArrayList arrayList = (ArrayList) dw0.l.f216661u;
                if (!arrayList.contains(w0Var)) {
                    arrayList.add(w0Var);
                }
                vkVar.r0(w0Var);
                w0Var.G(!vkVar.f188255e);
                return w0Var;
            }
        };
        this.f188256f = m0Var;
        this.f188257g = new v55.n0(m0Var);
        this.f188258h = false;
        this.f188261n = new ConcurrentHashMap();
        this.f188262o = false;
        this.f188263p = new xk(this);
        this.f188264q = new AtomicBoolean(false);
        this.f188265r = -1;
        this.f188266s = false;
        this.f188267t = null;
        this.f188268u = -1L;
        this.f188269v = false;
        this.f188270w = -1L;
        this.f188271x = null;
        this.f188272y = null;
        this.A = new zk(this);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.B = new VoiceComponent$3(this, b0Var);
        this.C = new IListener<VoicePlayStopEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.VoiceComponent$4
            {
                this.__eventId = 1250962690;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((VoicePlayStopEvent) iEvent) != null) {
                    vk vkVar = this.f186945d;
                    vkVar.f188264q.set(false);
                    vkVar.f188269v = false;
                    vkVar.u0();
                }
                return false;
            }
        };
        this.D = null;
        this.E = new bl(this);
        this.F = new IListener<VoiceInputStartEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.VoiceComponent$6
            {
                this.__eventId = -615338656;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (!((VoiceInputStartEvent) iEvent).f52276g.f213638a) {
                    return false;
                }
                com.tencent.mm.ui.tools.wb.f197498a.b(true);
                this.f186946d.j0();
                return false;
            }
        };
        this.G = new ArrayList();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        nt0.n8.e().a(127, this);
        this.B.alive();
        this.C.alive();
        this.f188264q.set(false);
        u0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "doDestroy, autoPlay:%s", w0VarK0);
        nt0.n8.e().s(127, this);
        q0();
        if (w0VarK0 != null) {
            dw0.z0.f216768d.remove(w0VarK0);
            ((ArrayList) dw0.l.f216661u).remove(w0VarK0);
            if (w0VarK0.m()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoPlay", "destroySwitchToBack: ", null);
                com.tencent.mm.ui.chatting.w0.U = w0VarK0;
                w0VarK0.f193247r = null;
                w0VarK0.f193246q = null;
                w0VarK0.A();
                vk vkVar = w0VarK0.f193248s;
                w0VarK0.M = vkVar != null ? vkVar.f188255e : w0VarK0.M;
                w0VarK0.f193248s = null;
            } else {
                w0VarK0.g();
                w0VarK0.r();
            }
            this.f188257g = new v55.n0(this.f188256f);
        }
        HashMap map = com.tencent.mm.modelbase.c.f66494a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AsyncMediaPlayerWrapper", "dead, tag:".concat("VoiceComponent_playUploadVoiceSound"), null);
        HashMap map2 = com.tencent.mm.modelbase.c.f66494a;
        com.tencent.mm.modelbase.j0 j0Var = (com.tencent.mm.modelbase.j0) map2.get("VoiceComponent_playUploadVoiceSound");
        if (j0Var != null) {
            j0Var.f66564a.quitSafely();
        }
        map2.remove("VoiceComponent_playUploadVoiceSound");
        this.F.dead();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        nt0.n8.e().s(127, this);
        Future future = this.f188272y;
        if (future != null) {
            future.cancel(false);
        }
        this.B.dead();
        this.C.dead();
        this.f188261n.clear();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        this.F.alive();
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        if (i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.VoiceComponent", "onScroll visibleItemCount == 0", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f188270w;
        if (j16 != -1 && jCurrentTimeMillis - j16 > 2000) {
            this.f188269v = false;
        }
        this.f188270w = jCurrentTimeMillis;
        hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
        fl flVar = new fl();
        int iM = this.f186947d.m();
        int i26 = i16 - iM;
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) wVar;
        com.tencent.mm.storage.i8 item = kVar.getItem(i26);
        if (item != null) {
            flVar.f187389a = item.getMsgId();
        } else {
            com.tencent.mm.storage.i8 item2 = kVar.getItem((i16 + 1) - iM);
            if (item2 != null) {
                flVar.f187389a = item2.getMsgId();
            }
        }
        int count = i26 + i17 + 2;
        if (count > kVar.getCount() - 1) {
            count = kVar.getCount() - 1;
        }
        com.tencent.mm.storage.i8 item3 = kVar.getItem(count);
        if (item3 != null) {
            flVar.f187390b = item3.getMsgId();
        }
        this.f188271x = flVar;
        if (!this.f188266s) {
            if (this.f188264q.get()) {
                this.f188269v = false;
                return;
            } else if (this.f188269v) {
                this.f188269v = false;
                return;
            } else {
                this.f188269v = true;
                u0();
                return;
            }
        }
        this.f188269v = false;
        Future future = this.f188267t;
        if (future != null) {
            future.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        cl clVar = new cl(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f188267t = t0Var.z(clVar, 300L, false);
    }

    @Override // ym.d
    public void g0(View view, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "onScrollStateChanged %s", Integer.valueOf(i16));
        this.f188269v = false;
        if (i16 != 0) {
            this.f188266s = true;
            return;
        }
        this.f188266s = false;
        if (this.f188264q.get()) {
            return;
        }
        u0();
    }

    public boolean i0(com.tencent.mm.storage.i8 i8Var) {
        if (!i8Var.e3()) {
            return false;
        }
        if (!nt0.n8.b().F()) {
            tw4.u7.k(this.f186947d.g(), this.f186947d.f315264l.getContentView());
            return true;
        }
        com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
        if (w0VarK0 != null && i8Var.getMsgId() == w0VarK0.f193241i) {
            w0VarK0.J(true);
        }
        if (!this.f186947d.v().equals("medianote")) {
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.n(i8Var.V0(), i8Var.P0()));
        }
        com.tencent.mm.ui.chatting.fb.e(i8Var);
        return true;
    }

    public final void j0() {
        boolean zIsHeld;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "voiceComponent doPause", null);
        this.f188258h = false;
        if (com.tencent.mm.storage.d3.y4(this.f186947d.v())) {
            nt0.x7.c();
            nt0.d8 d8VarC = nt0.x7.c();
            nt0.b8 b8Var = this.A;
            q24.l lVar = (q24.l) d8VarC;
            if (b8Var != null) {
                ((HashSet) lVar.f332703h).remove(b8Var);
            }
        }
        View view = this.D;
        if (view != null && view.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "doPause set voiceinputMask GONE", null);
            View view2 = this.D;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/VoiceComponent", "doPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/VoiceComponent", "doPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e.setVoiceInputShowCallback(null);
        nt0.n8.b().q().w(26, Boolean.valueOf(this.f188255e));
        com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
        if (w0VarK0 != null && w0VarK0.n()) {
            com.tencent.mm.ui.tools.wb wbVar = com.tencent.mm.ui.tools.wb.f197498a;
            if (!(com.tencent.mm.ui.tools.wb.f197501d ? com.tencent.mm.ui.tools.wb.f197500c : true)) {
                this.f188262o = true;
                wbVar.b(true);
                com.tencent.mm.app.x.INSTANCE.a(this.f188263p);
                return;
            }
        }
        com.tencent.mm.ui.tools.wb.f197498a.b(true);
        synchronized (com.tencent.mm.ui.y9.f199221w0) {
            PowerManager.WakeLock wakeLock = com.tencent.mm.ui.y9.f199220v0;
            zIsHeld = wakeLock != null ? wakeLock.isHeld() : false;
        }
        if (zIsHeld || w0VarK0 == null) {
            return;
        }
        w0VarK0.g();
        w0VarK0.J(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "AutoPlay release", null);
        com.tencent.mm.sdk.platformtools.u7 u7Var = w0VarK0.f193251v;
        if (u7Var != null) {
            u7Var.b();
        }
    }

    public com.tencent.mm.ui.chatting.w0 k0() {
        return (com.tencent.mm.ui.chatting.w0) this.f188257g.d();
    }

    public com.tencent.mm.ui.chatting.w0 l0() {
        return (com.tencent.mm.ui.chatting.w0) this.f188257g.b();
    }

    public boolean m0(long j16) {
        ConcurrentHashMap concurrentHashMap = this.f188261n;
        if (concurrentHashMap.containsKey(Long.valueOf(j16))) {
            return ((Boolean) concurrentHashMap.get(Long.valueOf(j16))).booleanValue();
        }
        return false;
    }

    public boolean n0() {
        boolean z16 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187075r;
        boolean z17 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187076s;
        return z16 ? z17 ? ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187066f.y0(1) : ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187067g.y0(1) : ((this.f186947d.A() || z17) && this.f186947d.s().T == 0) || nt0.b2.N(this.f186947d.s());
    }

    public boolean o0(long j16) {
        com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
        return w0VarK0 != null && w0VarK0.n() && w0VarK0.f193241i == j16;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        dw0.w0 w0VarJ;
        com.tencent.mm.sdk.platformtools.q3 q3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " sceneType:" + n1Var.getType(), null);
        this.f186947d.b();
        nx4.c cVar = this.f186947d;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "onSceneEnd fragment not foreground, return", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.U0(cVar.g())) {
            Activity activityG = this.f186947d.g();
            if (!(com.tencent.mm.ui.ic.a(activityG, i16, i17, str, 7) || com.tencent.mm.plugin.account.ui.d.a(activityG, i16, i17, new Intent().setClass(activityG, LauncherUI.class).putExtra("Intro_Switch", true).putExtra("animation_pop_in", true).addFlags(67108864), str)) && i16 == 0 && i17 == 0 && n1Var.getType() == 127 && (w0VarJ = dw0.x0.j(((dw0.p) n1Var).f216692f)) != null && w0VarJ.f216741i == 99) {
                if (com.tencent.mm.sdk.platformtools.z5.a(this.f186947d.g())) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "playUploadVoiceSound NotificationMuted", null);
                    return;
                }
                if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voice_component_upload_sound_async, 0) == 1)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "sync playUploadVoiceSound", null);
                    com.tencent.mm.sdk.platformtools.z5.b(this.f186947d.g(), R.string.g9);
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "async playUploadVoiceSound", null);
                HashMap map = com.tencent.mm.modelbase.c.f66494a;
                final dl dlVar = new dl(this);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AsyncMediaPlayerWrapper", "play, tag:".concat("VoiceComponent_playUploadVoiceSound"), null);
                HashMap map2 = com.tencent.mm.modelbase.c.f66494a;
                com.tencent.mm.modelbase.j0 j0Var = (com.tencent.mm.modelbase.j0) map2.get("VoiceComponent_playUploadVoiceSound");
                if (j0Var == null || !j0Var.f66564a.isAlive()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AsyncMediaPlayerWrapper", "createNewHandler, tag:".concat("VoiceComponent_playUploadVoiceSound"), null);
                    HandlerThread handlerThread = new HandlerThread("VoiceComponent_playUploadVoiceSound");
                    handlerThread.start();
                    com.tencent.mm.modelbase.j0 j0Var2 = new com.tencent.mm.modelbase.j0(handlerThread, new com.tencent.mm.sdk.platformtools.q3(handlerThread.getLooper()));
                    map2.put("VoiceComponent_playUploadVoiceSound", j0Var2);
                    q3Var = j0Var2.f66565b;
                } else {
                    q3Var = j0Var.f66565b;
                }
                q3Var.post(new Runnable(dlVar) { // from class: com.tencent.mm.modelbase.b

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.a f66483d;

                    {
                        kotlin.jvm.internal.o.g(dlVar, "function");
                        this.f66483d = dlVar;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f66483d.invoke();
                    }
                });
            }
        }
    }

    public void p0(MMFragment mMFragment, boolean z16) {
        if (mMFragment.getLandscapeMode()) {
            if (!z16) {
                mMFragment.setRequestedOrientation(-1);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "rotation %d", Integer.valueOf(mMFragment.getWindowManager().getDefaultDisplay().getOrientation()));
            int orientation = mMFragment.getWindowManager().getDefaultDisplay().getOrientation();
            if (orientation == 0) {
                mMFragment.setRequestedOrientation(1);
                return;
            }
            if (orientation == 1) {
                mMFragment.setRequestedOrientation(0);
            } else if (orientation == 2) {
                mMFragment.setRequestedOrientation(9);
            } else {
                if (orientation != 3) {
                    return;
                }
                mMFragment.setRequestedOrientation(8);
            }
        }
    }

    public void q0() {
        this.f186947d.M(false);
        com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
        if (w0VarK0 != null && this.f188262o) {
            this.f188262o = false;
            w0VarK0.g();
            w0VarK0.J(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "AutoPlay release", null);
            com.tencent.mm.sdk.platformtools.u7 u7Var = w0VarK0.f193251v;
            if (u7Var != null) {
                u7Var.b();
            }
        }
        com.tencent.mm.app.x.INSTANCE.p(this.f188263p);
        this.f188262o = false;
    }

    public final void r0(com.tencent.mm.ui.chatting.w0 w0Var) {
        vj.n nVarK0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "resetAutoPlay autoPlay is:%s tid:%d looper:%s", w0Var, Long.valueOf(Thread.currentThread().getId()), Looper.myLooper());
        String str = this.f188273z;
        if (str == null || !str.equals(this.f186947d.v())) {
            String strV = this.f186947d.v();
            this.f188273z = strV;
            w0Var.f(strV);
        }
        boolean zM1 = com.tencent.mm.sdk.platformtools.x8.m1((Boolean) nt0.n8.b().q().l(16387, null), true);
        if (!w0Var.C) {
            w0Var.f193254y = zM1;
            w0Var.g();
        }
        vj.o oVarP0 = ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).p0();
        if (oVarP0 == null || (nVarK0 = oVarP0.K0(false)) == null) {
            return;
        }
        JSONObject jSONObject = nVarK0.f383188a;
        if (jSONObject != null) {
            nVarK0.f383202o = jSONObject.optInt("AudioPlayType", 0) == 1;
        }
        if (nVarK0.f383202o) {
            w0Var.B = false;
        }
    }

    public void s0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ChattingUI.VoiceComponent", "setForceSpeakOff value is %s", Boolean.valueOf(z16));
        hx4.r0 r0Var = (hx4.r0) this.f186947d.f315255c.a(hx4.r0.class);
        if (z16) {
            this.f188255e = true;
            nt0.n8.b().q().w(26, Boolean.TRUE);
            ((tb) r0Var).C0(0);
            co.a.makeText(this.f186947d.g(), this.f186947d.q().getString(R.string.fdo), 0).show();
            nx4.c cVar = this.f186947d;
            cVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "[updateOptionMenuIcon] menuID:%d iconID:%s", 2, Integer.valueOf(R.raw.actionbar_ear_icon));
            cVar.f315265m.updateOptionMenuIcon(2, R.raw.actionbar_ear_icon);
            com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
            if (w0VarK0 != null) {
                w0VarK0.G(false);
                w0VarK0.K();
                return;
            }
            return;
        }
        this.f188255e = false;
        nt0.n8.b().q().w(26, Boolean.FALSE);
        ((tb) r0Var).C0(8);
        co.a.makeText(this.f186947d.g(), this.f186947d.q().getString(R.string.fdp), 0).show();
        nx4.c cVar2 = this.f186947d;
        cVar2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingContext", "[updateOptionMenuIcon] menuID:%d iconID:%s", 2, Integer.valueOf(R.raw.actionbar_loud_icon));
        cVar2.f315265m.updateOptionMenuIcon(2, R.raw.actionbar_loud_icon);
        com.tencent.mm.ui.chatting.w0 w0VarK02 = k0();
        if (w0VarK02 != null) {
            if (nf1.f.ma()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "setForceSpeakOff true but isBluetoothOn", null);
            } else {
                w0VarK02.G(true);
            }
            w0VarK02.K();
        }
    }

    public void u0() {
        if (((qf) ((hx4.g1) this.f186947d.f315255c.a(hx4.g1.class))).f188012e) {
            return;
        }
        hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
        List list = ((com.tencent.mm.ui.chatting.adapter.k) wVar).K;
        if (list != null) {
            this.f188272y = ((rd5.t0) rd5.t0.f344539d).B(new el(this, list, wVar));
        }
    }

    public void v0() {
        hx4.r0 r0Var = (hx4.r0) this.f186947d.f315255c.a(hx4.r0.class);
        hx4.x xVar = (hx4.x) this.f186947d.f315255c.a(hx4.x.class);
        hx4.g1 g1Var = (hx4.g1) this.f186947d.f315255c.a(hx4.g1.class);
        if (((e5) xVar).f187307g || ((qf) g1Var).f188012e || this.f186947d.C()) {
            this.f186947d.T(2, false);
            tb tbVar = (tb) r0Var;
            tbVar.C0(8);
            tbVar.B0(8);
            return;
        }
        if (n0()) {
            ((tb) r0Var).B0(0);
        } else {
            ((tb) r0Var).B0(8);
        }
        Boolean bool = (Boolean) nt0.n8.b().q().l(26, null);
        if (bool == null) {
            this.f188255e = false;
        } else {
            this.f188255e = bool.booleanValue();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "triggerTitleIcon and setForceSpeakOff value is %s", Boolean.valueOf(this.f188255e));
        ((tb) r0Var).C0(this.f188255e ? 0 : 8);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "summeranrt resetAutoPlay looper[%s]", Looper.myLooper());
        this.f188258h = true;
        com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
        if (!this.f188262o && w0VarK0 != null && !w0VarK0.m()) {
            r0(w0VarK0);
            w0VarK0.G(!this.f188255e);
            w0VarK0.s();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "summeranrt resetAutoPlay complete", null);
        if (com.tencent.mm.storage.d3.y4(this.f186947d.v())) {
            nt0.x7.c();
            nt0.d8 d8VarC = nt0.x7.c();
            nt0.b8 b8Var = this.A;
            q24.l lVar = (q24.l) d8VarC;
            if (b8Var != null) {
                ((HashSet) lVar.f332703h).add(b8Var);
            }
        }
        if (!cv0.c.g()) {
            ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e.setVoiceInputShowCallback(this.E);
        }
        v0();
        com.tencent.mm.app.x.INSTANCE.p(this.f188263p);
        com.tencent.mm.ui.tools.wb.f197498a.b(true);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.ui.chatting.w0 w0VarK0 = k0();
        if (w0VarK0 == null || !w0VarK0.m()) {
            j0();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "onChattingPause: background playing, skip pause", null);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        v0();
    }
}
