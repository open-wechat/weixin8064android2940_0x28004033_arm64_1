package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmojiFileCheckerEvent;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.pluginsdk.ui.emoji.ChattingEmojiView;
import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class m6 extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191764s;

    /* renamed from: t, reason: collision with root package name */
    public j6 f191765t;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44644wd);
        k6 k6Var = new k6();
        k6Var.a(ziVar, false);
        ziVar.setTag(k6Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return ((com.tencent.mm.ui.chatting.component.t7) ((hx4.g0) cVar.f315255c.a(hx4.g0.class))).j0(menuItem, cVar, i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        if (nt0.n8.b().F()) {
            int iC = ((gt) view.getTag()).c();
            com.tencent.mm.storage.c4 c4Var = new com.tencent.mm.storage.c4(i8Var.j());
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            if (qVarU == null) {
                qVarU = new rn0.q();
                qVarU.f347463p = c4Var.f183300d;
            }
            if (!yy0.t1.b(qVarU.f347463p) && !qVarU.f347463p.equals("-1")) {
                EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(qVarU.f347463p);
                if (emojiInfoN != null) {
                    if (!emojiInfoN.N1()) {
                        g4Var.c(iC, 104, 0, view.getContext().getString(R.string.f46842b41), R.raw.icons_filled_addsticker);
                    }
                    boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
                    String strV = this.f191764s.v();
                    ut4.c.f375640a = System.currentTimeMillis();
                    ut4.c.f375641b = emojiInfoN;
                    ut4.c.f375642c = strV;
                    RelatedEmoticonActionStruct relatedEmoticonActionStruct = new RelatedEmoticonActionStruct();
                    relatedEmoticonActionStruct.f57034d = ut4.c.f375640a;
                    relatedEmoticonActionStruct.f57035e = 1L;
                    relatedEmoticonActionStruct.r(emojiInfoN.field_groupId);
                    relatedEmoticonActionStruct.q(emojiInfoN.getMd5());
                    relatedEmoticonActionStruct.p(strV);
                    relatedEmoticonActionStruct.k();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1257L, 1L);
                    boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_similar_emoji, true);
                    if (!zIsTeenMode && (view.getContext() instanceof Activity) && view.getContext().getResources().getConfiguration().orientation == 1 && zNa) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEmojiTo", "menu add similar emoji item.", null);
                        g4Var.c(iC, 115, 0, view.getContext().getString(R.string.f46844b43), R.raw.icons_filled_othersticker);
                    }
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12789, 0, emojiInfoN.getMd5(), 0, emojiInfoN.field_designerID, emojiInfoN.field_groupId, "", "", "", "", emojiInfoN.field_activityid);
                    if (emojiInfoN.H0()) {
                        g4Var.c(iC, 113, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEmojiTo", "emoji file no exist. cannot save or resend.", null);
                    }
                    if (((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).H(emojiInfoN)) {
                        g4Var.c(iC, 135, 0, view.getContext().getString(R.string.b3t), R.raw.icons_filled_makesticker);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEmojiTo", "emoji is null. app content md5 is :%s", qVarU.f347463p);
                }
            }
            if (i8Var.S0() == 5) {
                g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
            }
            if (!i8Var.w2() && i8Var.p2() && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, this.f191764s) && a0.F(i8Var.V0()))) {
                g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
            }
            if (!this.f191764s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3n), R.raw.icons_filled_delete);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Throwable {
        if (i8Var.n2()) {
            com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
            nt0.g9.f(i8Var.getMsgId(), i8Var.V0());
            cVar.H(true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Throwable {
        rn0.q qVarU;
        EmojiInfo emojiInfoN;
        this.f191764s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).j0(i8Var);
        k6 k6Var = (k6) g0Var;
        if (i8Var != null) {
            String strX1 = i8Var.X1();
            com.tencent.mm.storage.c4 c4Var = new com.tencent.mm.storage.c4(i8Var.j());
            if (c4Var.f183299c) {
                qVarU = null;
                emojiInfoN = null;
            } else {
                qVarU = strX1 != null ? rn0.q.u(strX1) : null;
                emojiInfoN = qVarU != null ? ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(qVarU.f347463p) : null;
            }
            String str2 = c4Var.f183300d;
            if (str2 != null && !str2.equals("-1") && emojiInfoN == null) {
                emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(str2);
            }
            if (emojiInfoN == null || !emojiInfoN.H0()) {
                String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
                Bitmap bitmapE = vu0.a.b().e(strPa);
                if (bitmapE == null || bitmapE.isRecycled()) {
                    bitmapE = com.tencent.mm.sdk.platformtools.x.F(strPa, null);
                    vu0.a.b().o(strPa, bitmapE);
                }
                V(k6Var, false, true);
                k6Var.f191625d.setVisibility(0);
                k6Var.f191624c.setVisibility(8);
                k6Var.f191626e.setText(yy0.t1.a(qVarU == null ? 0L : qVarU.f347447l));
                k6Var.f191626e.setVisibility(0);
                k6Var.f191625d.setImageResource(R.drawable.emoji_download_btn);
                if (bitmapE == null || bitmapE.isRecycled()) {
                    bitmapE = com.tencent.mm.sdk.platformtools.x.G0(this.f191764s.q().getDrawable(R.drawable.bg8));
                }
                k6Var.f191623b.setImageBitmap(bitmapE);
                if (qVarU != null && !com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347463p)) {
                    ((HashMap) k6.f191622i).put(qVarU.f347463p, new WeakReference(k6Var));
                }
            } else {
                emojiInfoN.f183368s2 = i8Var.V0();
                k6Var.f191623b.b(emojiInfoN, i8Var.getMsgId(), emojiInfoN.k() && v55.s0.d(i8Var.getMsgId(), i8Var.V0()));
                ChattingEmojiView chattingEmojiView = k6Var.f191623b.f180397m;
                if (chattingEmojiView != null) {
                    chattingEmojiView.resume();
                }
                V(k6Var, !(i8Var.S0() != 1), true);
                EmojiFileCheckerEvent emojiFileCheckerEvent = new EmojiFileCheckerEvent();
                emojiFileCheckerEvent.f51448g.f213741a = emojiInfoN;
                emojiInfoN.f183368s2 = i8Var.V0();
                emojiFileCheckerEvent.e();
            }
            k6Var.f191623b.setTag(new gt(i8Var, cVar.B(), k6Var, cVar.r()));
            RTChattingEmojiView rTChattingEmojiView = k6Var.f191623b;
            if (this.f191765t == null) {
                this.f191765t = new j6(cVar);
            }
            rTChattingEmojiView.setOnClickListener(this.f191765t);
            k6Var.f191623b.setOnLongClickListener(q(cVar));
            k6Var.f191623b.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
            R(k6Var, i8Var, cVar.r(), cVar.B(), cVar, this);
            n6.a(i8Var, this, cVar, k6Var, false);
        }
    }
}
