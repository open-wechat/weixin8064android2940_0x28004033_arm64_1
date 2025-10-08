package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.text.SpannableString;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.NewVoiceTransTipsReportStruct;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class fr extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191061s;

    /* renamed from: t, reason: collision with root package name */
    public View.OnClickListener f191062t;

    public static boolean Z(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, gt gtVar, MsgQuoteItem msgQuoteItem) {
        RelativeLayout relativeLayout;
        if (i8Var.S0() == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onItemClick msg(%s) fail", Long.valueOf(i8Var.getMsgId()));
            return true;
        }
        if (!or.m(i8Var)) {
            com.tencent.mm.ui.chatting.component.vk vkVar = (com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class));
            vkVar.f188259i = i8Var.getMsgId();
            vkVar.f188260m = new WeakReference(view);
            if (((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).m0(i8Var.getMsgId())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onItemClick: voice msg show download animation", null);
                return true;
            }
            ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).f188261n.put(Long.valueOf(i8Var.getMsgId()), Boolean.TRUE);
            dw0.r0.fa().e();
            ((rd5.t0) rd5.t0.f344539d).B(new er(cVar));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onItemClick voice msg(%s) no finish download!", Long.valueOf(i8Var.getMsgId()));
            return true;
        }
        if (gtVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onItemClick tag(%s) is null", Long.valueOf(i8Var.getMsgId()));
            return true;
        }
        com.tencent.mm.ui.chatting.component.vk vkVar2 = (com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class));
        if (vkVar2.f188268u == i8Var.getMsgId()) {
            vkVar2.f188264q.set(true);
            View viewJ0 = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) vkVar2.f186947d.f315255c.a(hx4.w.class))).J0(vkVar2.f188268u);
            if (viewJ0 != null && (relativeLayout = (RelativeLayout) viewJ0.findViewById(R.id.blv)) != null) {
                vkVar2.f188268u = -1L;
                relativeLayout.setVisibility(8);
            }
        }
        ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).f188259i = 0L;
        ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).aa(gtVar.f180291a);
        or.g(cVar, gtVar, msgQuoteItem);
        ((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) cVar.f315255c.a(hx4.y1.class))).w0(2);
        ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) cVar.f315255c.a(hx4.z1.class))).f187207i = true;
        a0.O(cVar, i8Var, 0);
        ((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) cVar.f315255c.a(hx4.y1.class))).getClass();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(r8.o0(i8Var.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var)))) {
            a0(4, i8Var.getMsgId());
        }
        return true;
    }

    public static void a0(int i16, long j16) {
        NewVoiceTransTipsReportStruct newVoiceTransTipsReportStruct = new NewVoiceTransTipsReportStruct();
        newVoiceTransTipsReportStruct.f56808d = i16;
        newVoiceTransTipsReportStruct.f56809e = newVoiceTransTipsReportStruct.b("VoiceID", j16 + "", true);
        newVoiceTransTipsReportStruct.n();
        newVoiceTransTipsReportStruct.k();
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44628vv);
        nr nrVar = new nr();
        nrVar.b(ziVar, true, false);
        ziVar.setTag(nrVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c2  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean K(android.view.MenuItem r14, nx4.c r15, com.tencent.mm.storage.i8 r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.fr.K(android.view.MenuItem, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 localMsg) {
        Class cls;
        int i16;
        int i17;
        boolean z16;
        int i18;
        boolean z17;
        nx4.c cVar = this.f191061s;
        if (cVar != null) {
            String strV = cVar.v();
            wy4.r rVar = wy4.r.f418213a;
            kotlin.jvm.internal.o.g(localMsg, "localMsg");
            wy4.r.f418213a.b("chat_voice_msg_menu_hover", "view_exp", localMsg, strV);
        }
        if (nt0.n8.b().F()) {
            iq iqVar = (iq) view.getTag();
            int iC = iqVar.c();
            int i19 = iqVar.R;
            if (i19 == 1) {
                if ((new dw0.u0(localMsg.j()).f216729b != 0 || localMsg.J0() != 0) && (localMsg.S0() != 1 || localMsg.J0() != 1)) {
                    Boolean bool = (Boolean) nt0.n8.b().q().l(26, null);
                    if (bool == null) {
                        bool = Boolean.FALSE;
                    }
                    if (bool.booleanValue()) {
                        String string = view.getContext().getString(R.string.az7);
                        i17 = 2;
                        cls = hx4.y1.class;
                        i16 = R.string.hjg;
                        g4Var.c(iC, 120, 0, string, R.raw.icons_filled_volume_up);
                    } else {
                        cls = hx4.y1.class;
                        i16 = R.string.hjg;
                        i17 = 2;
                        g4Var.c(iC, 119, 0, view.getContext().getString(R.string.az6), R.raw.icons_filled_ear);
                    }
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(localMsg.V0(), true);
                    boolean z18 = (com.tencent.mm.storage.d3.q4(localMsg.V0()) || nt0.b2.B(localMsg.V0()) || d3VarN == null || d3VarN.o2()) ? false : true;
                    oq4.l.g("favorite");
                    g4Var.c(iC, 116, 0, view.getContext().getString(i16), R.raw.icons_filled_favorites);
                    boolean z19 = or.f192019b;
                    if (z19) {
                        g4Var.c(iC, 165, 0, view.getContext().getString(R.string.n6r), R.raw.icons_outlined_voice_back_play);
                    }
                    if (z18) {
                        if ((bu0.x2.Ka().X1(i17) > 0) && !this.f191061s.D()) {
                            g4Var.add(iC, 114, 0, view.getContext().getString(R.string.b3l));
                        }
                    }
                    hx4.y1 y1Var = (hx4.y1) this.f191061s.f315255c.a(cls);
                    if (!localMsg.d2()) {
                        if (((com.tencent.mm.ui.chatting.component.bj) y1Var).m0(localMsg.getMsgId())) {
                            z16 = false;
                            i18 = -1;
                        }
                        z16 = false;
                    } else if (z19) {
                        nx4.c cVar2 = this.f191061s;
                        if (cVar2 != null) {
                            String strV2 = cVar2.v();
                            wy4.r rVar2 = wy4.r.f418213a;
                            wy4.r.f418213a.b("hover_win_cancel_convert_text", "view_exp", localMsg, strV2);
                        }
                        z16 = true;
                        i18 = R.string.n6s;
                    } else {
                        i18 = !com.tencent.mm.sdk.platformtools.x8.K0(((com.tencent.mm.ui.chatting.component.bj) y1Var).o0(localMsg.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(localMsg))) ? -1 : R.string.b4b;
                        z16 = false;
                    }
                    if (!nt0.b2.E(localMsg.V0()) || (!(com.tencent.mm.sdk.platformtools.k2.j() || com.tencent.mm.sdk.platformtools.k2.d().equals("en")) || i18 == -1)) {
                        z17 = false;
                    } else {
                        g4Var.c(iC, 121, 0, view.getContext().getString(i18), z16 ? R.raw.icons_filled_transfer_text_off : R.raw.icons_filled_transfer_text);
                        z17 = true;
                    }
                    if (!this.f191061s.D()) {
                        g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3r), R.raw.icons_filled_delete);
                    }
                    if (!z17 && ((com.tencent.mm.sdk.platformtools.k2.j() || com.tencent.mm.sdk.platformtools.k2.d().equals("en")) && i18 != -1)) {
                        g4Var.c(iC, 121, 0, view.getContext().getString(i18), z16 ? R.raw.icons_filled_transfer_text_off : R.raw.icons_filled_transfer_text);
                    }
                }
                return true;
            }
            if (i19 == 2 || i19 == 3) {
                if (i19 == 3) {
                    iC = -1;
                }
                com.tencent.mm.ui.chatting.component.bj bjVar = (com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) this.f191061s.f315255c.a(hx4.y1.class));
                if (bjVar.p0(localMsg.getMsgId()) == kq.Transforming) {
                    g4Var.add(iC, 121, 0, R.string.f46846b45);
                    return false;
                }
                String strO0 = bjVar.o0(localMsg.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(localMsg));
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strO0)) {
                    g4Var.c(iC, 141, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
                    int i26 = iC;
                    g4Var.c(i26, TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
                    oq4.l.g("favorite");
                    g4Var.c(i26, TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
                }
                if (iqVar.R == 2) {
                    if (com.tencent.mm.app.plugin.k.a() && com.tencent.mm.plugin.record.ui.k2.b(strO0)) {
                        if (localMsg.l2() && localMsg.e2()) {
                            g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                        } else {
                            g4Var.c(iC, 124, 0, view.getContext().getString(R.string.b4a), R.raw.icons_filled_translate);
                        }
                    }
                    g4Var.c(iC, 121, 0, view.getContext().getString(R.string.n6s), R.raw.icons_filled_transfer_text_off);
                } else {
                    g4Var.c(iC, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                    g4Var.c(iC, 164, 0, view.getContext().getString(R.string.lsg), R.raw.language_transfer_filled);
                    g4Var.c(iC, 152, 0, view.getContext().getString(R.string.b3s), R.raw.icons_filled_feedback_error);
                }
                g4Var.c(iC, 137, 0, view.getContext().getString(R.string.f46845b44), R.raw.icons_filled_search_logo);
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        Z(view, cVar, i8Var, (gt) view.getTag(), null);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean Y(nx4.c cVar) {
        return cVar.B();
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.S0() == 5) {
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(i8Var.V0(), i8Var.getMsgId());
            i8VarCh.t1(i8VarCh.F | 8192);
            dw0.u0 u0Var = new dw0.u0(i8VarCh.j());
            u0Var.f216730c = false;
            i8VarCh.g1(u0Var.c());
            i8VarCh.C1(3);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8VarCh, true);
            dw0.w0 w0VarX0 = dw0.r0.ga().x0(i8Var.P0());
            if (w0VarX0.f216740h == 0) {
                w0VarX0.f216741i = 5;
            } else {
                w0VarX0.f216741i = 6;
            }
            w0VarX0.f216743k = System.currentTimeMillis() / 1000;
            w0VarX0.f216754v = 1;
            w0VarX0.f216733a = 1048896;
            dw0.x0.w(w0VarX0);
            ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).f188261n.put(Long.valueOf(i8Var.getMsgId()), Boolean.TRUE);
            dw0.r0.fa().e();
            ((rd5.t0) rd5.t0.f344539d).B(new dr(this, cVar));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onStateBtnClick voice msg(%s) re-download!", Long.valueOf(i8Var.getMsgId()));
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return kr.a(i8Var, context, pVar);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        kq kqVar;
        String str2;
        String strO0;
        kq kqVarP0;
        String str3;
        com.tencent.mm.ui.chatting.manager.i iVar;
        int i16;
        this.f191061s = cVar;
        nr nrVar = (nr) g0Var;
        nrVar.f191917e.setFromVoice(true);
        nrVar.f191917e.setFromGroup(cVar.B());
        com.tencent.mm.ui.chatting.manager.i iVar2 = cVar.f315255c;
        hx4.w wVar = (hx4.w) iVar2.a(hx4.w.class);
        nr.e(this, nrVar, i8Var, nrVar, cVar, true, E(wVar, i8Var.getMsgId()), q(cVar), this);
        kq kqVar2 = kq.NoTransform;
        hx4.y1 y1Var = (hx4.y1) iVar2.a(hx4.y1.class);
        com.tencent.mm.sdk.platformtools.r4 r4Var = or.f192018a;
        if (i8Var.d2()) {
            strO0 = ((com.tencent.mm.ui.chatting.component.bj) y1Var).o0(i8Var.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var));
            if (com.tencent.mm.sdk.platformtools.x8.K0(strO0)) {
                str2 = strO0;
                kqVar = kqVar2;
            } else {
                kqVarP0 = kq.Transformed;
                str2 = strO0;
                kqVar = kqVarP0;
            }
        } else {
            com.tencent.mm.ui.chatting.component.bj bjVar = (com.tencent.mm.ui.chatting.component.bj) y1Var;
            if (bjVar.m0(i8Var.getMsgId())) {
                strO0 = bjVar.o0(i8Var.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var));
                kqVarP0 = bjVar.p0(i8Var.getMsgId());
                str2 = strO0;
                kqVar = kqVarP0;
            } else {
                kqVar = kqVar2;
                str2 = null;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) && kqVar == kqVar2) {
            ChattingItemTranslate chattingItemTranslate = nrVar.f191920h;
            if (chattingItemTranslate != null) {
                chattingItemTranslate.setVisibility(8);
                ChattingItemTranslate chattingItemTranslate2 = nrVar.f191921i;
                if (chattingItemTranslate2 != null) {
                    chattingItemTranslate2.setVisibility(8);
                }
            }
            i16 = 8;
            iVar = iVar2;
            str3 = null;
        } else {
            if (nrVar.f191920h == null) {
                ChattingItemTranslate chattingItemTranslate3 = (ChattingItemTranslate) nrVar.f191919g.inflate();
                nrVar.f191920h = chattingItemTranslate3;
                chattingItemTranslate3.setMinimumWidth(nrVar.f191914b - is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 5));
                nrVar.f191920h.c();
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = nrVar.f191930r.getContext();
            int textSize = (int) nrVar.f191920h.getContentView().getTextSize();
            String strA = nt0.k2.a("" + i8Var.P0());
            nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
            i2VarC.i("prePublishId", "msg_" + i8Var.P0());
            i2VarC.i("preUsername", w(this.f191061s, i8Var));
            i2VarC.i("preChatName", v(this.f191061s, i8Var));
            SpannableString spannableStringLb = ((w90.e) xVar).lb(context, str2, textSize, 1, null, strA);
            ChattingItemTranslate chattingItemTranslate4 = nrVar.f191920h;
            long msgId = i8Var.getMsgId();
            ((com.tencent.mm.ui.chatting.component.bj) y1Var).getClass();
            ArrayList arrayList = com.tencent.mm.ui.chatting.component.bj.f187140v;
            String str4 = str2;
            str3 = null;
            chattingItemTranslate4.f(spannableStringLb, kqVar, arrayList.contains(Long.valueOf(msgId)), jq.Voice, i8Var.getMsgId(), cVar);
            if (!com.tencent.mm.sdk.platformtools.x8.J0(spannableStringLb) && arrayList.contains(Long.valueOf(i8Var.getMsgId()))) {
                arrayList.remove(Long.valueOf(i8Var.getMsgId()));
            }
            q0 q0VarQ = q(cVar);
            iq iqVar = new iq(i8Var, cVar.B(), nrVar, null);
            iqVar.R = 2;
            nrVar.f191920h.getContentView().setTag(iqVar);
            ChattingItemTranslate chattingItemTranslate5 = nrVar.f191920h;
            if (this.f191062t == null) {
                this.f191062t = new cr(this);
            }
            chattingItemTranslate5.setOnClickListener(this.f191062t);
            nrVar.f191920h.setVisibility(0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
                nrVar.f191920h.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1);
                nrVar.f191920h.setOnDoubleClickListener(new zq(this, str4, cVar, i8Var));
                if (nrVar.f191922j == null) {
                    or.k(cVar, nrVar, i8Var, q0VarQ, t(q0VarQ));
                }
            }
            if (com.tencent.mm.app.plugin.k.a()) {
                String strC1 = (i8Var.l2() && i8Var.e2()) ? i8Var.c1() : null;
                iVar = iVar2;
                kq kqVarP02 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) iVar.a(hx4.z1.class))).p0(i8Var);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strC1) && kqVarP02 == kqVar2) {
                    ChattingItemTranslate chattingItemTranslate6 = nrVar.f191921i;
                    i16 = 8;
                    if (chattingItemTranslate6 != null) {
                        chattingItemTranslate6.setVisibility(8);
                    }
                } else {
                    i16 = 8;
                    if (nrVar.f191921i == null) {
                        ChattingItemTranslate chattingItemTranslate7 = (ChattingItemTranslate) nrVar.f191918f.inflate();
                        nrVar.f191921i = chattingItemTranslate7;
                        chattingItemTranslate7.c();
                    }
                    nrVar.f191921i.e(strC1, kqVarP02, i8Var.getMsgId());
                    nrVar.f191921i.setBrandWording(com.tencent.mm.sdk.platformtools.x8.K0(i8Var.Z0()) ? this.f191061s.q().getString(R.string.jxn) : i8Var.Z0());
                    q0 q0VarQ2 = q(this.f191061s);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strC1)) {
                        iq iqVar2 = new iq(i8Var, this.f191061s.B(), nrVar, null);
                        iqVar2.R = 3;
                        nrVar.f191921i.getContentView().setTag(iqVar2);
                        nrVar.f191921i.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f191061s.f315255c.a(hx4.w.class))).f186784s1);
                        nrVar.f191921i.setOnLongClickListener(q0VarQ2);
                        nrVar.f191921i.setVisibility(0);
                    }
                    if (nrVar.f191924l == null && !com.tencent.mm.sdk.platformtools.x8.J0(r55.u.m(nrVar.f191921i.getContentView()))) {
                        nx4.c cVar2 = this.f191061s;
                        or.l(cVar2, nrVar, i8Var, q0VarQ2, t(q(cVar2)));
                    }
                }
            } else {
                iVar = iVar2;
                i16 = 8;
            }
        }
        if (com.tencent.mm.ui.oj.C() || !((com.tencent.mm.ui.chatting.component.l2) ((hx4.f) iVar.a(hx4.f.class))).j0()) {
            nrVar.f191938z.setBackgroundResource(R.drawable.b9l);
            nrVar.B.setBackgroundResource(R.drawable.b9l);
        } else {
            nrVar.f191938z.setBackgroundResource(R.drawable.b9o);
            nrVar.B.setBackgroundResource(R.drawable.b9o);
        }
        nrVar.f191938z.setTextSize(0, is4.a.f(cVar.g(), R.dimen.f36490c9));
        nrVar.B.setTextSize(0, is4.a.f(cVar.g(), R.dimen.f36490c9));
        nrVar.f191916d.setPadding(cVar.g().getResources().getDimensionPixelOffset(R.dimen.f36550dv), nrVar.f191916d.getPaddingTop(), nrVar.f191916d.getPaddingRight(), nrVar.f191916d.getPaddingBottom());
        nrVar.f191917e.setPadding(cVar.g().getResources().getDimensionPixelOffset(R.dimen.f36550dv), nrVar.f191917e.getPaddingTop(), nrVar.f191917e.getPaddingRight(), nrVar.f191917e.getPaddingBottom());
        if (((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) iVar.a(hx4.e2.class))).f188268u == i8Var.getMsgId()) {
            nrVar.f191937y.setVisibility(0);
        } else {
            nrVar.f191937y.setVisibility(i16);
        }
        nrVar.f191937y.setOnClickListener(new ar(this, i8Var, nrVar, cVar, y1Var));
        nrVar.A.setOnClickListener(new br(this, nrVar, cVar, i8Var));
        long j16 = new dw0.u0(i8Var.j()).f216729b;
        if (j16 == 0) {
            nrVar.stateIV.setVisibility(i16);
        } else {
            boolean z16 = ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) iVar.a(hx4.e2.class))).o0(i8Var.getMsgId()) || dw0.x0.n(i8Var);
            nrVar.stateIV.setVisibility(z16 ? i16 : 0);
            ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).getClass();
            int iM = (int) dw0.x0.m(j16);
            if (z16) {
                CharSequence charSequenceO0 = ((com.tencent.mm.ui.chatting.component.g2) ((hx4.n) iVar.a(hx4.n.class))).o0(cVar.v());
                dw4.b.f216875a.a(nrVar.f191916d, iM, charSequenceO0 == null ? str3 : charSequenceO0.toString());
            } else {
                nrVar.f191916d.setContentDescription(String.format(cVar.g().getString(R.string.k9h), Integer.valueOf(iM)));
            }
        }
        String str5 = i8Var.E;
        if (str5 == null || str5.length() == 0) {
            nrVar.f191933u.setVisibility(i16);
        } else {
            nrVar.f191933u.setVisibility(0);
            C(cVar, nrVar.f191933u, gt.a(str5));
        }
        kr krVar = (kr) i8Var.W1;
        zz4.f.f448494a.a(cVar, i8Var, str, nrVar, this, krVar.f191686d, krVar.f191687e);
    }
}
