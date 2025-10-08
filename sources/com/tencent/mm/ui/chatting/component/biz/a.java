package com.tencent.mm.ui.chatting.component.biz;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bu0.a1;
import bu0.d2;
import bu0.v0;
import bu0.x2;
import bu0.y0;
import bv4.n0;
import bw.g1;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.app.plugin.exdevice.ChattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener;
import com.tencent.mm.app.plugin.exdevice.ChattingUIExDeviceLogic$OpFromExDeviceEventListener;
import com.tencent.mm.autogen.events.AppMsgRelatedInfoUpdateEvent;
import com.tencent.mm.autogen.events.BizFansNeedCheckFansNotifyEvent;
import com.tencent.mm.autogen.events.ExDeviceOpInChattingUIEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.p4;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.LiveBizSessionTipsBar;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.component.l2;
import com.tencent.mm.ui.chatting.component.n8;
import com.tencent.mm.ui.chatting.component.ud;
import com.tencent.mm.ui.chatting.component.w3;
import com.tencent.mm.ui.y9;
import cu0.o0;
import dl.q6;
import ht4.x0;
import hx4.k0;
import hx4.w0;
import java.util.HashMap;
import java.util.Map;
import nt0.g9;
import nt0.s9;
import nt0.w6;
import nt0.x7;
import org.json.JSONObject;
import r53.i3;
import rd5.t0;
import rg0.j1;
import rj1.z0;
import wq4.h75;
import wq4.i75;
import wq4.xx;
import wq4.yo5;
import wq4.yx;
import yt.u2;

@ym.c(exportInterface = hx4.g.class)
/* loaded from: classes7.dex */
public class a extends com.tencent.mm.ui.chatting.component.a implements hx4.g, d2, x0 {
    public final IListener K;
    public final IListener L;
    public boolean M;

    /* renamed from: e */
    public com.tencent.mm.app.plugin.exdevice.b f187065e;

    /* renamed from: f */
    public cu0.h f187066f;

    /* renamed from: g */
    public cu0.a0 f187067g;

    /* renamed from: h */
    public vj.o f187068h;

    /* renamed from: i */
    public vj.o f187069i;

    /* renamed from: q */
    public i8 f187074q;

    /* renamed from: w */
    public RelativeLayout f187080w;

    /* renamed from: x */
    public TextView f187081x;

    /* renamed from: z */
    public int f187083z;

    /* renamed from: m */
    public LiveBizSessionTipsBar f187070m = null;

    /* renamed from: n */
    public sj1.q f187071n = null;

    /* renamed from: o */
    public IListener f187072o = null;

    /* renamed from: p */
    public long f187073p = 0;

    /* renamed from: r */
    public boolean f187075r = false;

    /* renamed from: s */
    public boolean f187076s = false;

    /* renamed from: t */
    public boolean f187077t = false;

    /* renamed from: u */
    public boolean f187078u = false;

    /* renamed from: v */
    public long f187079v = -1;

    /* renamed from: y */
    public com.tencent.mm.ui.widget.dialog.g0 f187082y = null;
    public yo5 A = null;
    public boolean B = false;
    public View C = null;
    public final f0 D = new k(this);
    public final p4 E = new y(this);
    public boolean F = false;
    public final cu0.l G = new z(this);
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public final bu0.v f187064J = new b0(this);

