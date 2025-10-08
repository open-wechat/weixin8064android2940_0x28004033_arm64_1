package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.EmojiFileCheckerEvent;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonAppMsgAutoDownload;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class l6 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191700s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f191701t = false;

    /* renamed from: u, reason: collision with root package name */
    public j6 f191702u;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.f44595ut);
        k6 k6Var = new k6();
        k6Var.a(ziVar, true);
        ziVar.setTag(k6Var);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return ((com.tencent.mm.ui.chatting.component.t7) ((hx4.g0) cVar.f315255c.a(hx4.g0.class))).j0(menuItem, cVar, i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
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
                String strV = this.f191700s.v();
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
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEmojiFrom", "menu add similar emoji item.", null);
                    g4Var.c(iC, 115, 0, view.getContext().getString(R.string.f46844b43), R.raw.icons_filled_othersticker);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12789, 0, emojiInfoN.getMd5(), 0, emojiInfoN.field_designerID, emojiInfoN.field_groupId, "", "", "", "", emojiInfoN.field_activityid);
                if (!emojiInfoN.H0() || nt0.s9.w(i8Var)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgEmojiFrom", "emoji file no exist. cannot save or resend.", null);
                } else {
                    g4Var.c(iC, 113, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
                }
                if (((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).H(emojiInfoN)) {
                    g4Var.c(iC, 135, 0, view.getContext().getString(R.string.b3t), R.raw.icons_filled_makesticker);
                }
            }
        }
        if (nt0.s9.z(i8Var)) {
            g4Var.clear();
        }
        if (!this.f191700s.D()) {
            g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3n), R.raw.icons_filled_delete);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean Y(nx4.c cVar) {
        return cVar.B();
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        String str;
        uy4.b bVar = new uy4.b();
        String strJ = i8Var != null ? i8Var.j() : null;
        if (!(strJ == null || strJ.length() == 0)) {
            wn4.b bVar2 = new wn4.b();
            bVar2.fromXml(strJ);
            bVar.m(bVar2.k());
        }
        if (pVar == null || (str = pVar.f315289a) == null) {
            str = "";
        }
        return new vz4.y1(bVar, zz4.g.c(bVar, str));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) throws Throwable {
        this.f191700s = cVar;
        ((com.tencent.mm.ui.chatting.component.d6) ((hx4.y) cVar.f315255c.a(hx4.y.class))).j0(i8Var);
        k6 k6Var = (k6) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        EmojiInfo emojiInfoN = (qVarU == null || qVarU.f347463p == null) ? null : ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(qVarU.f347463p);
        if (emojiInfoN == null || !emojiInfoN.H0()) {
            String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
            Bitmap bitmapE = vu0.a.b().e(strPa);
            if (bitmapE == null || bitmapE.isRecycled()) {
                bitmapE = com.tencent.mm.sdk.platformtools.x.F(strPa, null);
                vu0.a.b().o(strPa, bitmapE);
            }
            k6Var.f191625d.setVisibility(0);
            k6Var.f191624c.setVisibility(8);
            k6Var.f191626e.setText(yy0.t1.a(qVarU == null ? 0L : qVarU.f347447l));
            k6Var.f191626e.setVisibility(0);
            k6Var.f191625d.setImageResource(R.drawable.emoji_download_btn);
            if (qVarU != null && !com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347463p)) {
                ((HashMap) k6.f191622i).put(qVarU.f347463p, new WeakReference(k6Var));
            }
            if (bitmapE == null || bitmapE.isRecycled()) {
                bitmapE = com.tencent.mm.sdk.platformtools.x.G0(this.f191700s.q().getDrawable(R.drawable.bg8));
            }
            k6Var.f191623b.setImageBitmap(bitmapE);
        } else {
            emojiInfoN.f183368s2 = i8Var.V0();
            k6Var.f191623b.b(emojiInfoN, i8Var.getMsgId(), emojiInfoN.k() && v55.s0.d(i8Var.getMsgId(), i8Var.V0()));
            k6Var.f191625d.setVisibility(8);
            k6Var.f191624c.setVisibility(8);
            k6Var.f191626e.setVisibility(8);
            k6Var.f191625d.setVisibility(8);
            if (qVarU != null && !com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347463p)) {
                ((HashMap) k6.f191622i).remove(qVarU.f347463p);
            }
            EmojiFileCheckerEvent emojiFileCheckerEvent = new EmojiFileCheckerEvent();
            emojiFileCheckerEvent.f51448g.f213741a = emojiInfoN;
            emojiInfoN.f183368s2 = i8Var.V0();
            emojiFileCheckerEvent.e();
        }
        k6Var.f191623b.setTag(new gt(i8Var, cVar.B(), k6Var, str));
        RTChattingEmojiView rTChattingEmojiView = k6Var.f191623b;
        if (this.f191702u == null) {
            this.f191702u = new j6(cVar);
        }
        rTChattingEmojiView.setOnClickListener(this.f191702u);
        k6Var.f191623b.setOnLongClickListener(q(cVar));
        k6Var.f191623b.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        ImageView imageView = k6Var.f191625d;
        if (this.f191702u == null) {
            this.f191702u = new j6(cVar);
        }
        imageView.setOnClickListener(this.f191702u);
        k6Var.f191625d.setOnLongClickListener(q(cVar));
        k6Var.f191625d.setTag(k6Var.f191623b.getTag());
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).getClass();
        int i16 = EmojiLogic.f92145a;
        boolean zBooleanValue = Boolean.valueOf(Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_emoticon_app_msg_auto_download_android, false)).booleanValue() || Boolean.valueOf(v55.c1.f378898a.g(new RepairerConfigEmoticonAppMsgAutoDownload()) == 1).booleanValue()).booleanValue();
        if (!this.f191701t && zBooleanValue) {
            ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).getClass();
            com.tencent.mm.storage.c4 c4Var = new com.tencent.mm.storage.c4(i8Var.j());
            rn0.q qVarU2 = rn0.q.u(i8Var.j());
            if (qVarU2 == null) {
                qVarU2 = new rn0.q();
                qVarU2.f347463p = c4Var.f183300d;
            }
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            EmojiInfo emojiInfoX1 = com.tencent.mm.storage.r4.f().c().X1(qVarU2.f347463p);
            if (emojiInfoX1 == null || !emojiInfoX1.H0()) {
                cu1.h.G(i8Var.getMsgId(), qVarU2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiMgrImpl", "no need to download emoji", null);
            }
        }
        n6.a(i8Var, this, cVar, k6Var, true);
        vz4.y1 y1Var = (vz4.y1) i8Var.W1;
        zz4.f.f448494a.a(cVar, i8Var, str, k6Var, this, y1Var.f387797d, y1Var.f387798e);
    }
}
