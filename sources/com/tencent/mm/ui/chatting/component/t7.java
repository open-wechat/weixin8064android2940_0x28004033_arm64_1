package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ct4;
import wq4.dt4;

@ym.c(exportInterface = hx4.g0.class)
/* loaded from: classes7.dex */
public class t7 extends a implements hx4.g0 {

    /* renamed from: e */
    public final IListener f188102e = new EmojiComponent$1(this, com.tencent.mm.app.b0.f50648d);

    /* renamed from: f */
    public vt4.b f188103f;

    public static EmojiInfo i0(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.F2()) {
            return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).M(i8Var);
        }
        com.tencent.mm.storage.c4 c4Var = new com.tencent.mm.storage.c4(i8Var.j());
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            qVarU = new rn0.q();
            qVarU.f347463p = c4Var.f183300d;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347463p) || qVarU.f347463p.equals("-1")) {
            return null;
        }
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(qVarU.f347463p);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.EmojiComponent", "[onChattingEnterAnimEnd]", null);
        this.f188102e.alive();
        ((rd5.t0) rd5.t0.f344539d).g(new p7(this));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.EmojiComponent", "[onComponentUnInstall]", null);
        this.f188102e.dead();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.EmojiComponent", "[onChattingExitAnimStart]", null);
        this.f188102e.dead();
    }

    @Override // ym.d
    public void O(Configuration configuration) {
        vt4.b bVar = this.f188103f;
        if (bVar == null || !bVar.isShowing()) {
            return;
        }
        this.f188103f.dismiss();
        this.f188103f = null;
    }

    public boolean j0(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Resources.NotFoundException {
        String strK;
        EmojiInfo emojiInfoI0;
        boolean z16;
        EmojiInfo emojiInfoN;
        EmojiInfo emojiInfoN2;
        EmojiInfo emojiInfoI02;
        LinkedList linkedList;
        EmojiInfo emojiInfoI03;
        rn0.q qVarU;
        int itemId = menuItem.getItemId();
        if (itemId == 103) {
            return k0(i8Var);
        }
        strK = "";
        if (itemId == 104) {
            if ((i8Var.F2() || i8Var.p2()) && (emojiInfoI0 = i0(i8Var)) != null) {
                String strV0 = i8Var.V0();
                if (com.tencent.mm.storage.d3.E4(strV0)) {
                    strV0 = nt0.g9.s(i8Var.j());
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(12789, 3, emojiInfoI0.getMd5(), 0, emojiInfoI0.field_designerID, emojiInfoI0.field_groupId, "", "", "", "", "", emojiInfoI0.field_activityid);
                ((n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e.f0(true);
                lq.n nVar = new lq.n(cVar.g(), (ViewGroup) cVar.g().findViewById(R.id.bki), strV0, emojiInfoI0);
                bq.v vVar = bq.v.f17352a;
                vVar.a(false);
                boolean z17 = vVar.c().getBoolean("custom_full", false);
                String str = nVar.f299214d;
                EmojiInfo emojiInfo = nVar.f299213c;
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "addToCustom. over max size.", null);
                    tw4.e1.j(nVar.f299211a, R.string.c0g, R.string.tj, R.string.byz, R.string.sg, new lq.j(nVar), lq.k.f299207d);
                    g0Var.c(10431, 0, emojiInfo.getMd5(), emojiInfo.field_designerID, emojiInfo.field_groupId, 1, 1, Integer.valueOf(emojiInfo.field_size), nVar.f299212b, emojiInfo.field_activityid);
                } else {
                    Activity activity = nVar.f299211a;
                    if (com.tencent.mm.sdk.platformtools.w4.s(activity)) {
                        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
                        Iterator it = ((ArrayList) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).da().c().K1(false)).iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z16 = false;
                                break;
                            }
                            if (((EmojiInfo) it.next()).getMd5().equals(emojiInfo.getMd5())) {
                                z16 = true;
                                break;
                            }
                        }
                        Runnable runnable = nVar.f299217g;
                        if (z16) {
                            ah0.v.U(100L, runnable);
                            com.tencent.mm.sdk.platformtools.m2.j(str, "doMoveToTop " + emojiInfo.getMd5(), null);
                            String md52 = emojiInfo.getMd5();
                            kotlin.jvm.internal.o.f(md52, "getMd5(...)");
                            nVar.f299218h = new du1.g(0, 3, ph5.b0.c(md52), null);
                            lq.h hVar = new lq.h(nVar);
                            com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                            Integer num = nVar.f299218h != null ? 698 : null;
                            kotlin.jvm.internal.o.d(num);
                            s1Var.a(num.intValue(), hVar);
                            rg0.j1.n().f345592b.g(nVar.f299218h);
                        } else {
                            ah0.v.U(300L, runnable);
                            new lq.e(activity, emojiInfo, null, new lq.g(nVar));
                        }
                    } else {
                        tw4.e1.r(activity, activity.getString(R.string.wu), "");
                    }
                }
            }
            return true;
        }
        if (itemId == 128) {
            if (!i8Var.F2()) {
                String str2 = new com.tencent.mm.storage.c4(i8Var.j()).f183300d;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && !str2.equals("-1")) {
                    emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(str2);
                }
                return true;
            }
            emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).M(i8Var);
            if (emojiInfoN != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12789, 2, emojiInfoN.getMd5(), 0, emojiInfoN.field_designerID, emojiInfoN.field_groupId, "", "", "", "", "", emojiInfoN.field_activityid);
            }
            String str3 = emojiInfoN == null ? "" : emojiInfoN.field_groupId;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                hu1.a0 a0Var = new hu1.a0(str3 != null ? str3 : "", null, null);
                a0Var.f383223f = 3;
                a0Var.f383170a = 16;
                hu1.r.f265228a.a(cVar.g(), a0Var);
            }
            return true;
        }
        if (itemId == 135) {
            EmojiInfo emojiInfoI04 = i0(i8Var);
            if (emojiInfoI04 != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12789, 5, emojiInfoI04.getMd5(), 0, emojiInfoI04.field_designerID, emojiInfoI04.field_groupId, "", "", "", "", "", emojiInfoI04.field_activityid);
                new lq.e(cVar.g(), emojiInfoI04, null, new s7(com.tencent.mm.ui.widget.dialog.r3.g(cVar.g(), cVar.g().getString(R.string.ggc), false, 0, null), cVar, emojiInfoI04));
            }
            return true;
        }
        String str4 = "MicroMsg.ChattingUI.EmojiComponent";
        switch (itemId) {
            case 113:
                if (i8Var.F2() || i8Var.p2()) {
                    if (i8Var.F2()) {
                        emojiInfoN2 = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).M(i8Var);
                    } else {
                        rn0.q qVarU2 = rn0.q.u(i8Var.X1());
                        emojiInfoN2 = qVarU2 != null ? ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(qVarU2.f347463p) : null;
                        Object[] objArr = new Object[1];
                        objArr[0] = Boolean.valueOf(emojiInfoN2 != null);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.EmojiComponent", "longCLickRetransmitEmoji: emoji from xml %s", objArr);
                        if (emojiInfoN2 == null) {
                            String str5 = new com.tencent.mm.storage.c4(i8Var.j()).f183300d;
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(str5) && !str5.equals("-1")) {
                                emojiInfoN2 = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(str5);
                            }
                            Object[] objArr2 = new Object[1];
                            objArr2[0] = Boolean.valueOf(emojiInfoN2 != null);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.EmojiComponent", "longCLickRetransmitEmoji: emoji from content %s", objArr2);
                        }
                    }
                    q7 q7Var = new q7(i8Var, cVar);
                    if (emojiInfoN2 == null) {
                        if (i8Var.p2()) {
                            q7Var.run();
                            break;
                        }
                    } else {
                        q7Var.run();
                        String strV = cVar.v();
                        if (com.tencent.mm.storage.d3.E4(strV)) {
                            strV = nt0.g9.s(i8Var.j());
                        }
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12789, 1, emojiInfoN2.getMd5(), 0, emojiInfoN2.field_designerID, emojiInfoN2.field_groupId, strV, "", "", "", emojiInfoN2.field_activityid);
                        break;
                    }
                }
                break;
            case 114:
                if (i8Var.F2() || i8Var.p2()) {
                    com.tencent.mm.ui.chatting.ac.c(i8Var, cVar.g());
                    break;
                }
                break;
            case 115:
                if ((i8Var.F2() || i8Var.p2()) && (emojiInfoI02 = i0(i8Var)) != null) {
                    RelatedEmoticonActionStruct relatedEmoticonActionStruct = new RelatedEmoticonActionStruct();
                    relatedEmoticonActionStruct.f57034d = ut4.c.f375640a;
                    relatedEmoticonActionStruct.f57035e = 2L;
                    relatedEmoticonActionStruct.r(emojiInfoI02.field_groupId);
                    relatedEmoticonActionStruct.q(emojiInfoI02.getMd5());
                    relatedEmoticonActionStruct.p(ut4.c.f375642c);
                    relatedEmoticonActionStruct.k();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1257L, 2L);
                    com.tencent.mm.ui.chatting.adapter.k kVar = (com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class));
                    int count = kVar.getCount() - 1;
                    dt4 dt4Var = new dt4();
                    int i16 = count;
                    while (true) {
                        linkedList = dt4Var.f397623d;
                        if (i16 >= 0 && linkedList.size() <= 20) {
                            ct4 ct4Var = new ct4();
                            com.tencent.mm.storage.i8 item = kVar.getItem(i16);
                            ct4Var.f396758d = item.getType();
                            ct4Var.f396759e = rn0.u.a(item);
                            try {
                            } catch (Exception e16) {
                                com.tencent.mm.sdk.platformtools.m2.o("AppMessageHelper", "", e16);
                            }
                            int i17 = (!item.n2() || (qVarU = rn0.q.u(item.X1())) == null || TextUtils.isEmpty(qVarU.f347461o1)) ? 0 : Integer.parseInt(qVarU.f347461o1);
                            ct4Var.f396760f = i17;
                            String str6 = str4;
                            ct4Var.f396762h = item.getCreateTime();
                            ct4Var.f396763i = item.J0();
                            if (item.F2() && (emojiInfoI03 = i0(item)) != null) {
                                String str7 = emojiInfoI03.field_md5;
                                ct4Var.f396761g = str7;
                                if (str7.equals(emojiInfoI02.field_md5)) {
                                    ct4Var.f396765n = 1;
                                    ct4Var.f396764m = emojiInfoI03.field_lensId;
                                }
                            }
                            i16--;
                            linkedList.add(ct4Var);
                            str4 = str6;
                        }
                    }
                    String str8 = str4;
                    com.tencent.mm.sdk.platformtools.m2.j(str8, " add ctxs size:%d", Integer.valueOf(linkedList.size()));
                    com.tencent.mm.ui.chatting.r7 r7Var = new com.tencent.mm.ui.chatting.r7(cVar, cVar.s(), cVar.v());
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_emoticon_liteapp, 0) != 1) {
                        ChatFooter chatFooter = ((n8) ((hx4.k0) cVar.f315255c.a(hx4.k0.class))).f187816e;
                        int currentScrollHeight = chatFooter.getCurrentScrollHeight();
                        chatFooter.I0(vj.y9.a(cVar.g()), true, 0, 0);
                        boolean z18 = chatFooter.O1 == 1;
                        try {
                            SimilarEmojiQueryModel similarEmojiQueryModel = new SimilarEmojiQueryModel("", emojiInfoI02.field_md5, cVar.v(), ut4.c.f375640a, 3, cVar.v(), com.tencent.mm.protobuf.g.b(dt4Var.toByteArray()), null, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_sos_emoji, true), r7Var);
                            if (z18) {
                                chatFooter.setIgnoreScroll(Boolean.TRUE);
                                chatFooter.h0();
                            }
                            this.f188103f = null;
                            vt4.b bVar = new vt4.b(cVar.g(), similarEmojiQueryModel, new r7(this, z18, chatFooter, currentScrollHeight));
                            this.f188103f = bVar;
                            Window window = bVar.getWindow();
                            if (window != null) {
                                window.setDimAmount(0.0f);
                                window.setFlags(131072, 131072);
                                window.setSoftInputMode(48);
                            }
                            this.f188103f.show();
                            break;
                        } catch (IOException unused) {
                            com.tencent.mm.sdk.platformtools.m2.j(str8, "SimilarEmojiQueryModel make error", null);
                            break;
                        }
                    } else {
                        tt4.a.f367003a = null;
                        int i18 = ChatFooterPanel.f179466e;
                        tt4.d dVar = new tt4.d(1);
                        tt4.a.f367003a = dVar;
                        dVar.f255247d = r7Var;
                        vj.x xVar = new vj.x();
                        xVar.f383067h = 59;
                        xVar.f383170a = 28;
                        if (((oq.m) bv4.n0.c(oq.m.class)) != null) {
                            strK = es2.n.k(78);
                            kotlin.jvm.internal.o.f(strK, "getUnsignedMd5UInt(...)");
                        }
                        xVar.f383069j = strK;
                        String md53 = emojiInfoI02.getMd5();
                        kotlin.jvm.internal.o.g(md53, "<set-?>");
                        xVar.f383070k = md53;
                        String str9 = emojiInfoI02.field_aeskey;
                        kotlin.jvm.internal.o.g(str9, "<set-?>");
                        xVar.f383071l = str9;
                        String str10 = emojiInfoI02.field_encrypturl;
                        kotlin.jvm.internal.o.g(str10, "<set-?>");
                        xVar.f383072m = str10;
                        String strV02 = i8Var.V0();
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(strV02)) {
                            kotlin.jvm.internal.o.g(strV02, "<set-?>");
                            xVar.f383068i = strV02;
                        }
                        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
                        if (p6Var != null) {
                            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(cVar.g(), xVar);
                            break;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e(str8, "unable to get emoticon liteapp feature service", null);
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    public boolean k0(com.tencent.mm.storage.i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.EmojiComponent", "[resendEmoji] %d", Long.valueOf(i8Var.getMsgId()));
        if (i8Var.F2()) {
            if (nt0.n8.b().F()) {
                if (!this.f186947d.v().equals("medianote")) {
                    ((lv0.b0) nt0.n8.b().x()).f(new lv0.n(i8Var.V0(), i8Var.P0()));
                }
                com.tencent.mm.ui.chatting.fb.c(i8Var);
            } else {
                tw4.u7.k(this.f186947d.g(), this.f186947d.f315264l.getContentView());
            }
            return true;
        }
        if (!i8Var.p2()) {
            return false;
        }
        if (!this.f186947d.v().equals("medianote")) {
            ((lv0.b0) nt0.n8.b().x()).f(new lv0.n(i8Var.V0(), i8Var.P0()));
        }
        com.tencent.mm.ui.chatting.fb.a(i8Var);
        this.f186947d.H(true);
        return true;
    }
}
