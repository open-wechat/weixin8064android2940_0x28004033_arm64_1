package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.text.SpannableString;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.ui.base.AnimImageView;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class jr extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191608s;

    public static boolean Z(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, gt gtVar, MsgQuoteItem msgQuoteItem) {
        if (i8Var.S0() == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onItemClick msg(%s) fail", Long.valueOf(i8Var.getMsgId()));
            return true;
        }
        if (or.m(i8Var)) {
            if (gtVar == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onItemClick tag(%s) is null", Long.valueOf(i8Var.getMsgId()));
                return true;
            }
            ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).f188259i = 0L;
            ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).aa(gtVar.f180291a);
            or.g(cVar, gtVar, null);
            ((com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) cVar.f315255c.a(hx4.y1.class))).w0(2);
            ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) cVar.f315255c.a(hx4.z1.class))).f187207i = true;
            ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
            return true;
        }
        com.tencent.mm.ui.chatting.component.vk vkVar = (com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class));
        vkVar.f188259i = i8Var.getMsgId();
        vkVar.f188260m = new WeakReference(view);
        if (((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).m0(i8Var.getMsgId())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onCreateContextMenu: voice msg show download animation", null);
            return true;
        }
        ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).f188261n.put(Long.valueOf(i8Var.getMsgId()), Boolean.TRUE);
        dw0.r0.fa().e();
        ((rd5.t0) rd5.t0.f344539d).B(new ir(cVar));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "onItemClick voice msg(%s) no finish download!", Long.valueOf(i8Var.getMsgId()));
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44681xe);
        nr nrVar = new nr();
        nrVar.b(ziVar, false, false);
        ziVar.setTag(nrVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b1  */
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean K(android.view.MenuItem r14, nx4.c r15, com.tencent.mm.storage.i8 r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.jr.K(android.view.MenuItem, nx4.c, com.tencent.mm.storage.i8):boolean");
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 localMsg) {
        Class cls;
        int i16;
        boolean z16;
        boolean z17;
        nx4.c cVar = this.f191608s;
        if (cVar != null) {
            String strV = cVar.v();
            wy4.r rVar = wy4.r.f418213a;
            kotlin.jvm.internal.o.g(localMsg, "localMsg");
            wy4.r.f418213a.b("chat_voice_msg_menu_hover", "view_exp", localMsg, strV);
        }
        if (nt0.n8.b().F()) {
            iq iqVar = (iq) view.getTag();
            int iC = iqVar.c();
            int i17 = iqVar.R;
            if (i17 == 1) {
                long j16 = new dw0.u0(localMsg.j()).f216729b;
                if ((j16 == 0 && localMsg.J0() == 0) || (localMsg.S0() == 1 && localMsg.J0() == 1)) {
                    cls = hx4.y1.class;
                } else if (((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) this.f191608s.f315255c.a(hx4.e2.class))).f188255e) {
                    cls = hx4.y1.class;
                    g4Var.c(iC, 120, 0, view.getContext().getString(R.string.az7), R.raw.icons_filled_volume_up);
                } else {
                    cls = hx4.y1.class;
                    g4Var.c(iC, 119, 0, view.getContext().getString(R.string.az6), R.raw.icons_filled_ear);
                }
                if (localMsg.S0() == 5) {
                    g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
                }
                oq4.l.g("favorite");
                g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
                boolean z18 = or.f192019b;
                if (z18) {
                    g4Var.c(iC, 165, 0, view.getContext().getString(R.string.n6r), R.raw.icons_outlined_voice_back_play);
                }
                if (!localMsg.w2() && localMsg.e3() && ((localMsg.L1() || localMsg.k2() == 1) && a0.H(localMsg, this.f191608s) && a0.F(localMsg.V0()))) {
                    g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                }
                hx4.y1 y1Var = (hx4.y1) this.f191608s.f315255c.a(cls);
                if (!localMsg.d2()) {
                    i16 = ((com.tencent.mm.ui.chatting.component.bj) y1Var).m0(localMsg.getMsgId()) ? -1 : R.string.b4b;
                    z16 = false;
                } else if (z18) {
                    nx4.c cVar2 = this.f191608s;
                    if (cVar2 != null) {
                        String strV2 = cVar2.v();
                        wy4.r rVar2 = wy4.r.f418213a;
                        wy4.r.f418213a.b("hover_win_cancel_convert_text", "view_exp", localMsg, strV2);
                    }
                    z16 = true;
                    i16 = R.string.n6s;
                } else {
                    boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(((com.tencent.mm.ui.chatting.component.bj) y1Var).o0(localMsg.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(localMsg)));
                    i16 = !zK0 ? R.string.n6s : R.string.b4b;
                    z16 = !zK0;
                }
                if (!nt0.b2.E(localMsg.V0()) || (!(com.tencent.mm.sdk.platformtools.k2.j() || com.tencent.mm.sdk.platformtools.k2.d().equals("en")) || i16 == -1)) {
                    z17 = false;
                } else {
                    g4Var.c(iC, 121, 0, view.getContext().getString(i16), z16 ? R.raw.icons_filled_transfer_text_off : R.raw.icons_filled_transfer_text);
                    z17 = true;
                }
                if ((j16 != 0 || localMsg.J0() != 0) && ((localMsg.S0() != 1 || localMsg.J0() != 1) && !this.f191608s.D())) {
                    g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3r), R.raw.icons_filled_delete);
                }
                if (!z17 && ((com.tencent.mm.sdk.platformtools.k2.j() || com.tencent.mm.sdk.platformtools.k2.d().equals("en")) && i16 != -1)) {
                    g4Var.c(iC, 121, 0, view.getContext().getString(i16), z16 ? R.raw.icons_filled_transfer_text_off : R.raw.icons_filled_transfer_text);
                }
                return true;
            }
            if (i17 == 2 || i17 == 3) {
                if (i17 == 3) {
                    iC = -1;
                }
                com.tencent.mm.ui.chatting.component.bj bjVar = (com.tencent.mm.ui.chatting.component.bj) ((hx4.y1) this.f191608s.f315255c.a(hx4.y1.class));
                if (bjVar.p0(localMsg.getMsgId()) == kq.Transforming) {
                    g4Var.add(iC, 121, 0, R.string.f46846b45);
                    return false;
                }
                String strO0 = bjVar.o0(localMsg.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(localMsg));
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strO0)) {
                    int i18 = iC;
                    g4Var.c(i18, 141, 0, view.getContext().getString(R.string.b3m), R.raw.icons_filled_copy);
                    g4Var.c(i18, TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
                    oq4.l.g("favorite");
                    g4Var.c(i18, TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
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
                    int i19 = iC;
                    g4Var.c(i19, 163, 0, view.getContext().getString(R.string.b46), R.raw.translate_off_filled);
                    g4Var.c(i19, 164, 0, view.getContext().getString(R.string.lsg), R.raw.language_transfer_filled);
                    g4Var.c(i19, 152, 0, view.getContext().getString(R.string.b3s), R.raw.icons_filled_feedback_error);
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
    public boolean W() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) cVar.f315255c.a(hx4.e2.class))).i0(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return kr.a(i8Var, context, pVar);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Exception {
        kq kqVarP0;
        String strO0;
        com.tencent.mm.ui.chatting.manager.i iVar;
        this.f191608s = cVar;
        nr nrVar = (nr) g0Var;
        nrVar.f191917e.setFromVoice(false);
        nrVar.f191917e.setFromGroup(cVar.B());
        com.tencent.mm.ui.chatting.manager.i iVar2 = cVar.f315255c;
        hx4.w wVar = (hx4.w) iVar2.a(hx4.w.class);
        nr.e(this, nrVar, i8Var, nrVar, cVar, false, E(wVar, i8Var.getMsgId()), q(cVar), this);
        hx4.y1 y1Var = (hx4.y1) iVar2.a(hx4.y1.class);
        kq kqVar = kq.NoTransform;
        com.tencent.mm.sdk.platformtools.r4 r4Var = or.f192018a;
        if (i8Var.d2()) {
            String strO02 = ((com.tencent.mm.ui.chatting.component.bj) y1Var).o0(i8Var.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var));
            if (com.tencent.mm.sdk.platformtools.x8.K0(strO02)) {
                strO0 = strO02;
                kqVarP0 = kqVar;
            } else {
                kqVarP0 = kq.Transformed;
                strO0 = strO02;
            }
        } else {
            com.tencent.mm.ui.chatting.component.bj bjVar = (com.tencent.mm.ui.chatting.component.bj) y1Var;
            if (bjVar.m0(i8Var.getMsgId())) {
                strO0 = bjVar.o0(i8Var.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var));
                kqVarP0 = bjVar.p0(i8Var.getMsgId());
            } else {
                kqVarP0 = kqVar;
                strO0 = null;
            }
        }
        TextView textView = nrVar.f191935w;
        if (textView != null) {
            textView.setTag(nrVar.f191916d.getTag());
            nrVar.f191935w.setOnLongClickListener(q(cVar));
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strO0) && kqVarP0 == kqVar) {
            ChattingItemTranslate chattingItemTranslate = nrVar.f191920h;
            if (chattingItemTranslate != null) {
                chattingItemTranslate.setVisibility(8);
                ChattingItemTranslate chattingItemTranslate2 = nrVar.f191921i;
                if (chattingItemTranslate2 != null) {
                    chattingItemTranslate2.setVisibility(8);
                }
            }
            iVar = iVar2;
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
            i2VarC.i("preUsername", w(this.f191608s, i8Var));
            i2VarC.i("preChatName", v(this.f191608s, i8Var));
            SpannableString spannableStringLb = ((w90.e) xVar).lb(context, strO0, textSize, 1, null, strA);
            ChattingItemTranslate chattingItemTranslate4 = nrVar.f191920h;
            long msgId = i8Var.getMsgId();
            ((com.tencent.mm.ui.chatting.component.bj) y1Var).getClass();
            ArrayList arrayList = com.tencent.mm.ui.chatting.component.bj.f187140v;
            String str2 = strO0;
            chattingItemTranslate4.f(spannableStringLb, kqVarP0, arrayList.contains(Long.valueOf(msgId)), jq.Voice, i8Var.getMsgId(), cVar);
            if (!com.tencent.mm.sdk.platformtools.x8.J0(spannableStringLb) && arrayList.contains(Long.valueOf(i8Var.getMsgId()))) {
                arrayList.remove(Long.valueOf(i8Var.getMsgId()));
            }
            q0 q0VarQ = q(cVar);
            iq iqVar = new iq(i8Var, cVar.B(), nrVar, null);
            iqVar.R = 2;
            nrVar.f191920h.getContentView().setTag(iqVar);
            nrVar.f191920h.setVisibility(0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                nrVar.f191920h.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) wVar).f186784s1);
                nrVar.f191920h.setOnDoubleClickListener(new gr(this, str2, cVar, i8Var));
                if (nrVar.f191922j == null) {
                    or.k(cVar, nrVar, i8Var, q0VarQ, t(q0VarQ));
                }
            }
            if (com.tencent.mm.app.plugin.k.a()) {
                String strC1 = (i8Var.l2() && i8Var.e2()) ? i8Var.c1() : null;
                iVar = iVar2;
                kq kqVarP02 = ((com.tencent.mm.ui.chatting.component.cj) ((hx4.z1) iVar.a(hx4.z1.class))).p0(i8Var);
                if (com.tencent.mm.sdk.platformtools.x8.K0(strC1) && kqVarP02 == kqVar) {
                    ChattingItemTranslate chattingItemTranslate5 = nrVar.f191921i;
                    if (chattingItemTranslate5 != null) {
                        chattingItemTranslate5.setVisibility(8);
                    }
                } else {
                    if (nrVar.f191921i == null) {
                        ChattingItemTranslate chattingItemTranslate6 = (ChattingItemTranslate) nrVar.f191918f.inflate();
                        nrVar.f191921i = chattingItemTranslate6;
                        chattingItemTranslate6.c();
                    }
                    nrVar.f191921i.e(strC1, kqVarP02, i8Var.getMsgId());
                    nrVar.f191921i.setBrandWording(com.tencent.mm.sdk.platformtools.x8.K0(i8Var.Z0()) ? this.f191608s.q().getString(R.string.jxn) : i8Var.Z0());
                    q0 q0VarQ2 = q(this.f191608s);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strC1)) {
                        iq iqVar2 = new iq(i8Var, this.f191608s.B(), nrVar, null);
                        iqVar2.R = 3;
                        nrVar.f191921i.getContentView().setTag(iqVar2);
                        nrVar.f191921i.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f191608s.f315255c.a(hx4.w.class))).f186784s1);
                        nrVar.f191921i.setVisibility(0);
                    }
                    if (nrVar.f191924l == null && !com.tencent.mm.sdk.platformtools.x8.J0(r55.u.m(nrVar.f191921i.getContentView()))) {
                        nx4.c cVar2 = this.f191608s;
                        or.l(cVar2, nrVar, i8Var, q0VarQ2, t(q(cVar2)));
                    }
                }
            } else {
                iVar = iVar2;
            }
        }
        if (com.tencent.mm.ui.oj.C() || !((com.tencent.mm.ui.chatting.component.l2) ((hx4.f) iVar.a(hx4.f.class))).j0()) {
            nrVar.B.setBackgroundResource(R.drawable.b9l);
        } else {
            nrVar.B.setBackgroundResource(R.drawable.b9o);
        }
        nrVar.B.setTextSize(0, is4.a.f(cVar.g(), R.dimen.f36490c9));
        TextView textView2 = nrVar.f191916d;
        textView2.setPadding(textView2.getPaddingLeft(), nrVar.f191916d.getPaddingTop(), cVar.g().getResources().getDimensionPixelOffset(R.dimen.f36550dv), nrVar.f191916d.getPaddingBottom());
        AnimImageView animImageView = nrVar.f191917e;
        animImageView.setPadding(animImageView.getPaddingLeft(), nrVar.f191917e.getPaddingTop(), cVar.g().getResources().getDimensionPixelOffset(R.dimen.f36550dv), nrVar.f191917e.getPaddingBottom());
        nrVar.A.setOnClickListener(new hr(this, nrVar, cVar, i8Var));
        ProgressBar progressBar = nrVar.f191934v;
        if (progressBar != null) {
            progressBar.setVisibility(0);
            if (i8Var.S0() >= 2) {
                nrVar.f191934v.setVisibility(8);
            }
        }
        R(nrVar, i8Var, cVar.r(), cVar.B(), cVar, this);
        kr krVar = (kr) i8Var.W1;
        zz4.f.f448494a.a(cVar, i8Var, str, nrVar, this, krVar.f191686d, krVar.f191687e);
    }
}
