package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.autogen.events.TranslateMessageEvent;
import com.tencent.mm.autogen.events.TranslateMessageQueryStatusEvent;
import com.tencent.mm.feature.setting.api.SettingsTranslateLanguageRequest;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.chatting.viewitems.kq;
import dl.ez;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import wq4.pc6;

@ym.c(exportInterface = hx4.z1.class)
/* loaded from: classes7.dex */
public class cj extends a implements hx4.z1 {

    /* renamed from: u */
    public static final HashMap f187201u = new HashMap();

    /* renamed from: v */
    public static final HashMap f187202v = new HashMap();

    /* renamed from: i */
    public boolean f187207i;

    /* renamed from: m */
    public int f187208m;

    /* renamed from: p */
    public final IListener f187211p;

    /* renamed from: q */
    public final IListener f187212q;

    /* renamed from: r */
    public final Pattern f187213r;

    /* renamed from: s */
    public final Pattern f187214s;

    /* renamed from: t */
    public int f187215t;

    /* renamed from: e */
    public final com.tencent.mm.sdk.platformtools.m6 f187203e = new com.tencent.mm.sdk.platformtools.m6(5, "msg-translate-update-worker", 1);

    /* renamed from: f */
    public final HashMap f187204f = new HashMap();

    /* renamed from: g */
    public int f187205g = -1;

    /* renamed from: h */
    public boolean f187206h = false;

    /* renamed from: n */
    public SettingsTranslateLanguageRequest f187209n = null;

    /* renamed from: o */
    public String f187210o = "";

