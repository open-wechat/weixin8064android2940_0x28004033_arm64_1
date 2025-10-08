package tz4;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.h1;
import com.tencent.mm.pluginsdk.ui.span.j1;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.cj;
import com.tencent.mm.ui.chatting.component.tg;
import com.tencent.mm.ui.chatting.viewitems.cq;
import com.tencent.mm.ui.chatting.viewitems.dq;
import com.tencent.mm.ui.chatting.viewitems.ip;
import com.tencent.mm.ui.chatting.viewitems.kq;
import hx4.l1;
import hx4.z1;
import java.util.ArrayList;
import nt0.g9;
import nt0.s9;
import r53.i3;

/* loaded from: classes7.dex */
public class u extends ip implements a {

    /* renamed from: x, reason: collision with root package name */
    public static final d f368510x = new d(null);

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
    public void d(nx4.c ui6, i8 msg, String str, w0 uiBlocks) {
        com.tencent.mm.ui.chatting.manager.i iVar;
        kotlin.jvm.internal.h0 h0Var;
        boolean z16;
        SpannableString spannableStringT;
        SpannableString spannableStringT2;
        ArrayList arrayList;
        int iT;
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(uiBlocks, "uiBlocks");
        this.f191522s = ui6;
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        h0Var2.f292782d = dq.b(msg);
        kotlin.jvm.internal.h0 h0Var3 = new kotlin.jvm.internal.h0();
        h0Var3.f292782d = ui6.v();
        int iH = is4.a.h(ui6.g(), R.dimen.f36708ia);
        uiBlocks.c(new n(this, ui6, msg));
        if (js4.d.b() && js4.d.f()) {
            uiBlocks.c(new o(msg, ui6));
        }
        kotlin.jvm.internal.h0 h0Var4 = new kotlin.jvm.internal.h0();
        kotlin.jvm.internal.h0 h0Var5 = new kotlin.jvm.internal.h0();
        h0Var5.f292782d = kq.NoTransform;
        boolean zA = com.tencent.mm.app.plugin.k.a();
        com.tencent.mm.ui.chatting.manager.i iVar2 = ui6.f315255c;
        if (zA) {
            if (msg.l2() && msg.e2()) {
                h0Var4.f292782d = msg.c1();
            }
            h0Var5.f292782d = ((cj) ((z1) iVar2.a(z1.class))).p0(msg);
        }
        if (!ui6.B() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) iVar2.a(hx4.g.class))).f187075r || (iT = g9.t((String) h0Var2.f292782d)) == -1) {
            iVar = iVar2;
            h0Var = h0Var5;
        } else {
            Object element = h0Var2.f292782d;
            kotlin.jvm.internal.o.f(element, "element");
            String strSubstring = ((String) element).substring(0, iT);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            h0Var = h0Var5;
            int length = strSubstring.length() - 1;
            int i16 = 0;
            boolean z17 = false;
            while (true) {
                iVar = iVar2;
                if (i16 > length) {
                    break;
                }
                boolean z18 = kotlin.jvm.internal.o.i(strSubstring.charAt(!z17 ? i16 : length), 32) <= 0;
                if (z17) {
                    if (!z18) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z18) {
                    i16++;
                } else {
                    iVar2 = iVar;
                    z17 = true;
                }
                iVar2 = iVar;
            }
            String string = strSubstring.subSequence(i16, length + 1).toString();
            if (string != null && string.length() > 0) {
                h0Var3.f292782d = string;
            }
            Object element2 = h0Var2.f292782d;
            kotlin.jvm.internal.o.f(element2, "element");
            int i17 = iT + 1;
            String strSubstring2 = ((String) element2).substring(i17);
            kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            int length2 = strSubstring2.length() - 1;
            int i18 = 0;
            boolean z19 = false;
            while (i18 <= length2) {
                boolean z26 = kotlin.jvm.internal.o.i(strSubstring2.charAt(!z19 ? i18 : length2), 32) <= 0;
                if (z19) {
                    if (!z26) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z26) {
                    i18++;
                } else {
                    z19 = true;
                }
            }
            h0Var2.f292782d = strSubstring2.subSequence(i18, length2 + 1).toString();
            if (!x8.K0((String) h0Var4.f292782d)) {
                Object obj = h0Var4.f292782d;
                kotlin.jvm.internal.o.d(obj);
                String strSubstring3 = ((String) obj).substring(i17);
                kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
                int length3 = strSubstring3.length() - 1;
                int i19 = 0;
                boolean z27 = false;
                while (i19 <= length3) {
                    boolean z28 = kotlin.jvm.internal.o.i(strSubstring3.charAt(!z27 ? i19 : length3), 32) <= 0;
                    if (z27) {
                        if (!z28) {
                            break;
                        } else {
                            length3--;
                        }
                    } else if (z28) {
                        i19++;
                    } else {
                        z27 = true;
                    }
                }
                h0Var4.f292782d = strSubstring3.subSequence(i19, length3 + 1).toString();
            }
        }
        uiBlocks.c(new p(this, ui6, msg, h0Var3));
        uiBlocks.c(new q(this, ui6, h0Var3, msg));
        boolean z29 = msg.G != null && (msg.u2() || msg.B2());
        uiBlocks.c(new r(msg, ui6, h0Var3));
        boolean zB = ui6.B();
        int iA = vt0.d.a(msg.V0());
        Bundle bundleA = (zB ? j1.f180778g : j1.f180777f).a(iA);
        bundleA.putInt("key_wxa_short_link_launch_chat_type", iA);
        com.tencent.mm.plugin.wallet_core.utils.s.f170948a.a(bundleA, msg);
        Bundle bundleC = dq.c(msg, ui6, (String) h0Var3.f292782d);
        bundleC.putAll(bundleA);
        kotlin.jvm.internal.h0 h0Var6 = new kotlin.jvm.internal.h0();
        boolean z36 = !s9.C(msg);
        boolean z37 = ((com.tencent.mm.feature.emoji.z1) ((j6) bv4.n0.c(j6.class))).da() && s9.d(msg);
        if (z29) {
            if (z29) {
                bundleC.putInt("geta8key_scene", 31);
                if (d3.d4((String) h0Var3.f292782d)) {
                    Activity activityG = ui6.g();
                    String strI = dq.i(ui6.g(), (String) h0Var2.f292782d, msg);
                    String strZ = Z(msg);
                    x90.r rVar = x90.x.f421566i1;
                    h1 h1VarW = com.tencent.mm.pluginsdk.ui.span.a0.w(activityG, z36, 1, bundleC, strZ);
                    h1VarW.f180751e = false;
                    ((x90.v) rVar).a(activityG, h1VarW);
                    spannableStringT = h1VarW.e(strI, iH, true);
                } else {
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Activity activityG2 = ui6.g();
                    String strI2 = dq.i(ui6.g(), (String) h0Var2.f292782d, msg);
                    String strZ2 = Z(msg);
                    x90.r rVar2 = x90.x.f421566i1;
                    ((w90.e) xVar).getClass();
                    spannableStringT = com.tencent.mm.pluginsdk.ui.span.a0.t(activityG2, strI2, iH, 1, bundleC, strZ2, 0, rVar2, z36, z37);
                }
                h0Var6.f292782d = spannableStringT;
            }
            z16 = true;
        } else {
            if (d3.d4((String) h0Var3.f292782d)) {
                Activity activityG3 = ui6.g();
                CharSequence charSequence = (CharSequence) h0Var2.f292782d;
                String strZ3 = Z(msg);
                x90.r rVar3 = x90.x.f421566i1;
                h1 h1VarW2 = com.tencent.mm.pluginsdk.ui.span.a0.w(activityG3, z36, 1, bundleC, strZ3);
                h1VarW2.f180751e = false;
                ((x90.v) rVar3).a(activityG3, h1VarW2);
                spannableStringT2 = h1VarW2.e(charSequence, iH, true);
            } else {
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                Activity activityG4 = ui6.g();
                CharSequence charSequence2 = (CharSequence) h0Var2.f292782d;
                String strZ4 = Z(msg);
                x90.r rVar4 = x90.x.f421566i1;
                ((w90.e) xVar2).getClass();
                spannableStringT2 = com.tencent.mm.pluginsdk.ui.span.a0.t(activityG4, charSequence2, iH, 1, bundleC, strZ4, 0, rVar4, z36, z37);
            }
            h0Var6.f292782d = spannableStringT2;
            tg tgVar = (tg) ((l1) iVar.a(l1.class));
            if (tgVar.f188147m == msg.getMsgId() && tgVar.f188144g && (arrayList = tgVar.f188148n) != null && arrayList.size() > 0) {
                ArrayList arrayList2 = tgVar.f188148n;
                kotlin.jvm.internal.o.f(arrayList2, "getHighlightKeywordList(...)");
                CharSequence charSequence3 = (CharSequence) h0Var6.f292782d;
                fs2.g gVar = fs2.g.Background;
                int i26 = com.tencent.mm.plugin.fts.ui.c.f129710b;
                fs2.i iVarE = fs2.i.e(charSequence3, x8.c1(arrayList2, " "), false, false);
                iVarE.f233070e = gVar;
                iVarE.f233071f = i26;
                uiBlocks.c(new s(es2.q.d(iVarE)));
                z16 = false;
            } else {
                z16 = true;
            }
            SpannableString spannableString = (SpannableString) h0Var6.f292782d;
            x0[] x0VarArr = (x0[]) spannableString.getSpans(0, spannableString.length(), x0.class);
            kotlin.jvm.internal.o.d(x0VarArr);
            int length4 = x0VarArr.length;
            int i27 = 0;
            while (true) {
                if (i27 >= length4) {
                    break;
                }
                if (x0VarArr[i27].getType() == 44) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 7, "");
                    break;
                }
                i27++;
            }
        }
        Object obj2 = h0Var6.f292782d;
        if (obj2 != null) {
            SpannableString spannableString2 = (SpannableString) obj2;
            uiBlocks.c(new t((x0[]) spannableString2.getSpans(0, spannableString2.length(), x0.class), h0Var6, h0Var2));
        }
        if (z16) {
            uiBlocks.c(new e(ui6, msg, h0Var6));
        }
        if (gx2.g.G(msg)) {
            uiBlocks.c(new g(ui6));
        } else {
            uiBlocks.c(h.f368460d);
        }
        kotlin.jvm.internal.h0 h0Var7 = new kotlin.jvm.internal.h0();
        if (msg.u2() || msg.B2()) {
            h0Var7.f292782d = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(msg.V0(), true);
        }
        uiBlocks.c(new i(msg, h0Var7, ui6));
        uiBlocks.c(j.f368466d);
        uiBlocks.c(new k(this, msg));
        uiBlocks.c(new l(ui6, s9.j(msg), h0Var6, z36));
        uiBlocks.c(new m(ui6, msg, this, s9.z(msg), s9.x(msg), s9.w(msg), bundleC, h0Var4, h0Var));
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(com.tencent.mm.ui.chatting.viewitems.g0 tag, nx4.c ui6, i8 msg, String str) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        d(ui6, msg, str, new w0(new s0((cq) tag)));
    }
}
