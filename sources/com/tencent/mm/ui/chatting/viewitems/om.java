package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes7.dex */
public abstract class om extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f192001s;

    /* renamed from: t, reason: collision with root package name */
    public rm f192002t;

    /* renamed from: u, reason: collision with root package name */
    public qm f192003u;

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
        Object[] objArr;
        if (i8Var.F2() && nt0.n8.b().F()) {
            int iC = ((gt) view.getTag()).c();
            EmojiInfo emojiInfoM = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).M(i8Var);
            if (emojiInfoM == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.emoji.ChattingItemEmojiFromBase", "emoji is null. md5:%s", i8Var.I0());
                return true;
            }
            boolean z16 = ((l44.a0) bv4.n0.c(l44.a0.class)).De() != 1;
            boolean zH0 = emojiInfoM.H0();
            if (emojiInfoM.N1() || emojiInfoM.D0()) {
                objArr = null;
            } else if (zH0) {
                objArr = null;
                g4Var.c(iC, 104, 0, view.getContext().getString(R.string.f46842b41), R.raw.icons_filled_addsticker);
            } else {
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.ChattingItemEmojiFromBase", "file do no exist. cant do add or resend.", null);
            }
            if (!emojiInfoM.N1()) {
                if (zH0) {
                    g4Var.c(iC, 113, 0, view.getContext().getString(R.string.f48634i24), R.raw.icons_filled_share);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.ChattingItemEmojiFromBase", "file do no exist. cant do add or resend.", objArr);
                }
            }
            String strV = this.f192001s.v();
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
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.ChattingItemEmojiFromBase", "menu add similar emoji item.", objArr);
                g4Var.c(iC, 115, 0, view.getContext().getString(R.string.f46844b43), R.raw.icons_filled_othersticker);
            }
            if (((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).H(emojiInfoM)) {
                g4Var.c(iC, 135, 0, view.getContext().getString(R.string.b3t), R.raw.icons_filled_makesticker);
            }
            if (!z16) {
                String str = emojiInfoM.field_groupId;
                if (((com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.D0(str, "capture")) ? false : true) && !emojiInfoM.k() && !emojiInfoM.D0()) {
                    g4Var.c(iC, 128, 0, view.getContext().getString(R.string.f46843b42), R.raw.icons_filled_sticker_album);
                }
            }
            if (!this.f192001s.D()) {
                g4Var.c(iC, 100, 0, view.getContext().getString(R.string.b3n), R.raw.icons_filled_delete);
            }
            g0Var.c(12789, 0, emojiInfoM.getMd5(), 0, emojiInfoM.field_designerID, emojiInfoM.field_groupId, "", "", "", "", emojiInfoM.field_activityid);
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
}
