package com.tencent.mm.ui.chatting.component;

import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageButton;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

@ym.c(exportInterface = hx4.v.class)
/* loaded from: classes7.dex */
class u3 extends a implements hx4.v {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        com.tencent.mm.pluginsdk.ui.chat.y yVar;
        vv2.r3 r3Var;
        if (s()) {
            hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(this.f186947d.r());
            ArrayList<com.tencent.mm.pluginsdk.ui.chat.x> arrayList = null;
            if (mVarGa == null) {
                com.tencent.mm.sdk.platformtools.m2.e("GameLife.ChattingComponent", "self contact get failed!", null);
            } else {
                ChatFooter chatFooter = ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e;
                if (chatFooter != null) {
                    d55.g gVar = (d55.g) this.f186947d.c(R.id.bkk);
                    gVar.b(((com.tencent.mm.plugin.websearch.t0) bv4.n0.c(com.tencent.mm.plugin.websearch.t0.class)).Ka());
                    gVar.addOnLayoutChangeListener(new r3(this, gVar, mVarGa, chatFooter));
                }
            }
            ChatFooter chatFooter2 = ((n8) ((hx4.k0) this.f186947d.f315255c.a(hx4.k0.class))).f187816e;
            if (chatFooter2 != null) {
                vv2.m mVarH = com.tencent.mm.plugin.game.commlib.i.h();
                if (mVarH != null) {
                    String strFa = ((ow2.h) ((dw2.e0) bv4.n0.c(dw2.e0.class))).fa(this.f186947d.v());
                    if (!TextUtils.isEmpty(strFa)) {
                        LinkedList linkedList = mVarH.f386601d;
                        ArrayList<com.tencent.mm.pluginsdk.ui.chat.x> arrayList2 = new ArrayList<>(linkedList.size());
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            vv2.i iVar = (vv2.i) it.next();
                            if (iVar.f386479g != 0) {
                                com.tencent.mm.pluginsdk.ui.chat.x xVar = new com.tencent.mm.pluginsdk.ui.chat.x();
                                xVar.Z1 = iVar.f386477e;
                                xVar.f180301a2 = iVar.f386478f ? 1 : 0;
                                int i16 = iVar.f386479g;
                                xVar.f180302b2 = i16 == 1 ? 1 : 2;
                                if (i16 == 1 && (r3Var = iVar.f386480h) != null) {
                                    xVar.f180304d2 = r3Var.f386718d;
                                    String str = r3Var.f386719e;
                                    String strR = this.f186947d.r();
                                    if (strR != null) {
                                        String str2 = String.format("from_username=%s&to_username=%s", eo.r0.a(strR), eo.r0.a(strFa));
                                        if (TextUtils.isEmpty(str)) {
                                            str = "?" + str2;
                                        } else if (!str.contains("?")) {
                                            str = String.format("%s?%s", str, str2);
                                        } else if (str.endsWith("?")) {
                                            str = str + str2;
                                        } else {
                                            str = String.format("%s&%s", str, str2);
                                        }
                                    }
                                    xVar.f180306f2 = str;
                                    xVar.f180307g2 = String.valueOf(iVar.f386480h.f386720f);
                                } else if (i16 == 2) {
                                    String string = iVar.f386481i;
                                    String strR2 = this.f186947d.r();
                                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string) && strR2 != null) {
                                        Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                                        builderBuildUpon.appendQueryParameter("from_username", strR2);
                                        builderBuildUpon.appendQueryParameter("to_username", strFa);
                                        string = builderBuildUpon.build().toString();
                                    }
                                    xVar.f180308h2 = string;
                                    xVar.f180319s2 = iVar.f386486q;
                                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string) && xVar.f180319s2 != 0) {
                                        com.tencent.mm.plugin.game.luggage.p1.e(com.tencent.mm.plugin.game.luggage.s1.class, xVar.f180308h2, null);
                                    }
                                }
                                Iterator it5 = iVar.f386482m.iterator();
                                while (it5.hasNext()) {
                                    vv2.f0 f0Var = (vv2.f0) it5.next();
                                    String str3 = f0Var.f386383f;
                                    if (str3 != null) {
                                        yVar = new com.tencent.mm.pluginsdk.ui.chat.y();
                                        yVar.f180331a = f0Var.f386381d;
                                        yVar.f180332b = f0Var.f386382e;
                                        switch (str3) {
                                            case "en":
                                                xVar.f180312l2 = yVar;
                                                break;
                                            case "zh_CN":
                                                xVar.f180309i2 = yVar;
                                                break;
                                            case "zh_HK":
                                                xVar.f180310j2 = yVar;
                                                break;
                                            case "zh_TW":
                                                xVar.f180311k2 = yVar;
                                                break;
                                        }
                                    }
                                }
                                xVar.f180313m2 = iVar.f386483n;
                                xVar.f180314n2 = iVar.f386484o;
                                xVar.f180316p2 = 56;
                                xVar.f180315o2 = 56;
                                xVar.f180320t2 = new s3(this, iVar);
                                com.tencent.mm.sdk.platformtools.m2.j("GameLife.ChattingComponent", "add AppPanel: enter_id[%s] red_dot[%d] appid[%s] url[%s] title[%s] type[%d]", xVar.Z1, Integer.valueOf(xVar.f180301a2), xVar.f180304d2, xVar.f180308h2, xVar.f180309i2.f180331a, Integer.valueOf(iVar.f386476d));
                                arrayList2.add(xVar);
                            }
                        }
                        arrayList = arrayList2;
                    }
                }
                chatFooter2.setAppPanelUnCertainEnterArrayList(arrayList);
                ImageButton imageButton = chatFooter2.f179777w;
                if (imageButton != null && imageButton.getVisibility() == 0) {
                    chatFooter2.Q0(true);
                }
            }
            ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).da(this.f186947d.v());
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v())) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).p(new t3(this, this.f186947d.t()));
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        if (s()) {
            ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).da(this.f186947d.v());
            com.tencent.mm.plugin.game.luggage.p1.b();
        }
    }

    @Override // hx4.v
    public boolean s() {
        return com.tencent.mm.storage.d3.T3(this.f186947d.v());
    }
}
