package vz4;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.storage.c4;
import com.tencent.mm.storage.d8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.viewitems.om;
import com.tencent.mm.ui.chatting.viewitems.zi;
import nt0.n8;

/* loaded from: classes7.dex */
public final class t1 extends om implements tz4.a {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dzr);
        z1 z1Var = new z1();
        z1Var.a(ziVar, true);
        ziVar.setTag(z1Var);
        return ziVar;
    }

    @Override // tz4.a
    public boolean b() {
        return true;
    }

    @Override // tz4.a
    public py4.c c(nx4.c ui6, i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return new a2(ui6, msg);
    }

    @Override // tz4.a
    public void d(nx4.c ui6, i8 msg, String str, tz4.w0 uiBlocks) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlocks, "uiBlocks");
        this.f192001s = ui6;
        EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(msg.I0());
        if (emojiInfoN == null) {
            return;
        }
        c4 c4Var = new c4(msg.j());
        emojiInfoN.f183368s2 = msg.V0();
        if (emojiInfoN.k() && !c4Var.f183299c) {
            i8 i8VarN = sn0.g0.U0.n(msg.V0(), msg.getMsgId());
            c4Var.f183299c = true;
            msg.g1(c4Var.d());
            boolean z16 = false;
            if (i8VarN != null && i8VarN.getType() == 10000) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemEmojiFrom", "filling: emoji revoked!", null);
            } else {
                ((k8) n8.b().v()).vb(msg.getMsgId(), msg, true);
            }
        }
        if (ru1.m.q(emojiInfoN)) {
            uiBlocks.c(new q1(this));
        } else {
            uiBlocks.c(r1.f387745d);
        }
        ju0.f fVar = new ju0.f();
        boolean z17 = c4Var.f183299c;
        Activity activityG = ui6.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        wz4.m.a(fVar, msg, emojiInfoN, z17, activityG);
        uiBlocks.c(new s1(msg, ui6, fVar, this));
        d8 d8Var = msg.W1;
        y1 y1Var = d8Var instanceof y1 ? (y1) d8Var : null;
        if (y1Var == null) {
            return;
        }
        uy4.b model = y1Var.f387797d;
        kotlin.jvm.internal.o.g(model, "model");
        MsgQuoteItem quoteItem = y1Var.f387798e;
        kotlin.jvm.internal.o.g(quoteItem, "quoteItem");
        uiBlocks.c(new zz4.e(ui6, msg, str, this, model, quoteItem));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public d8 g(i8 i8Var, Context context, nx4.p pVar) {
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
        return new y1(bVar, zz4.g.c(bVar, str));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 tag, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        z1 z1Var = tag instanceof z1 ? (z1) tag : null;
        if (z1Var != null) {
            d(ui6, msg, str, new tz4.w0(new tz4.s0(z1Var)));
        }
    }
}
