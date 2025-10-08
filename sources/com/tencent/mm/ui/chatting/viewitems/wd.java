package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;

/* loaded from: classes7.dex */
public abstract class wd {
    public static com.tencent.mm.storage.i8 a(com.tencent.mm.storage.i8 i8Var, MsgQuoteItem msgQuoteItem) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "getFixQuoteMsgInfo,quotedMsg is null!", null);
            return null;
        }
        if (i8Var.getMsgId() == 0) {
            i8Var = new com.tencent.mm.storage.i8();
            i8Var.setType(msgQuoteItem.f140681d);
            i8Var.v1(msgQuoteItem.f140682e);
            i8Var.G1(msgQuoteItem.f140683f);
            i8Var.r3(msgQuoteItem.f140686i);
            i8Var.g1(msgQuoteItem.f140687m);
            if (com.tencent.mm.sdk.platformtools.x8.D0(msgQuoteItem.f140684g, nt0.w1.s())) {
                i8Var.p1(1);
            }
            if (msgQuoteItem.f140689o == 1) {
                i8Var.f183489f2 = 1;
            }
        }
        return i8Var;
    }

    public static com.tencent.mm.storage.i8 b(boolean z16, String str, long j16, String str2, MsgQuoteItem msgQuoteItem, String str3) {
        if (msgQuoteItem == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "msgQuoteItem is null!", null);
            return null;
        }
        com.tencent.mm.storage.i8 i8VarS1 = sn0.g0.S1(str2, j16);
        if (i8VarS1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "msg is null!", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "getQuoteMsgInfo %s msgId:%s msgSvrId:%s msgTaker:%s MsgQuoteItem(type:%s svrid:%s content:%s)", str3, Long.valueOf(j16), Long.valueOf(i8VarS1.P0()), i8VarS1.V0(), Integer.valueOf(msgQuoteItem.f140681d), Long.valueOf(msgQuoteItem.f140682e), com.tencent.mm.sdk.platformtools.x8.G1(msgQuoteItem.f140687m));
        if (com.tencent.mm.sdk.platformtools.x8.K0(msgQuoteItem.f140683f)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "msgQuoteItem.fromusr is null!(1)", null);
            rn0.q qVarU = rn0.q.u(i8VarS1.X1());
            if (qVarU != null && (msgQuoteItem = qVarU.f347482t2) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "msgQuoteItem is null in content", null);
                return null;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(msgQuoteItem.f140683f)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "msgQuoteItem.fromusr is null!(2)", null);
            return null;
        }
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        if (msgQuoteItem.f140682e != 0) {
            i8Var = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(msgQuoteItem.f140683f, msgQuoteItem.f140682e);
        }
        if (!TextUtils.isEmpty(str) && i8Var.getMsgId() == 0 && !TextUtils.isEmpty(msgQuoteItem.f140686i)) {
            long jR = nt0.s9.r(msgQuoteItem.f140686i);
            if (jR != -1 && jR != 0) {
                com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(str, jR);
                if (i8VarH2.getMsgId() != 0) {
                    i8Var = i8VarH2;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "getQuoteMsgInfo found quotedMsg: local id:%s,msg svr id:%s,msg talker: %s,msg createTime:%s", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.P0()), i8Var.V0(), Long.valueOf(i8Var.getCreateTime()));
        return i8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:490:0x02f5, code lost:
    
        if (com.tencent.mm.ui.chatting.viewitems.h2.a0(r5, r33, r15, r41) == false) goto L510;
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x049d, code lost:
    
        if (r6 == false) goto L555;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:440:0x01ed. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:442:0x01f3. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:444:0x01f8. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x058b A[Catch: Exception -> 0x0621, TryCatch #2 {Exception -> 0x0621, blocks: (B:588:0x056d, B:592:0x0587, B:594:0x058f, B:596:0x059b, B:597:0x05a7, B:599:0x05c7, B:602:0x05ce, B:604:0x05dc, B:593:0x058b), top: B:724:0x056d }] */
    /* JADX WARN: Removed duplicated region for block: B:596:0x059b A[Catch: Exception -> 0x0621, TryCatch #2 {Exception -> 0x0621, blocks: (B:588:0x056d, B:592:0x0587, B:594:0x058f, B:596:0x059b, B:597:0x05a7, B:599:0x05c7, B:602:0x05ce, B:604:0x05dc, B:593:0x058b), top: B:724:0x056d }] */
    /* JADX WARN: Removed duplicated region for block: B:603:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:653:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x089f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(nx4.c r33, com.tencent.mm.ui.chatting.viewitems.g0 r34, android.view.View r35, long r36, java.lang.String r38, com.tencent.mm.plugin.msgquote.model.MsgQuoteItem r39, com.tencent.mm.ui.chatting.viewitems.vd r40, com.tencent.mm.ui.chatting.viewitems.ss r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2652
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.wd.c(nx4.c, com.tencent.mm.ui.chatting.viewitems.g0, android.view.View, long, java.lang.String, com.tencent.mm.plugin.msgquote.model.MsgQuoteItem, com.tencent.mm.ui.chatting.viewitems.vd, com.tencent.mm.ui.chatting.viewitems.ss):void");
    }

    public static void d(nx4.c cVar, g0 g0Var, a0 a0Var, View view, long j16, String str, MsgQuoteItem msgQuoteItem) throws Throwable {
        c(cVar, g0Var, view, j16, str, msgQuoteItem, new vd(), new ss(a0Var, ""));
    }

    public static void e(nx4.c cVar, a0 a0Var, com.tencent.mm.storage.i8 i8Var, View view, long j16, String str, MsgQuoteItem msgQuoteItem, lw.l0 l0Var) throws Resources.NotFoundException {
        com.tencent.mm.storage.i8 i8VarB = b(cVar.B(), cVar.v(), j16, str, msgQuoteItem, "handleQuoteMsgClick");
        if (i8VarB == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "handleItemClickToPositionEvent,quotedMsg is null!", null);
            return;
        }
        if (i8VarB.getMsgId() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "handleItemClickToPositionEvent,show toast", null);
            lw.k0 k0Var = l0Var == lw.l0.f301144d ? lw.k0.f301134m : lw.k0.f301133i;
            switch (msgQuoteItem.f140681d) {
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                case 1048625:
                case 419430449:
                case 436207665:
                case 754974769:
                case 771751985:
                case 805306417:
                case 822083633:
                case 855638065:
                case 939524145:
                case 973078577:
                case 974127153:
                case 975175729:
                case 976224305:
                case 978321457:
                case 979370033:
                case 1040187441:
                case 1090519089:
                case 1157627953:
                case 1174405169:
                case 1224736817:
                case 1241514033:
                    rn0.q qVarU = rn0.q.u(i8VarB.j());
                    if (qVarU == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "appMsgContent is null", null);
                        break;
                    } else {
                        ((l73.q) ((lw.f0) bv4.n0.c(lw.f0.class))).ma(k0Var, msgQuoteItem, Integer.valueOf(qVarU.f347435i), cVar.v());
                        break;
                    }
                default:
                    ((l73.q) ((lw.f0) bv4.n0.c(lw.f0.class))).ma(k0Var, msgQuoteItem, 0, cVar.v());
                    break;
            }
            tw4.u7.makeText(view.getContext(), R.string.b5a, 0).show();
            return;
        }
        lw.k0 k0Var2 = l0Var == lw.l0.f301145e ? lw.k0.f301138q : lw.k0.f301131g;
        lw.m0 m0Var = a0Var == null ? lw.m0.f301147e : lw.m0.f301148f;
        int positionForView = cVar.o().getPositionForView(view);
        nt0.n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_POSITION_AT_CHATRECORD_FIRST_IN_BOOLEAN, Boolean.TRUE);
        int iB = is4.a.b(cVar.g(), 120);
        wn4.d dVarB = ae.b(msgQuoteItem.f140692r, i8VarB, cVar.g());
        com.tencent.mm.ui.chatting.manager.i iVar = cVar.f315255c;
        ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) iVar.a(hx4.w.class))).P0(i8VarB.V0(), i8VarB.getMsgId(), false, true, true, iB, true, hy4.m.ACTION_POSITION, dVarB);
        com.tencent.mm.ui.chatting.component.n8 n8Var = (com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) iVar.a(hx4.k0.class));
        n8Var.getClass();
        try {
            if (n8Var.f187816e.o0()) {
                n8Var.f187816e.setBottomPanelVisibility(8);
            }
        } catch (Exception unused) {
        }
        new com.tencent.mm.sdk.platformtools.q3().postDelayed(new rd(cVar, i8VarB, msgQuoteItem, i8Var, positionForView), 500L);
        ((l73.q) ((lw.f0) bv4.n0.c(lw.f0.class))).sa(k0Var2, m0Var, msgQuoteItem, cVar.v());
    }
}
