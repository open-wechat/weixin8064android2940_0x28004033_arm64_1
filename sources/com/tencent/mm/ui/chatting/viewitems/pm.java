package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public abstract class pm extends a0 implements com.tencent.mm.ui.chatting.a6 {

    /* renamed from: s */
    public nx4.c f192092s;

    /* renamed from: t */
    public rm f192093t;

    /* renamed from: u */
    public qm f192094u;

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
        Object[] objArr;
        String str;
        if (!i8Var.F2() || !nt0.n8.b().F()) {
            return true;
        }
        int iC = ((gt) view.getTag()).c();
        EmojiInfo emojiInfoM = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).M(i8Var);
        if (emojiInfoM == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.ChattingItemEmojiToBase", "emoji is null. md5:%s", i8Var.I0());
            return true;
        }
        boolean z16 = ((l44.a0) bv4.n0.c(l44.a0.class)).De() != 1;
        boolean zH0 = emojiInfoM.H0();
        if (emojiInfoM.N1() || emojiInfoM.D0()) {
            objArr = null;
            str = "emoji file no exist. cannot save or resend.";
        } else if (zH0) {
            objArr = null;
            str = "emoji file no exist. cannot save or resend.";
            g4Var.c(iC, 104, 0, view.getContext().getString(R.string.b41), R.raw.icons_filled_addsticker);
        } else {
            objArr = null;
            str = "emoji file no exist. cannot save or resend.";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.ChattingItemEmojiToBase", str, null);
        }
        if (!emojiInfoM.N1()) {
            if (zH0) {
                g4Var.c(iC, 113, 0, view.getContext().getString(R.string.i24), R.raw.icons_filled_share);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.ChattingItemEmojiToBase", str, objArr);
            }
        }
        String strV = this.f192092s.v();
        ut4.c.f375640a = System.currentTimeMillis();
        ut4.c.f375641b = emojiInfoM;
        ut4.c.f375642c = strV;
        RelatedEmoticonActionStruct relatedEmoticonActionStruct = new RelatedEmoticonActionStruct();
        relatedEmoticonActionStruct.f57034d = ut4.c.f375640a;
        relatedEmoticonActionStruct.f57035e = 1L;
        relatedEmoticonActionStruct.r(emojiInfoM.field_groupId);
        relatedEmoticonActionStruct.q(emojiInfoM.getMd5());
        relatedEmoticonActionStruct.p(strV);
        relatedEmoticonActionStruct.k();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.z(1257L, 1L);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_similar_emoji, true);
        if (!z16 && !emojiInfoM.k() && (view.getContext() instanceof Activity) && view.getContext().getResources().getConfiguration().orientation == 1 && zNa) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.ChattingItemEmojiToBase", "menu add similar emoji item.", objArr);
            g4Var.c(iC, 115, 0, view.getContext().getString(R.string.b43), R.raw.icons_filled_othersticker);
        }
        if (((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).H(emojiInfoM)) {
            g4Var.c(iC, 135, 0, view.getContext().getString(R.string.b3t), R.raw.icons_filled_makesticker);
        }
        if (!z16) {
            String str2 = emojiInfoM.field_groupId;
            if (((com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.D0(str2, "capture")) ? false : true) && !emojiInfoM.k() && !emojiInfoM.D0()) {
                g4Var.c(iC, 128, 0, view.getContext().getString(R.string.b42), R.raw.icons_filled_sticker_album);
            }
        }
        if (!i8Var.w2() && i8Var.F2() && ((i8Var.L1() || i8Var.k2() == 1) && a0.H(i8Var, this.f192092s) && a0.F(i8Var.V0()))) {
            g4Var.c(iC, 123, 0, view.getContext().getString(R.string.b40), R.raw.icons_filled_previous);
        }
        if (!this.f192092s.D()) {
            g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3n), R.raw.icons_filled_delete);
        }
        if (i8Var.S0() == 5) {
            g4Var.c(iC, 103, 0, view.getContext().getString(R.string.b5i), R.raw.icons_filled_refresh);
        }
        g0Var.c(12789, 0, emojiInfoM.getMd5(), 0, emojiInfoM.field_designerID, emojiInfoM.field_groupId, "", "", "", "", "", emojiInfoM.field_activityid);
        return true;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.a6
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        i8Var.unsetOmittedFailResend();
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
        ((com.tencent.mm.ui.chatting.component.t7) ((hx4.g0) cVar.f315255c.a(hx4.g0.class))).k0(i8Var);
    }
}
