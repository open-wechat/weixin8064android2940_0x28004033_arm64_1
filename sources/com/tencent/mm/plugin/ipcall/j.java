package com.tencent.mm.plugin.ipcall;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.autogen.events.VoipCheckIsDeviceUsingEvent;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.ipcall.model.IPCallForegroundService;
import com.tencent.mm.plugin.ipcall.model.o;
import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.ipcall.ui.IPCallTalkUI;
import com.tencent.mm.plugin.ipcall.ui.a6;
import com.tencent.mm.plugin.ipcall.ui.l6;
import com.tencent.mm.plugin.voip.model.a2;
import com.tencent.mm.plugin.voip.model.b2;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.plugin.voip.ui.VoipViewFragment;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dl.v00;
import eo.g0;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import od4.h0;
import od4.i0;
import od4.k0;
import rd5.t0;
import rg0.j1;
import s3.j0;
import tw4.e1;
import wk.w;
import yc4.v;

/* loaded from: classes13.dex */
public class j implements o, vy2.b, a2 {

    /* renamed from: u, reason: collision with root package name */
    public static final q3 f133973u = new q3(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public l f133974d;

    /* renamed from: e, reason: collision with root package name */
    public bz2.l f133975e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f133976f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f133977g = false;

    /* renamed from: h, reason: collision with root package name */
    public final Object f133978h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public final l5 f133979i = new d(this);

    /* renamed from: m, reason: collision with root package name */
    public final IListener f133980m;

    /* renamed from: n, reason: collision with root package name */
    public final IListener f133981n;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f133982o;

    /* renamed from: p, reason: collision with root package name */
    public final Runnable f133983p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f133984q;

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.plugin.voip.ui.e f133985r;

    /* renamed from: s, reason: collision with root package name */
    public long f133986s;

    /* renamed from: t, reason: collision with root package name */
    public e4 f133987t;

    public j() {
        final b0 b0Var = b0.f50648d;
        this.f133980m = new IListener<BackupProcessMgrExitEvent>(b0Var) { // from class: com.tencent.mm.plugin.ipcall.IPCallManager$2
            {
                this.__eventId = 176812961;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.IPCallManager", "recevive BackupProcessMgrExitEvent", null);
                this.f133963d.l(0, 0);
                return false;
            }
        };
        this.f133981n = new IListener<VoipCheckIsDeviceUsingEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.ipcall.IPCallManager$3
            {
                this.__eventId = 1403859438;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipCheckIsDeviceUsingEvent voipCheckIsDeviceUsingEvent = (VoipCheckIsDeviceUsingEvent) iEvent;
                if (voipCheckIsDeviceUsingEvent instanceof VoipCheckIsDeviceUsingEvent) {
                    v00 v00Var = voipCheckIsDeviceUsingEvent.f52284g;
                    v00Var.f214311a = false;
                    v00Var.f214312b = false;
                    v00Var.f214313c = true;
                    v00Var.f214314d = "";
                }
                return false;
            }
        };
        this.f133982o = new e(this);
        this.f133983p = new f(this);
        this.f133985r = new g(this);
        this.f133986s = 0L;
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void a() {
        if (r.Ia().f134012a != 5) {
            m2.j("MicroMsg.IPCallManager", "onResumeGoodNetStatus currentState != accept:%d", Integer.valueOf(r.Ia().f134012a));
            return;
        }
        uy2.d dVarGa = r.ga();
        dVarGa.getClass();
        m2.j("MicroMsg.IPCallDeviceManager", "onResumeGoodNetStatus", null);
        l6 l6Var = dVarGa.f376888d;
        if (l6Var != null) {
            l6Var.b();
        }
    }

    public void b(boolean z16) {
        synchronized (this.f133978h) {
            this.f133984q = false;
            v.da().a(z16);
            ((NotificationManager) a3.f181960a.getSystemService("notification")).cancel(42);
        }
    }

    public boolean c(int i16, int i17, int i18) throws IllegalStateException {
        int iG;
        boolean z16;
        com.tencent.mm.plugin.voip.model.e eVar;
        w wVar;
        ty2.g gVar = r.Ka().f134028u;
        if (!r.Ia().f(i16)) {
            m2.j("MicroMsg.IPCallManager", "finishIPCall, cannot finish now, currentState: %s", r.Ia().a());
            if (gVar != null) {
                m2.j("MicroMsg.IPCallManager", "finishIPCall, cannot finish now inviteId:%d, roomId:%d, state:%d,errStatus:%d, pstnErrCode:%d", Integer.valueOf(gVar.f368067d), Integer.valueOf(gVar.f368064a), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
            }
            return false;
        }
        if (gVar != null) {
            m2.j("MicroMsg.IPCallManager", "finishIPCall inviteId:%d, roomId:%d, state:%d, errStatus:%d, pstnErrCode:%d", Integer.valueOf(gVar.f368067d), Integer.valueOf(gVar.f368064a), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        }
        r.Fa().f();
        k0 k0VarFa = r.Fa();
        boolean zM = r.ga().f376886b.m();
        k0VarFa.getClass();
        String strE = a3.e();
        Context context = k0VarFa.f318804b;
        context.getSharedPreferences(strE, 0).getBoolean("settings_shake", true);
        nf1.f.da("voip").a(zM);
        if (zM) {
            m mVarC = n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            mf1.h jVar = ((nf1.f) mVarC).f310834e;
            if (jVar == null) {
                jVar = new mf1.j();
                m mVarC2 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                ((nf1.f) mVarC2).f310834e = jVar;
                m mVarC3 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                ((nf1.f) mVarC3).f310836g[0] = "music";
            }
            mf1.h.x(jVar, 0, null, 2, null);
        } else {
            m mVarC4 = n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            mf1.h jVar2 = ((nf1.f) mVarC4).f310834e;
            if (jVar2 == null) {
                jVar2 = new mf1.j();
                m mVarC5 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                ((nf1.f) mVarC5).f310834e = jVar2;
                m mVarC6 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                ((nf1.f) mVarC6).f310836g[0] = "music";
            }
            mf1.h.x(jVar2, 2, null, 2, null);
        }
        m2.j("MicroMsg.RingPlayer", "playSound, shake: %s, isSpeakerOn: %s, type: %s", Boolean.FALSE, Boolean.valueOf(zM), 2);
        k0VarFa.f318810h = System.currentTimeMillis();
        sn.g gVar2 = new sn.g();
        try {
            gVar2.setDataSource(context, k0VarFa.c("close_lower_volume"));
            gVar2.setOnCompletionListener(new h0(k0VarFa));
            gVar2.setOnErrorListener(new i0(k0VarFa));
            gVar2.setAudioStreamType((nf1.f.ma() || !zM) ? 0 : 2);
            gVar2.prepare();
            gVar2.setLooping(false);
            gVar2.start();
            if (System.currentTimeMillis() - k0VarFa.f318810h > 2000) {
                k0VarFa.f318808f = 7;
            }
        } catch (Throwable th6) {
            m2.s("MicroMsg.RingPlayer", "playSound Failed Throwable t = ", th6);
            k0VarFa.f318808f = 6;
            gVar2.stop();
            gVar2.release();
        }
        m2.j("MicroMsg.IPCallManager", "closeDeviceEngine", null);
        b2.a().e();
        b2.a().b(null);
        vy2.d dVarCa = r.Ca();
        uy2.h hVar = r.ga().f376886b.f359549m;
        int i19 = (hVar == null || (wVar = hVar.f376894a) == null) ? 0 : wVar.f392673a;
        if (dVarCa.D == 0) {
            dVarCa.D = i19;
        }
        vy2.d dVarCa2 = r.Ca();
        uy2.c cVar = r.ga().f376886b.f359548l;
        int i26 = (cVar == null || (eVar = cVar.f376880a) == null) ? 0 : eVar.L;
        if (dVarCa2.E == 0) {
            dVarCa2.E = i26;
        }
        uy2.d dVarGa = r.ga();
        dVarGa.getClass();
        vy2.c cVarMa = r.ma();
        uy2.c cVar2 = dVarGa.f376886b.f359548l;
        if (cVar2 != null) {
            com.tencent.mm.plugin.voip.model.e eVar2 = cVar2.f376880a;
            iG = (eVar2 == null || !cVar2.f376882c) ? -1 : eVar2.g();
        } else {
            iG = 0;
        }
        cVarMa.f387172a.f166818l0 = iG == -1 ? 0 : (int) ((r9.g(iG) / r9.f(iG)) * 100);
        dVarGa.f376889e = null;
        sy2.b bVar = dVarGa.f376886b;
        uy2.c cVar3 = bVar.f359548l;
        if (cVar3 != null && cVar3.f376882c) {
            m2.j("MicroMsg.IPCallAudioPlayer", "stopPlay", null);
            synchronized (cVar3.f376881b) {
                ot4.d.b(new uy2.b(cVar3, cVar3.f376880a), "IPCallAudioPlayer_stop");
                cVar3.f376882c = false;
                cVar3.f376880a = null;
            }
        }
        bVar.p("ipcall");
        bVar.f359547k = null;
        bVar.f359550n.a();
        dVarGa.f376888d = null;
        uy2.d dVarGa2 = r.ga();
        uy2.h hVar2 = dVarGa2.f376886b.f359549m;
        if (hVar2 != null && hVar2.f376896c) {
            m2.j("MicroMsg.IPCallRecorder", "stop record", null);
            synchronized (hVar2.f376895b) {
                w wVar2 = hVar2.f376894a;
                if (wVar2 != null) {
                    ot4.d.b(new uy2.g(hVar2, wVar2), "IPCallRecorder_stopRecord");
                    hVar2.f376894a = null;
                    hVar2.f376896c = false;
                    hVar2.f376897d = false;
                }
            }
        }
        dVarGa2.f376889e = null;
        vy2.c cVarMa2 = r.ma();
        cVarMa2.getClass();
        m2.j("MicroMsg.IPCallEngineManager", "close engine", null);
        v2protocal v2protocalVar = cVarMa2.f387172a;
        v2protocalVar.C(true);
        vy2.d dVarCa3 = r.Ca();
        if (x8.K0(dVarCa3.f387201x) && x8.K0(dVarCa3.f387200w)) {
            dVarCa3.f387201x = r.ma().f387172a.v(dVarCa3.f387185h == 1, r.Ka().f134028u.f368089z);
            dVarCa3.f387200w = r.ma().f387172a.w();
            v2protocal v2protocalVar2 = r.ma().f387172a;
            dVarCa3.f387202y = v2protocalVar2.j() + "," + v2protocalVar2.K0 + "," + (v2protocal.f166765b2 & 255) + v2protocalVar2.g() + "," + v2protocalVar2.f166818l0;
        }
        v2protocalVar.D();
        cVarMa2.f387175d = false;
        cVarMa2.f387174c = false;
        cVarMa2.f387176e = false;
        q3 q3Var = f133973u;
        q3Var.removeCallbacks(this.f133983p);
        q3Var.removeCallbacks(this.f133982o);
        e4 e4Var = this.f133987t;
        if (e4Var != null) {
            e4Var.d();
            this.f133987t = null;
        }
        r.Ca().f387187j = i18;
        vy2.d dVarCa4 = r.Ca();
        if (dVarCa4.f387199v == 0 && dVarCa4.f387198u != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dVarCa4.f387199v = jCurrentTimeMillis;
            dVarCa4.f387186i = (jCurrentTimeMillis - dVarCa4.f387198u) / 1000;
        }
        if (i16 == 8) {
            r.Ka().c();
            r.Ca().a();
            bz2.l lVar = this.f133975e;
            if (lVar != null && lVar.systemRowid != -1) {
                lVar.field_status = 2;
                r.Ba().G0(lVar);
            }
        } else if (i16 == 12) {
            r.Ka().c();
            r.Ca().a();
            if (i17 == 11) {
                bz2.l lVar2 = this.f133975e;
                if (lVar2 != null && lVar2.systemRowid != -1) {
                    lVar2.field_status = 7;
                    r.Ba().G0(lVar2);
                }
            } else {
                bz2.l lVar3 = this.f133975e;
                if (lVar3 != null && lVar3.systemRowid != -1) {
                    lVar3.field_status = 6;
                    r.Ba().G0(lVar3);
                }
            }
        } else if (i16 == 9) {
            r.Ka().m(1);
            vy2.d dVarCa5 = r.Ca();
            dVarCa5.getClass();
            m2.j("MicroMsg.IPCallReportHelper", "selfShutdown", null);
            dVarCa5.f387182e = 1;
            bz2.l lVar4 = this.f133975e;
            long j16 = r.Ca().f387186i;
            if (lVar4 != null && lVar4.systemRowid != -1) {
                lVar4.field_status = 4;
                lVar4.field_duration = j16;
                r.Ba().G0(lVar4);
            }
        } else if (i16 == 10) {
            r.Ka().m(1);
            vy2.d dVarCa6 = r.Ca();
            dVarCa6.getClass();
            m2.j("MicroMsg.IPCallReportHelper", "otherSideUserShutdown", null);
            dVarCa6.f387180c = 1;
            bz2.l lVar5 = this.f133975e;
            long j17 = r.Ca().f387186i;
            if (lVar5 != null && lVar5.systemRowid != -1) {
                lVar5.field_status = 5;
                lVar5.field_duration = j17;
                r.Ba().G0(lVar5);
            }
        } else if (i16 == 11) {
            if (i17 == 5) {
                r.Ka().m(3);
            } else if (i17 == 11) {
                r.Ka().m(1);
            } else {
                r.Ka().m(2);
            }
            vy2.d dVarCa7 = r.Ca();
            dVarCa7.getClass();
            m2.j("MicroMsg.IPCallReportHelper", "selfShutdown", null);
            dVarCa7.f387182e = 1;
            if (i17 == 11) {
                bz2.l lVar6 = this.f133975e;
                if (lVar6 != null && lVar6.systemRowid != -1) {
                    lVar6.field_status = 7;
                    r.Ba().G0(lVar6);
                }
            } else {
                bz2.l lVar7 = this.f133975e;
                long j18 = r.Ca().f387186i;
                if (lVar7 != null && lVar7.systemRowid != -1) {
                    lVar7.field_status = 4;
                    lVar7.field_duration = j18;
                    r.Ba().G0(lVar7);
                }
            }
        }
        if (r.Ka().f134030w) {
            if (this.f133984q || r.Ka().f134028u.f368064a == 0 || r.Ka().f134028u.f368066c == 0) {
                m2.e("MicroMsg.IPCallManager", "roomId = 0,ignore feedback", null);
            } else {
                Context context2 = a3.f181960a;
                int i27 = r.Ka().f134028u.f368064a;
                long j19 = r.Ka().f134028u.f368066c;
                m2.j("MicroMsg.IPCallPluginUtil", "tryShowFeedbackDialog", null);
                if (k.a()) {
                    int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("WCOMaxTimesForShowFeedback", 0);
                    r2 r2VarQ = n8.b().q();
                    y2 y2Var = y2.USERFINO_IPCALL_SHOW_FEEDBACK_TIME_COUNT_INT;
                    int iIntValue = ((Integer) r2VarQ.m(y2Var, 0)).intValue();
                    r2 r2VarQ2 = n8.b().q();
                    y2 y2Var2 = y2.USERFINO_IPCALL_SHOW_FEEDBACK_LAST_TIME_LONG;
                    long jLongValue = ((Long) r2VarQ2.m(y2Var2, 0L)).longValue();
                    long jI1 = x8.i1();
                    long j26 = jI1 - jLongValue;
                    if (j26 > 86400) {
                        m2.j("MicroMsg.IPCallPluginUtil", "tryShowFeedbackDialog reset time", null);
                        iIntValue = 0;
                    }
                    if (iIntValue >= iB) {
                        m2.j("MicroMsg.IPCallPluginUtil", "tryShowFeedbackDialog reach max time" + iB, null);
                    } else if (j26 < 1800) {
                        m2.j("MicroMsg.IPCallPluginUtil", "tryShowFeedbackDialog not reach INTERVAL_TIMES_TRY_SHOW_WCO_FEEDBACK_MAIN", null);
                    } else {
                        n8.b().q().x(y2Var, Integer.valueOf(iIntValue + 1));
                        n8.b().q().x(y2Var2, Long.valueOf(jI1));
                        Intent intent = new Intent();
                        intent.putExtra("IPCallFeedbackDialogUI_KRoomId", i27);
                        intent.putExtra("IPCallFeedbackDialogUI_KCallseq", j19);
                        oq4.l.j(context2, "ipcall", ".ui.IPCallFeedbackDialogUI", intent, null);
                    }
                }
            }
        }
        r.Ka().f134019i = null;
        r.ma().f387177f = null;
        r.Ia().f134012a = -1;
        uy2.d dVar = r.fa().f134036g;
        if (dVar.f376887c) {
            dVar.f376886b.getClass();
            nf1.f.f310832h.m("ipcall");
            dVar.f376887c = false;
        }
        ((t0) t0.f344539d).B(new h(this));
        ((p5) n0.c(p5.class)).ga(this.f133979i);
        this.f133981n.dead();
        this.f133980m.dead();
        m2.o("MicroMsg.IPCallManager", "unbindIPCallForegroundIfNeed", new Object[0]);
        if (!eo.h.c(26)) {
            return true;
        }
        try {
            Intent intent2 = new Intent();
            intent2.setClass(a3.f181960a, IPCallForegroundService.class);
            a3.f181960a.stopService(intent2);
            z16 = true;
        } catch (Exception e16) {
            m2.n("MicroMsg.IPCallManager", e16, "unbindIPCallForegroundIfNeed error: %s", e16.getMessage());
            z16 = false;
        }
        if (!z16) {
            return true;
        }
        this.f133977g = false;
        return true;
    }

    public void d() {
        synchronized (this.f133978h) {
            if (r.Ia().d()) {
                if (this.f133984q) {
                    m();
                    return;
                }
                this.f133984q = true;
                co.a.makeText(a3.f181960a, R.string.h2d, 0).show();
                Intent intent = new Intent();
                intent.setFlags(268435456);
                intent.setClass(a3.f181960a, IPCallTalkUI.class);
                intent.putExtra("IPCallTalkUI_isFromMiniNotification", true);
                v.da().d(intent, false, true, this.f133985r);
                m();
                l lVar = this.f133974d;
                if (lVar != null) {
                    ((l6) lVar).f134449w.finish();
                }
            }
        }
    }

    public void e(int i16, String str, String str2, int i17) {
        m2.j("MicroMsg.IPCallManager", "onAccountOverdue, currentState: %s", r.Ia().a());
        if (l(8, 9)) {
            k(8, str, str2, i17);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void f() {
    }

    public void g(int i16, String str, String str2, int i17) {
        m2.j("MicroMsg.IPCallManager", "onCallPhoneNumberInvalid, currentState: %s", r.Ia().a());
        if (l(11, 0)) {
            k(11, str, str2, i17);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void h(boolean z16) {
        if (r.Ia().f134012a != 5) {
            m2.j("MicroMsg.IPCallManager", "onBadNetStatus currentState != accept:%d", Integer.valueOf(r.Ia().f134012a));
            return;
        }
        uy2.d dVarGa = r.ga();
        dVarGa.getClass();
        m2.j("MicroMsg.IPCallDeviceManager", "onBadNetStatus", null);
        l6 l6Var = dVarGa.f376888d;
        if (l6Var != null) {
            TextView textView = l6Var.f134437k;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view = l6Var.f134438l;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/TalkUIController", "tryShowNetStatusWarning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/TalkUIController", "tryShowNetStatusWarning", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (dVarGa.f376886b.m()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - dVarGa.f376890f > 30000) {
            dVarGa.f376890f = jCurrentTimeMillis;
            v.fa().f166574a.getClass();
        }
    }

    public void i(int i16) {
        m2.j("MicroMsg.IPCallManager", "onChannelConnectFailed, currentState: %s", r.Ia().a());
        if (r.ma().f387175d) {
            m2.j("MicroMsg.IPCallManager", "onChannelConnectFailed, channel already connected", null);
            if (l(5, i16)) {
                k(5, null, a3.f181960a.getString(R.string.apy), 1);
                return;
            }
            return;
        }
        m2.j("MicroMsg.IPCallManager", "onChannelConnectFailed, channel not connet, may be request connect failed", null);
        if (l(4, i16)) {
            k(4, null, a3.f181960a.getString(R.string.apy), 1);
        }
    }

    public void j(int i16, String str, String str2, int i17, int i18) {
        m2.j("MicroMsg.IPCallManager", "onDisasterHappen, currentState: %s", r.Ia().a());
        if (l(12, 0)) {
            j(12, str, str2, i17, i18);
        }
    }

    public void k(int i16, String str, String str2, int i17) {
        l lVar = this.f133974d;
        if (lVar == null) {
            co.a.makeText(a3.f181960a, str2, 1).show();
            return;
        }
        l6 l6Var = (l6) lVar;
        if (i17 == 1) {
            l6Var.D = false;
        }
        if (i16 == 8) {
            if (i17 != 1) {
                l6Var.j(str, str2, i17, l6Var.f134449w.getString(R.string.g3g));
                l6Var.k(8);
                return;
            }
            l6Var.getClass();
            if (x8.K0(str)) {
                str = l6Var.f134449w.getString(R.string.g3h);
            }
            IPCallTalkUI iPCallTalkUI = l6Var.f134449w;
            e1.D(iPCallTalkUI, str2, str, iPCallTalkUI.getString(R.string.g3i), false, new a6(l6Var));
            l6Var.k(8);
            return;
        }
        if (i16 == 10) {
            l6Var.j(str, str2, i17, null);
            l6Var.k(10);
        } else {
            if (i16 == 11) {
                l6Var.j(str, str2, i17, null);
                l6Var.k(11);
                return;
            }
            l6Var.j(str, str2, i17, null);
            if (i16 == 5) {
                l6Var.k(3);
            } else {
                l6Var.k(2);
            }
        }
    }

    public boolean l(int i16, int i17) {
        return r.Ia().c() ? i16 == 0 ? c(9, i16, i17) : c(11, i16, i17) : i16 == 0 ? c(8, i16, i17) : c(12, i16, i17);
    }

    public void m() {
        if (eo.h.a(26)) {
            String string = r.Ia().c() ? a3.f181960a.getString(R.string.f48175g41, String.format("%02d:%02d", Long.valueOf(x8.H1(this.f133986s) / 60), Long.valueOf(x8.H1(this.f133986s) % 60))) : a3.f181960a.getString(R.string.f48174g40);
            Intent intent = new Intent(a3.f181960a, (Class<?>) IPCallTalkUI.class);
            intent.putExtra("IPCallTalkUI_isFromMiniNotification", true);
            PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 42, intent, g0.a(134217728));
            int i16 = eo.h.a(19) ? R.drawable.c7u : R.drawable.c7v;
            j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
            j0Var.m(a3.f181960a.getString(R.string.f48174g40));
            j0Var.B.when = System.currentTimeMillis();
            j0Var.g(a3.f181960a.getString(R.string.g3s));
            j0Var.f(string);
            j0Var.f351597g = activity;
            Notification notificationC = j0Var.c();
            notificationC.icon = i16;
            notificationC.flags |= 32;
            ((x) n8.f()).m(42, notificationC, false);
        }
        if (r.Ia().c()) {
            com.tencent.mm.plugin.voip.ui.t0 t0VarDa = v.da();
            int iH1 = (int) x8.H1(this.f133986s);
            int i17 = iH1 > 0 ? iH1 : 0;
            if (t0VarDa.f166945a != null) {
                t0VarDa.f166945a.f(String.format("%02d:%02d", Integer.valueOf(i17 / 60), Integer.valueOf(i17 % 60)));
                return;
            }
            return;
        }
        com.tencent.mm.plugin.voip.ui.t0 t0VarDa2 = v.da();
        String string2 = a3.f181960a.getString(R.string.h3d);
        VoipViewFragment voipViewFragment = t0VarDa2.f166945a;
        if (voipViewFragment != null) {
            voipViewFragment.e(string2);
        }
    }

    public final void n() {
        m2.j("MicroMsg.IPCallManager", "startTimeCount", null);
        e4 e4Var = this.f133987t;
        if (e4Var != null) {
            e4Var.d();
            return;
        }
        if (e4Var == null) {
            this.f133987t = new e4(Looper.getMainLooper(), (d4) new i(this), true);
        }
        this.f133987t.c(1000L, 1000L);
    }

    @Override // com.tencent.mm.plugin.voip.model.a2
    public void o() {
    }
}
