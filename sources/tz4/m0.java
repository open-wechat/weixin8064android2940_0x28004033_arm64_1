package tz4;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.feature.emoji.z1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.j1;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.cj;
import com.tencent.mm.ui.chatting.component.tg;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.dq;
import com.tencent.mm.ui.chatting.viewitems.kq;
import com.tencent.mm.ui.chatting.viewitems.pp;
import hx4.l1;
import java.util.ArrayList;
import nt0.s9;
import r53.i3;

/* loaded from: classes7.dex */
public class m0 extends pp implements a {
    @Override // tz4.a
    public boolean b() {
        return true;
    }

    @Override // tz4.a
    public py4.c c(nx4.c ui6, i8 msg) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        return new o0(ui6, msg);
    }

    @Override // tz4.a
    public void d(nx4.c ui6, i8 msg, String str, w0 uiBlock) {
        Object obj;
        boolean z16;
        com.tencent.mm.ui.chatting.manager.i iVar;
        boolean z17;
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlock, "uiBlock");
        this.f192101s = ui6;
        int iH = is4.a.h(ui6.g(), R.dimen.f36708ia);
        uiBlock.c(new c0(msg, ui6));
        uiBlock.c(new d0(this, msg));
        String strB = dq.b(msg);
        if (js4.d.b() && js4.d.f()) {
            uiBlock.c(new e0(msg, ui6));
        }
        if (x8.K0(strB)) {
            m2.e("MicroMsg.ChattingItemTextTo", "[carl] text to, content is null! why?? localid : %s, svrid : %s", Long.valueOf(msg.getMsgId()), Long.valueOf(msg.P0()));
        }
        boolean z18 = msg.G != null && (msg.u2() || msg.B2());
        uiBlock.c(new f0(msg, ui6, str));
        boolean zB = ui6.B();
        int iA = vt0.d.a(msg.V0());
        Bundle bundleA = (zB ? j1.f180778g : j1.f180777f).a(iA);
        bundleA.putInt("key_wxa_short_link_launch_chat_type", iA);
        com.tencent.mm.plugin.wallet_core.utils.s.f170948a.a(bundleA, msg);
        Bundle bundleC = dq.c(msg, ui6, str);
        bundleC.putAll(bundleA);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        boolean z19 = !s9.C(msg);
        boolean z26 = ((z1) ((j6) bv4.n0.c(j6.class))).da() && s9.d(msg);
        com.tencent.mm.ui.chatting.manager.i iVar2 = ui6.f315255c;
        if (z18) {
            obj = x0.class;
            z16 = z19;
            if (z18) {
                bundleC.putInt("geta8key_scene", 31);
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG = ui6.g();
                String strI = dq.i(ui6.g(), strB, msg);
                String strZ = Z(msg);
                x90.r rVar = x90.x.f421566i1;
                ((w90.e) xVar).getClass();
                iVar = iVar2;
                h0Var.f292782d = com.tencent.mm.pluginsdk.ui.span.a0.t(activityG, strI, iH, 4, bundleC, strZ, 0, rVar, z16, z26);
            } else {
                iVar = iVar2;
            }
            z17 = true;
        } else {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Activity activityG2 = ui6.g();
            String strZ2 = Z(msg);
            x90.r rVar2 = x90.x.f421566i1;
            ((w90.e) xVar2).getClass();
            iVar = iVar2;
            obj = x0.class;
            z16 = z19;
            h0Var.f292782d = com.tencent.mm.pluginsdk.ui.span.a0.t(activityG2, strB, iH, 4, bundleC, strZ2, 0, rVar2, z16, z26);
            tg tgVar = (tg) ((l1) iVar.a(l1.class));
            if (tgVar.f188147m == msg.getMsgId() && tgVar.f188144g && (arrayList = tgVar.f188148n) != null && arrayList.size() > 0) {
                ArrayList arrayList2 = tgVar.f188148n;
                kotlin.jvm.internal.o.f(arrayList2, "getHighlightKeywordList(...)");
                CharSequence charSequence = (CharSequence) h0Var.f292782d;
                fs2.g gVar = fs2.g.Background;
                int i16 = com.tencent.mm.plugin.fts.ui.c.f129710b;
                fs2.i iVarE = fs2.i.e(charSequence, x8.c1(arrayList2, " "), false, false);
                iVarE.f233070e = gVar;
                iVarE.f233071f = i16;
                uiBlock.c(new g0(es2.q.d(iVarE)));
                z17 = false;
            } else {
                z17 = true;
            }
            SpannableString spannableString = (SpannableString) h0Var.f292782d;
            x0[] x0VarArr = (x0[]) spannableString.getSpans(0, spannableString.length(), obj);
            kotlin.jvm.internal.o.d(x0VarArr);
            int length = x0VarArr.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    break;
                }
                if (x0VarArr[i17].getType() == 44) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 6, "");
                    break;
                }
                i17++;
            }
        }
        Object obj2 = h0Var.f292782d;
        if (obj2 != null) {
            SpannableString spannableString2 = (SpannableString) obj2;
            x0[] x0VarArr2 = (x0[]) spannableString2.getSpans(0, spannableString2.length(), obj);
            uiBlock.c(h0.f368461d);
            kotlin.jvm.internal.o.d(x0VarArr2);
            for (x0 x0Var : x0VarArr2) {
                int[] iArr = {((SpannableString) h0Var.f292782d).getSpanStart(x0Var), ((SpannableString) h0Var.f292782d).getSpanEnd(x0Var), com.tencent.mm.ui.chatting.viewitems.a0.u(x0Var)};
                if (iArr[1] - iArr[0] < strB.length()) {
                    uiBlock.c(new i0(iArr));
                }
            }
        }
        if (z17) {
            uiBlock.c(new j0(ui6, msg, h0Var));
        }
        if (gx2.g.G(msg)) {
            uiBlock.c(new l0(ui6));
        } else {
            uiBlock.c(v.f368513d);
        }
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        if (msg.u2() || msg.B2()) {
            h0Var2.f292782d = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(msg.V0(), true);
        }
        uiBlock.c(new w(msg, h0Var2, ui6));
        uiBlock.c(x.f368524d);
        uiBlock.c(new y(this, msg));
        uiBlock.c(new z(ui6, s9.j(msg), h0Var, z16));
        com.tencent.mm.ui.chatting.manager.i iVar3 = iVar;
        uiBlock.c(new a0(this, msg, s9.z(msg), s9.x(msg), s9.w(msg)));
        kotlin.jvm.internal.h0 h0Var3 = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var4 = new kotlin.jvm.internal.h0();
        h0Var4.f292782d = kq.NoTransform;
        if (com.tencent.mm.app.plugin.k.a()) {
            if (msg.l2() && msg.e2()) {
                h0Var3.f292782d = msg.c1();
            }
            h0Var4.f292782d = ((cj) ((hx4.z1) iVar3.a(hx4.z1.class))).p0(msg);
        }
        uiBlock.c(new b0(this, msg, bundleC, h0Var3, h0Var4, ui6));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 tag, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        d(ui6, msg, str, new w0(new s0((cq) tag)));
    }
}