    public a() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.K = new IListener<AppMsgRelatedInfoUpdateEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.biz.BizComponent$5
            {
                this.__eventId = -1315546616;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                m2.j("MicroMsg.ChattingUI.BizComponent", "AppMsgRelatedInfoUpdateEvent scene %d", Integer.valueOf(((AppMsgRelatedInfoUpdateEvent) iEvent).f51335g.f212455a));
                this.f187061d.f186947d.G();
                return false;
            }
        };
        this.L = new IListener<BizFansNeedCheckFansNotifyEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.biz.BizComponent$6
            {
                this.__eventId = -893235486;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BizFansNeedCheckFansNotifyEvent bizFansNeedCheckFansNotifyEvent = (BizFansNeedCheckFansNotifyEvent) iEvent;
                m2.j("MicroMsg.ChattingUI.BizComponent", "BizFansNeedCheckFansNotifyEvent talker %s", bizFansNeedCheckFansNotifyEvent.f51350g.f214193a);
                String str = bizFansNeedCheckFansNotifyEvent.f51350g.f214193a;
                a aVar = this.f187062d;
                if (!str.equals(aVar.f186947d.v())) {
                    return false;
                }
                aVar.j0();
                return false;
            }
        };
        this.M = false;
    }

    public void A0(String str, boolean z16) {
        this.f186947d.Y();
        if (!x8.D0(str, this.f186947d.v())) {
            v0();
            m2.j("MicroMsg.ChattingUI.BizComponent", "hideLiveBizSessionTipsBar not current user %s, %s", str, this.f186947d.v());
            return;
        }
        if (!z16) {
            v0();
            m2.j("MicroMsg.ChattingUI.BizComponent", "hideLiveBizSessionTipsBar not live now", null);
            return;
        }
        if (this.f187070m == null) {
            w3.d(this.f186947d.f315264l, R.id.p2q);
            LiveBizSessionTipsBar liveBizSessionTipsBar = (LiveBizSessionTipsBar) this.f186947d.c(R.id.i75);
            this.f187070m = liveBizSessionTipsBar;
            if (liveBizSessionTipsBar == null) {
                m2.s("MicroMsg.ChattingUI.BizComponent", "liveBizSessionTipsBar is null", null);
                return;
            }
        }
        this.f187070m.setChattingContext(this.f186947d);
        this.f187070m.setVisibility(0);
        y9 y9VarE = this.f186947d.e();
        if (y9VarE.G() != null) {
            y9VarE.G().G(0.0f);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        if (this.f186947d.s().u2() && this.f186947d.s().o2() && this.f186947d.s().u2() && this.f186947d.s().o2()) {
            x2.Ca().f17788d = this.f186947d.g().getIntent().getStringExtra("uinserve_search_click_id");
            u2 u2Var = (u2) n0.c(u2.class);
            String strV = this.f186947d.v();
            ((xt.o) u2Var).getClass();
            if (!bu0.z.f(strV)) {
                int intExtra = this.f186947d.f315264l.getIntExtra("specific_chat_from_scene", 0);
                if (this.A == null) {
                    this.A = new yo5();
                }
                this.A.f415380h = this.f186947d.f315264l.getIntExtra("Main_IndexInSessionList", 0);
                this.A.f415378f = this.f186947d.f315264l.getIntExtra("Main_UnreadCount", 0);
                i8 i8Var = this.f187074q;
                if (i8Var != null) {
                    this.A.f415379g = i8Var.getType();
                    yo5 yo5Var = this.A;
                    if (yo5Var.f415378f > 0) {
                        yo5Var.f415377e = ((int) (this.f187073p - this.f187074q.getCreateTime())) / 1000;
                    }
                }
                a1 a1VarCa = x2.Ca();
                String strV2 = this.f186947d.v();
                i8 i8Var2 = this.f187074q;
                yo5 yo5Var2 = this.A;
                a1VarCa.getClass();
                ((t0) t0.f344539d).g(new y0(a1VarCa, yo5Var2, strV2, i8Var2, intExtra));
            }
        }
        if (d3.a4(this.f186947d.v())) {
            ((t0) t0.f344539d).b(new n(this), "ReportEnterNotifyMessage");
        }
        if (w0()) {
            z0.fa().G0(this.f186947d.v());
            String strG0 = z0.ga().G0(this.f186947d.v());
            if (!(strG0.length() == 0)) {
                h75 h75Var = new h75();
                String strC = com.tencent.wechat.iam.biz.u.f203017b.c();
                kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
                h75Var.f400596d = strC;
                h75Var.f400597e = wk5.n0.W(strG0, "@bizfansmsg");
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                lVar.f66577d = 25841;
                lVar.f66576c = "/cgi-bin/mmbiz-bin/mp/readfansmsg";
                lVar.f66574a = h75Var;
                lVar.f66575b = new i75();
                ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), zj1.d.f445210a);
            }
            ChatFooter chatFooter = ((n8) ((k0) this.f186947d.f315255c.a(k0.class))).f187816e;
            xj1.a aVarX0 = z0.da().x0(this.f186947d.r());
            if (chatFooter != null) {
                ChatFooterPanel chatFooterPanel = chatFooter.getChatFooterPanel();
                if (chatFooterPanel != null) {
                    chatFooterPanel.setShowSearch(false);
                    chatFooterPanel.j();
                }
                if (aVarX0 == null || x8.K0(aVarX0.field_nickname)) {
                    return;
                }
                String strR = this.f186947d.r();
                Boolean bool = Boolean.TRUE;
                String str = aVarX0.field_nickname + ":";
                ViewGroup viewGroup = chatFooter.f179742q1;
                if (viewGroup == null || chatFooter.f179736p1 == null) {
                    return;
                }
                viewGroup.setVisibility(0);
                ViewGroup viewGroup2 = chatFooter.f179748r1;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                chatFooter.N0(strR, bool, str, bool);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        k0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        vj.o oVar;
        if (this.f187077t && (oVar = this.f187068h) != null && oVar.V0() && this.f187078u) {
            this.f186947d.p().post(new m(this));
        }
        this.B = false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.H = false;
        k0();
        RelativeLayout relativeLayout = this.f187080w;
        if (relativeLayout == null || relativeLayout.getVisibility() == 8) {
            return;
        }
        this.f187080w.setVisibility(8);
    }

    @Override // bu0.d2
    public void I1(int i16, n1 n1Var) {
        if (n1Var.getType() == 1357) {
            this.f186947d.b();
            if (i16 != 0) {
                co.a.makeText(a3.f181960a, this.f186947d.q().getString(R.string.i3y), 0).show();
            }
        }
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        com.tencent.mm.app.plugin.exdevice.b bVar;
        if (i16 == 12001 && (bVar = this.f187065e) != null) {
            nx4.c cVar = bVar.f51065a;
            if (cVar == null) {
                m2.e("MicroMsg.exdevice.ChattingUIExDeviceLogic", "context is null, maybe has been released", null);
                return;
            }
            if (i17 != -1) {
                if (i17 == 0) {
                    co.a.makeText(cVar.g(), R.string.c3z, 0).show();
                    return;
                }
                return;
            }
            co.a.makeText(cVar.g(), R.string.c40, 0).show();
            ExDeviceOpInChattingUIEvent exDeviceOpInChattingUIEvent = new ExDeviceOpInChattingUIEvent();
            q6 q6Var = exDeviceOpInChattingUIEvent.f51502g;
            q6Var.f213902a = 0;
            q6Var.f213903b = cVar.v();
            q6Var.f213904c = cVar.g();
            exDeviceOpInChattingUIEvent.e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x009c  */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.biz.a.a():void");
    }

    @Override // ym.d
    public boolean a0(int i16, KeyEvent keyEvent) throws Resources.NotFoundException {
        vj.o oVar;
        if (keyEvent.getKeyCode() == 82 && keyEvent.getAction() == 1 && ((oVar = this.f187068h) == null || oVar.K0(false) == null || this.f187068h.K0(false).c() == null || this.f187068h.K0(false).c().f383079b == null || this.f187068h.K0(false).c().f383079b.isEmpty())) {
            ((n8) ((k0) this.f186947d.f315255c.a(k0.class))).f187816e.t(null);
        }
        return false;
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        this.f186947d.v();
        if (this.F || !x8.C0(obj, this.f186947d.v())) {
            return;
        }
        if (this.f186947d.s() != null && this.f186947d.s().o2()) {
            bu0.x xVarKa = x2.Ka();
            xVarKa.f17969d.a(this.f187064J, Looper.getMainLooper());
        }
        z0();
    }

    public final void i0(boolean z16, String str) {
        if (z16) {
            cu0.y yVarMa = x2.ma();
            String str2 = this.f187066f.field_bizChatServId;
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            yVarMa.getClass();
            j1.n().f345592b.g(new o0(str, str2, iCurrentTimeMillis));
        }
    }

    public final void j0() {
        xx xxVar = new xx();
        String strC = com.tencent.wechat.iam.biz.u.f203017b.c();
        kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
        xxVar.f414706d = strC;
        if (this.f186947d.v().endsWith("@bizfansmsg")) {
            xxVar.f414707e = this.f186947d.v().substring(0, this.f186947d.v().length() - 11);
        } else {
            xxVar.f414707e = this.f186947d.v();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 25584;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mp/checkfansmsg";
        lVar.f66574a = xxVar;
        lVar.f66575b = new yx();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new com.tencent.mm.ipcinvoker.wx_extension.v() { // from class: com.tencent.mm.ui.chatting.component.biz.a$$a
            @Override // com.tencent.mm.ipcinvoker.wx_extension.v
            public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
                com.tencent.mm.protobuf.f fVar;
                a aVar = this.f187084a;
                aVar.getClass();
                if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null || !(fVar instanceof yx)) {
                    ((t0) t0.f344539d).B(new c0(aVar, false, ""));
                    return;
                }
                yx yxVar = (yx) fVar;
                if (x8.K0(yxVar.f415598e)) {
                    ((t0) t0.f344539d).B(new c0(aVar, false, ""));
                } else {
                    ((t0) t0.f344539d).B(new c0(aVar, true, yxVar.f415598e));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        IListener iListener;
        com.tencent.mm.app.plugin.exdevice.b bVar;
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String str;
        s9.J("bizflag", 1, false);
        this.K.dead();
        this.L.dead();
        boolean z16 = this.f187075r;
        if (z16) {
            i0(z16, this.f186947d.v());
            cu0.z zVarSa = x2.sa();
            cu0.h hVar = this.f187066f;
            zVarSa.getClass();
            String str2 = String.format("%s;%s;%d", hVar.field_brandUserName, hVar.field_bizChatServId, Long.valueOf(System.currentTimeMillis() / 1000));
            p90.j jVar = (p90.j) n0.c(p90.j.class);
            String str3 = hVar.field_brandUserName;
            ((o90.e) jVar).getClass();
            h1.N(str3, 8, "EnterpriseChatStatus", str2);
        }
        j1.i();
        ((u1) ((i3) j1.s(i3.class))).fa().e(this);
        int iCurrentTimeMillis = this.f187073p != 0 ? ((int) (System.currentTimeMillis() - this.f187073p)) / 1000 : 0;
        if (j1.a()) {
            if (this.f187075r) {
                cu0.m mVarYa = x2.ya();
                cu0.l lVar = this.G;
                ht4.t0 t0Var = mVarYa.f206064e;
                if (t0Var != null) {
                    t0Var.j(lVar);
                }
            }
            if (this.f186947d.s() != null && this.f186947d.s().o2()) {
                bu0.x xVarKa = x2.Ka();
                bu0.v vVar = this.f187064J;
                ht4.t0 t0Var2 = xVarKa.f17969d;
                if (t0Var2 != null) {
                    t0Var2.j(vVar);
                }
            }
            if (this.f186947d.s().u2() && this.f186947d.s().o2()) {
                u2 u2Var = (u2) n0.c(u2.class);
                String strV = this.f186947d.v();
                ((xt.o) u2Var).getClass();
                if (!bu0.z.f(strV)) {
                    vj.o oVar = this.f187068h;
                    if (oVar != null && oVar.V0()) {
                        if (this.A == null) {
                            this.A = new yo5();
                        }
                        yo5 yo5Var = this.A;
                        yo5Var.f415376d = iCurrentTimeMillis;
                        yo5Var.f415380h = this.f186947d.f315264l.getIntExtra("Main_IndexInSessionList", 0);
                        this.A.f415378f = this.f186947d.f315264l.getIntExtra("Main_UnreadCount", 0);
                        i8 i8Var = this.f187074q;
                        if (i8Var != null) {
                            this.A.f415379g = i8Var.getType();
                            yo5 yo5Var2 = this.A;
                            if (yo5Var2.f415378f > 0) {
                                yo5Var2.f415377e = ((int) (this.f187073p - this.f187074q.getCreateTime())) / 1000;
                            }
                        }
                    }
                    a1 a1VarCa = x2.Ca();
                    String strV2 = this.f186947d.v();
                    yo5 yo5Var3 = this.A;
                    a1VarCa.getClass();
                    ((t0) t0.f344539d).g(new bu0.z0(a1VarCa, yo5Var3, strV2));
                }
            }
        }
        if (com.tencent.mm.app.plugin.exdevice.b.a(this.f187068h) && this.f187065e != null) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "hardevice brand account, init event : %s, notify exit chattingui", u0());
            this.f187065e.b(2, this.f187068h);
            this.f186947d.f315264l.setMMSubTitle((String) null);
        }
        if (this.f186947d.s().u2() && this.f186947d.s().o2() && iCurrentTimeMillis != 0) {
            Intent intent = this.f186947d.g().getIntent();
            if (intent != null) {
                stringExtra = intent.getStringExtra("uinserve_search_id");
                String stringExtra4 = intent.getStringExtra("uinserve_search_click_id");
                stringExtra3 = intent.getStringExtra("uinserve_search_session_id");
                stringExtra2 = intent.getStringExtra("uinserve_search_time_token");
                str = stringExtra4;
            } else {
                stringExtra = "";
                stringExtra2 = "";
                stringExtra3 = stringExtra2;
                str = stringExtra3;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int intExtra = this.f186947d.f315264l.getIntExtra("specific_chat_from_scene", 0);
            int i16 = i1.f183472b;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10638, this.f186947d.v(), Integer.valueOf(iCurrentTimeMillis), Integer.valueOf(this.f186947d.f315264l.getIntExtra("biz_click_item_unread_count", 0)), Integer.valueOf(this.f186947d.f315264l.getIntExtra("biz_click_item_position", 0)), Integer.valueOf(intExtra), Integer.valueOf(i16), Long.valueOf(jCurrentTimeMillis), stringExtra3 + ":" + stringExtra + ":" + stringExtra2, str);
        }
        com.tencent.mm.app.plugin.exdevice.b bVar2 = this.f187065e;
        if (bVar2 != null) {
            ChattingUIExDeviceLogic$OpFromExDeviceEventListener chattingUIExDeviceLogic$OpFromExDeviceEventListener = bVar2.f51066b;
            if (chattingUIExDeviceLogic$OpFromExDeviceEventListener != null) {
                chattingUIExDeviceLogic$OpFromExDeviceEventListener.dead();
                bVar2.f51066b = null;
                Map map = bVar2.f51069e;
                if (map != null) {
                    ((HashMap) map).clear();
                }
            }
            bVar2.f51070f = false;
            ChattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener chattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener = bVar2.f51067c;
            if (chattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener != null) {
                chattingUIExDeviceLogic$ExDeviceChattingUIStateEventListener.dead();
                bVar = 0;
                bVar2.f51067c = null;
            } else {
                bVar = 0;
            }
            this.f187065e = bVar;
            iListener = bVar;
        } else {
            iListener = null;
        }
        this.f187073p = 0L;
        v0();
        IListener iListener2 = this.f187072o;
        if (iListener2 != null) {
            iListener2.dead();
            this.f187072o = iListener;
        }
        m2.j("MicroMsg.ChattingUI.BizComponent", "doDestroy %s", this.f186947d.v());
    }

    public boolean l0() {
        nx4.c cVar = this.f186947d;
        if (cVar == null || cVar.s() == null || !this.f186947d.s().q2() || gk1.n.f247871a.c().f397394m != 1) {
            return false;
        }
        v0 v0Var = v0.f17957a;
        com.tencent.wechat.mm.biz.b bVar = v0.f17960d;
        return (bVar == null || !bVar.f203057p || x8.K0(bVar.f203052h)) ? false : true;
    }

    public final void m0() {
        Intent intent = new Intent();
        intent.putExtra("Contact_User", this.f186947d.v());
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("KNeedScrollToTab", true);
        oq4.l.j(this.f186947d.g(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void n0() {
        Intent intent = new Intent();
        intent.putExtra("Contact_User", this.f186947d.v());
        intent.putExtra("key_start_biz_profile_setting_from_scene", 1);
        oq4.l.j(this.f186947d.g(), Scopes.PROFILE, ".ui.newbizinfo.NewBizInfoSettingUI", intent, null);
    }

    public long o0() {
        cu0.h hVar = this.f187066f;
        if (hVar == null) {
            return -1L;
        }
        return hVar.field_bizChatLocalId;
    }

    public vj.o p0() {
        if (!d3.G3(this.f186947d.v())) {
            return this.f187068h;
        }
        vj.o oVar = this.f187069i;
        if (oVar != null) {
            return oVar;
        }
        y0();
        return this.f187069i;
    }

    public String q0(String str) {
        vj.o oVar;
        vj.n nVarK0;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.contains("http://" + w9.a(R.string.fyt) + "/emoticonstore/")) {
            return null;
        }
        String strSubstring = str.substring(str.lastIndexOf("/") + 1);
        if (!this.f186947d.s().u2() || !this.f186947d.s().o2() || (oVar = this.f187068h) == null || (nVarK0 = oVar.K0(false)) == null) {
            return null;
        }
        JSONObject jSONObject = nVarK0.f383188a;
        if (jSONObject != null) {
            nVarK0.f383205r = jSONObject.optString("SupportEmoticonLinkPrefix");
        }
        if (TextUtils.isEmpty(nVarK0.f383205r)) {
            return null;
        }
        JSONObject jSONObject2 = nVarK0.f383188a;
        if (jSONObject2 != null) {
            nVarK0.f383205r = jSONObject2.optString("SupportEmoticonLinkPrefix");
        }
        if (strSubstring.contains(nVarK0.f383205r)) {
            return strSubstring;
        }
        return null;
    }

    public int r0() {
        nx4.c cVar;
        BaseChattingUIFragment baseChattingUIFragment;
        nx4.c cVar2 = this.f186947d;
        int intExtra = (cVar2 == null || cVar2.g() == null || this.f186947d.g().getIntent() == null) ? 0 : this.f186947d.g().getIntent().getIntExtra("specific_chat_from_scene", 0);
        return (intExtra != 0 || (cVar = this.f186947d) == null || (baseChattingUIFragment = cVar.f315264l) == null || baseChattingUIFragment.getArguments() == null) ? intExtra : this.f186947d.f315264l.getArguments().getInt("specific_chat_from_scene", 0);
    }

    public String s0() {
        v0 v0Var = v0.f17957a;
        com.tencent.wechat.mm.biz.b bVar = v0.f17960d;
        return (bVar == null || x8.K0(bVar.f203050f)) ? "" : bVar.f203050f;
    }

    public String u0() {
        if (!this.f187075r) {
            if (this.f186947d.s() == null) {
                return null;
            }
            return this.f186947d.s().S0();
        }
        if (this.f187076s) {
            cu0.h hVar = this.f187066f;
            if (hVar == null) {
                return null;
            }
            return hVar.field_chatName;
        }
        cu0.a0 a0Var = this.f187067g;
        if (a0Var == null) {
            return null;
        }
        return a0Var.field_userName;
    }

    public final void v0() {
        LiveBizSessionTipsBar liveBizSessionTipsBar = this.f187070m;
        if (liveBizSessionTipsBar == null || liveBizSessionTipsBar.getVisibility() != 0) {
            return;
        }
        m2.j("MicroMsg.ChattingUI.BizComponent", "hideLiveBizSessionTipsBar", null);
        this.f187070m.setVisibility(8);
        y9 y9VarE = this.f186947d.e();
        if (y9VarE.G() != null) {
            y9VarE.G().G(1.0f);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() throws Resources.NotFoundException {
        View view;
        vj.o oVar;
        vj.n nVarK0;
        this.I = true;
        s9.J("bizflag", 1, ((ud) ((w0) this.f186947d.f315255c.a(w0.class))).f188202h);
        com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
        if (((Boolean) ((oh5.n) com.tencent.mm.pluginsdk.model.z.f179191j).getValue()).booleanValue()) {
            LiveBizSessionTipsBar liveBizSessionTipsBar = this.f187070m;
            if (liveBizSessionTipsBar != null && liveBizSessionTipsBar.getVisibility() == 0) {
                if (com.tencent.mm.pluginsdk.model.z.f179197p && com.tencent.mm.pluginsdk.model.z.f179198q != 2) {
                    zVar.s(9L);
                    zVar.a(com.tencent.mm.pluginsdk.model.z.f179186e, true, 5, com.tencent.mm.pluginsdk.model.s.f179144d);
                }
                com.tencent.mm.pluginsdk.model.z.f179197p = false;
            }
            String strV = this.f186947d.v();
            if (x8.K0(strV)) {
                m2.j("MicroMsg.ChattingUI.BizComponent", "startCheck fail bizUserName is null", null);
            } else if (this.f186947d.s().o2()) {
                if (this.f187071n == null) {
                    ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
                    this.f187071n = new com.tencent.mm.pluginsdk.model.f(4);
                }
                ((com.tencent.mm.pluginsdk.model.f) this.f187071n).a(strV);
            }
        }
        vj.o oVar2 = this.f187068h;
        if (oVar2 == null || com.tencent.mm.app.plugin.exdevice.b.a(oVar2)) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "hardevice brand account, onresume: %s, notify switch view enter chattingui", u0());
            com.tencent.mm.app.plugin.exdevice.b bVar = this.f187065e;
            if (bVar != null) {
                bVar.b(1, this.f187068h);
            }
        }
        vj.o oVar3 = this.f187068h;
        if ((oVar3 == null || (nVarK0 = oVar3.K0(false)) == null || !nVarK0.m()) ? false : true) {
            j1.e().j(new d0(this));
        }
        if (this.f186947d.s().u2() && this.f186947d.s().o2() && (oVar = this.f187068h) != null) {
            vj.n nVarK02 = oVar.K0(false);
            if (nVarK02 != null && nVarK02.n()) {
                if (this.f187068h.field_hadAlert == 0) {
                    String string = this.f186947d.g().getResources().getString(R.string.b1b, this.f186947d.s().l2());
                    String string2 = this.f186947d.g().getResources().getString(R.string.b1c);
                    StringBuffer stringBuffer = new StringBuffer("<sysmsg type=\"reportbizlocation\"><reportbizlocation><text><![CDATA[");
                    stringBuffer.append(string);
                    stringBuffer.append("]]></text><link><scene>reportbizlocation</scene><text><![CDATA[");
                    stringBuffer.append(string2);
                    stringBuffer.append("]]></text></link></reportbizlocation></sysmsg>");
                    i8 i8Var = new i8();
                    i8Var.G1(this.f186947d.v());
                    i8Var.p1(2);
                    i8Var.setType(10002);
                    i8Var.h1(g9.p());
                    i8Var.g1(stringBuffer.toString());
                    g9.x(i8Var);
                    this.f187068h.field_hadAlert = 1;
                    x2.Ka().update(this.f187068h, new String[0]);
                } else {
                    x2.Ca().f(this.f186947d.v());
                }
            }
            if (this.f187068h.Z0() && (!this.f186947d.s().o2() || !bu0.d.a())) {
                ((w6) x7.a()).f(this.f186947d.s().h1(), "");
                ((com.tencent.mm.feature.avatar.w) ((rt.c0) n0.c(rt.c0.class))).Ia(this.f186947d.s().h1());
            }
            vj.o oVar4 = this.f187068h;
            if (oVar4.field_status == 1) {
                oVar4.field_status = 0;
                x2.Ka().replace(this.f187068h);
            }
        } else if (!this.f186947d.f315264l.getBooleanExtra("key_has_add_contact", false).booleanValue() && !this.f186947d.s().u2() && this.f186947d.s().o2()) {
            x3.h(new e0(this));
        }
        if (w0() && ((l2) ((hx4.f) this.f186947d.f315255c.a(hx4.f.class))).j0() && (view = this.C) != null) {
            view.setBackgroundResource(R.drawable.md);
        }
        j1.e().k(new e(this), 500L);
    }

    public boolean w0() {
        return d3.D3(this.f186947d.v());
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        this.I = false;
        if (this.f186947d.s().u2() && this.f186947d.s().o2() && this.f187068h != null) {
            x2.Ca().g();
            com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f187082y;
            if (g0Var != null) {
                g0Var.dismiss();
            }
        }
        ow0.a aVar = ow0.g.f322721d;
        m2.j("MicroMsg.BaseSubscribeMsgService", "clearNotifyCallback", null);
        ow0.g.f322722e.clear();
        sj1.q qVar = this.f187071n;
        if (qVar != null) {
            ((com.tencent.mm.pluginsdk.model.f) qVar).b();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f187073p = System.currentTimeMillis();
        com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class));
        this.f187074q = kVar.getCount() > 0 ? kVar.getItem(kVar.getCount() - 1) : null;
        this.f186947d.v();
        boolean z16 = this.f187075r;
        if (z16) {
            j1.e().k(new l(this, z16, this.f187066f, this.f186947d.s(), this.f186947d.v(), this.f187076s), 500L);
        }
        j1.i();
        ((u1) ((i3) j1.s(i3.class))).fa().a(this);
        z0();
        this.K.alive();
        this.L.alive();
        this.f187079v = this.f186947d.f315264l.getLongExtra("key_biz_chat_id", -1L);
        if (com.tencent.mm.app.plugin.exdevice.b.a(this.f187068h) && this.f187065e == null) {
            m2.j("MicroMsg.ChattingUI.BizComponent", "hardevice brand account, init event : %s", u0());
            this.f187065e = new com.tencent.mm.app.plugin.exdevice.b(this.f186947d);
        }
        if (this.f186947d.s().o2()) {
            uv0.h.f376216g = 2;
        }
        if (this.f187075r) {
            x2.ya().f206064e.a(this.G, Looper.getMainLooper());
        }
        if (this.f186947d.s() != null && this.f186947d.s().o2()) {
            x2.Ka().f17969d.a(this.f187064J, Looper.getMainLooper());
        }
        if (w0()) {
            j0();
        }
    }

    public final void y0() {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject = null;
        if (!d3.G3(this.f186947d.v())) {
            this.f187069i = null;
            return;
        }
        g1 g1Var = (g1) n0.c(g1.class);
        String strV = this.f186947d.v();
        bw.j jVar = (bw.j) g1Var;
        jVar.getClass();
        String strMa = jVar.ma("IntelligenceExternalInfo");
        if (strMa == null || (jSONObjectOptJSONObject = new JSONObject(strMa).optJSONObject(strV)) == null) {
            String str = (String) jVar.sa().f216537e.a(strV);
            if (str != null) {
                jSONObject = new JSONObject(str);
            }
        } else {
            jSONObject = jSONObjectOptJSONObject;
        }
        vj.o oVar = new vj.o();
        oVar.field_username = this.f186947d.v();
        oVar.field_extInfo = jSONObject != null ? jSONObject.toString() : "{}";
        this.f187069i = oVar;
    }

    public final void z0() {
        this.F = false;
        if (this.f186947d.s() == null || !this.f186947d.s().o2()) {
            return;
        }
        this.F = true;
        x2.da().c(this.f186947d.s().h1(), null);
    }
}