    public cj() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f187211p = new TranslateComponent$2(this, b0Var);
        this.f187212q = new IListener<ChangeTranslateLanguageEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.component.TranslateComponent$3
            {
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int iD1;
                com.tencent.mm.storage.i8 i8VarCh;
                ChangeTranslateLanguageEvent changeTranslateLanguageEvent = (ChangeTranslateLanguageEvent) iEvent;
                cj cjVar = this.f186938d;
                SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = cjVar.f187209n;
                String str = settingsTranslateLanguageRequest == null ? null : settingsTranslateLanguageRequest.f63859e;
                if (settingsTranslateLanguageRequest == null) {
                    iD1 = -1;
                } else {
                    Map map = settingsTranslateLanguageRequest.f63860f;
                    iD1 = com.tencent.mm.sdk.platformtools.x8.D1(map == null ? null : (String) map.get("TranslateComponent.SettingsRequestExtKey.MsgPosition"), 0);
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingUI.TranslateComponent", "changeTransLangListener, eventSessionId: " + changeTranslateLanguageEvent.f51382g.f212272a + ", requestMsgId: " + str + ", requestMsgPosition: " + iD1, null);
                if (str != null && TextUtils.equals(str, changeTranslateLanguageEvent.f51382g.f212272a) && (i8VarCh = sn0.g0.ch(cjVar.f187210o, com.tencent.mm.sdk.platformtools.x8.E1(str))) != null) {
                    cjVar.f187209n = null;
                    cjVar.f187210o = "";
                    cjVar.u0(i8VarCh, iD1);
                }
                return false;
            }
        };
        this.f187213r = Pattern.compile("[a-zA-z]");
        this.f187214s = Pattern.compile("[\u4e00-\u9fa5]");
        this.f187215t = -1;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f187211p.dead();
        this.f187212q.dead();
        gn.d dVar = gn.d.f254624a;
        gn.d.f254629f = gn.c.f254623d;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        this.f187211p.dead();
        this.f187212q.dead();
        gn.d dVar = gn.d.f254624a;
        gn.d.f254629f = gn.c.f254623d;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f187204f.clear();
        this.f187211p.alive();
        this.f187212q.alive();
        gn.d.f254629f = new di5.l() { // from class: com.tencent.mm.ui.chatting.component.cj$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) obj;
                cj cjVar = this.f187216d;
                int iM0 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cjVar.f186947d.f315255c.a(hx4.w.class))).M0(i8Var);
                if (i8Var.e2()) {
                    return null;
                }
                cjVar.k0(i8Var, iM0, false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.TranslateComponent", "registerListener autoTransFlag MsgId: %s", Long.valueOf(i8Var.getMsgId()));
                cj.f187201u.put(Long.valueOf(i8Var.getMsgId()), Boolean.TRUE);
                return null;
            }
        };
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        if (i16 < this.f187215t) {
            this.f187206h = false;
        }
        this.f187215t = i16;
    }

    public void i0(long j16, kq kqVar) {
        this.f187204f.put(Long.valueOf(j16), kqVar);
    }

    public boolean j0(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        tw4.u7.m(this.f186947d.g(), this.f186947d.g().getResources().getString(R.string.b6d));
        pc6 pc6Var = new pc6();
        pc6Var.f407287d = o0(m0(i8Var));
        pc6Var.f407288e = o0(i8Var.c1());
        pc6Var.f407289f = com.tencent.mm.sdk.platformtools.k2.f(this.f186947d.g());
        pc6Var.b().j().s(new hj(this));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k0(com.tencent.mm.storage.i8 r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.cj.k0(com.tencent.mm.storage.i8, int, boolean):void");
    }

    public String l0(com.tencent.mm.storage.i8 i8Var, boolean z16) {
        if (z16) {
            String strC1 = i8Var.c1();
            return (this.f186947d.A() && strC1 != null && i8Var.J0() == 0) ? nt0.g9.u(strC1) : strC1;
        }
        String strJ = i8Var.j();
        return (this.f186947d.A() && strJ != null && i8Var.J0() == 0) ? nt0.g9.u(strJ) : strJ;
    }

    public final String m0(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.n2()) {
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            if (qVarU != null) {
                return qVarU.f347423f;
            }
            return null;
        }
        if (!i8Var.e3()) {
            return i8Var.j();
        }
        com.tencent.mm.storage.ea eaVarX0 = dw0.r0.da().x0(i8Var.I0());
        if (eaVarX0 != null) {
            return eaVarX0.field_content;
        }
        return null;
    }

    public boolean n0(MenuItem menuItem, com.tencent.mm.storage.i8 i8Var) {
        int i16;
        int itemId = menuItem.getItemId();
        int groupId = menuItem.getGroupId();
        long msgId = i8Var.getMsgId();
        if (itemId != 124 && itemId != 125 && itemId != 163) {
            if (itemId != 164) {
                return false;
            }
            i90.c1 c1Var = i8Var.J2() ? i8Var.e2() ? i90.c1.CHAT_MSG_SOLITAIRE_TRANSLATE_RESULT : i90.c1.CHAT_MSG_SOLITAIRE : i8Var.T2() ? i8Var.e2() ? i90.c1.CHAT_MSG_QUOTE_TRANSLATE_RESULT : i90.c1.CHAT_MSG_QUOTE : i8Var.e2() ? i90.c1.CHAT_MSG_DEFAULT_TRANSLATE_RESULT : i90.c1.CHAT_MSG_DEFAULT;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.TranslateComponent", "longclick to change translate language, messageType: " + i8Var.getType() + ", msgId: " + msgId + ", msgPosition: " + groupId + ", entrance: " + c1Var, null);
            SettingsTranslateLanguageRequest settingsTranslateLanguageRequest = new SettingsTranslateLanguageRequest();
            settingsTranslateLanguageRequest.f63858d = c1Var;
            settingsTranslateLanguageRequest.f63859e = String.valueOf(msgId);
            settingsTranslateLanguageRequest.b("TranslateComponent.SettingsRequestExtKey.MsgPosition", String.valueOf(groupId));
            this.f187209n = settingsTranslateLanguageRequest.clone();
            this.f187210o = i8Var.V0();
            ((h90.h1) ((i90.x0) bv4.n0.c(i90.x0.class))).Ka(this.f186947d.g(), settingsTranslateLanguageRequest);
            return true;
        }
        i8Var.e2();
        bj.f187135q = msgId;
        HashMap map = f187202v;
        Long lValueOf = Long.valueOf(msgId);
        Boolean bool = Boolean.TRUE;
        map.put(lValueOf, bool);
        HashMap map2 = f187201u;
        Long lValueOf2 = Long.valueOf(msgId);
        Boolean bool2 = Boolean.FALSE;
        map2.put(lValueOf2, bool2);
        com.tencent.mm.sdk.platformtools.i9 i9Var = com.tencent.mm.sdk.platformtools.i9.ContextTranslate;
        if (itemId != 124 || ((Boolean) nt0.n8.b().q().l(327712, bool2)).booleanValue()) {
            if (itemId != 125 || ((Boolean) nt0.n8.b().q().l(327713, bool2)).booleanValue()) {
                i16 = 0;
            } else {
                if (!i9Var.k(this.f186947d.g(), null)) {
                    return true;
                }
                nt0.n8.b().q().w(327713, bool);
                i16 = R.string.b5j;
            }
        } else {
            if (!i9Var.k(this.f186947d.g(), null)) {
                return true;
            }
            nt0.n8.b().q().w(327712, bool);
            i16 = R.string.b6l;
        }
        if (i16 != 0) {
            Activity context = this.f186947d.f315264l.getContext();
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198335s = this.f186947d.q().getString(i16);
            aVar.f198315a = this.f186947d.q().getString(R.string.b6m);
            aVar.f198338v = c05.b.a(context).getString(R.string.fz1);
            aVar.E = new gj(this, msgId, i8Var, groupId, itemId);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
        } else {
            this.f187206h = true;
            this.f187207i = false;
            this.f187208m = 0;
            gn.d.f254624a.b(itemId == 163, msgId);
            k0(i8Var, groupId, itemId == 125);
        }
        return true;
    }

    public final String o0(String str) {
        int iT;
        return (!this.f186947d.B() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187075r || (iT = nt0.g9.t(str)) == -1) ? str : str.substring(iT + 1).trim();
    }

    public kq p0(com.tencent.mm.storage.i8 i8Var) {
        kq kqVar = (kq) this.f187204f.get(Long.valueOf(i8Var.getMsgId()));
        if (kqVar != null) {
            return kqVar;
        }
        boolean zL2 = i8Var.l2();
        kq kqVar2 = kq.NoTransform;
        if (!zL2) {
            TranslateMessageQueryStatusEvent translateMessageQueryStatusEvent = new TranslateMessageQueryStatusEvent();
            translateMessageQueryStatusEvent.f52242g.f212875a = "" + i8Var.getMsgId();
            translateMessageQueryStatusEvent.e();
            if (translateMessageQueryStatusEvent.f52243h.f212973a) {
                kq kqVar3 = kq.Transforming;
                i0(i8Var.getMsgId(), kqVar3);
                return kqVar3;
            }
        } else if (i8Var.e2()) {
            return kq.Transformed;
        }
        return kqVar2;
    }

    public final int q0(int i16) {
        hx4.w wVar = (hx4.w) this.f186947d.f315255c.a(hx4.w.class);
        int i17 = 0;
        while (i17 <= 20) {
            if (!s0(((com.tencent.mm.ui.chatting.adapter.k) wVar).getItem(i16 + i17 + 1))) {
                break;
            }
            i17++;
        }
        return i17;
    }

    public final void r0(int i16, int i17, int i18) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19168, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i16 + i18));
    }

    public final boolean s0(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return false;
        }
        if ((!i8Var.a3() && !i8Var.T2()) || i8Var.l2() || i8Var.J0() != 0) {
            return false;
        }
        String strJ = i8Var.j();
        int iIndexOf = strJ.indexOf(58);
        if (iIndexOf != -1) {
            strJ = strJ.substring(iIndexOf + 1);
        }
        return com.tencent.mm.sdk.platformtools.k2.j() ? this.f187213r.matcher(strJ).find() : this.f187214s.matcher(strJ).find();
    }

    public final void u0(com.tencent.mm.storage.i8 i8Var, int i16) {
        kq kqVarP0 = p0(i8Var);
        kq kqVar = kq.Transforming;
        if (kqVarP0 == kqVar) {
            return;
        }
        boolean zN2 = i8Var.n2();
        TranslateMessageEvent translateMessageEvent = new TranslateMessageEvent();
        ez ezVar = translateMessageEvent.f52241g;
        ezVar.getClass();
        ezVar.f212757c = "" + i8Var.getMsgId();
        ezVar.f212755a = m0(i8Var);
        ezVar.f212756b = com.tencent.mm.sdk.platformtools.k2.c(this.f186947d.g());
        if (!this.f186947d.B() || i8Var.J0() == 1 || zN2) {
            ezVar.f212758d = 0;
        } else {
            ezVar.f212758d = 1;
        }
        ezVar.f212759e = this.f186947d.v();
        translateMessageEvent.e();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.TranslateComponent", "showTranslateFromRequest, msgId: " + i8Var.getMsgId() + ", targetIso: " + ezVar.f212756b, null);
        i0(i8Var.getMsgId(), kqVar);
        this.f187205g = i16;
        this.f186947d.G();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        this.f187209n = null;
        this.f187210o = "";
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        this.f187207i = true;
        int i16 = this.f187205g;
        if (i16 >= 0) {
            r0(this.f187208m, 1, q0(i16));
        }
    }
}
