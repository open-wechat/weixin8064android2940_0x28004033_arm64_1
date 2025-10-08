package com.tencent.mm.ui.conversation;

import android.os.Message;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m4 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f194964a;

    public m4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI) {
        this.f194964a = enterpriseConversationFmUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        long j16;
        long j17;
        String str;
        bu0.c cVar;
        bu0.m mVarX0;
        int i16;
        if (message != null) {
            boolean z16 = true;
            if (message.what == 1) {
                EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f194964a;
                if (enterpriseConversationFmUI.thisActivity() == null || enterpriseConversationFmUI.thisActivity().isFinishing()) {
                    return;
                }
                int count = enterpriseConversationFmUI.f194410i.getCount();
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                int i17 = 0;
                int i18 = 0;
                int iG1 = 0;
                int i19 = 0;
                int i26 = 0;
                while (i17 < count) {
                    p7 item = enterpriseConversationFmUI.f194410i.getItem(i17);
                    com.tencent.mm.storage.p3 p3Var = item == null ? null : item.f195086c;
                    if (p3Var == null) {
                        p7 item2 = enterpriseConversationFmUI.f194410i.getItem(i17);
                        cu0.b bVar = item2 == null ? null : item2.f195087d;
                        if (bVar != null && (i16 = bVar.field_unReadCount) > 0) {
                            i18 += i16;
                        }
                    } else {
                        String strL1 = p3Var.l1();
                        if (strL1 != null) {
                            if (nt0.b2.H(strL1) && bu0.z.h(strL1)) {
                                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strL1, z16);
                                boolean zM = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(strL1);
                                boolean z17 = (d3VarN == null || (d3VarN.getType() & 2048) == 0) ? false : true;
                                if (z17 && !zM) {
                                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().U(strL1);
                                } else if (!z17 && zM) {
                                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().X(strL1);
                                }
                                if (bu0.z.k(strL1)) {
                                    linkedList2.add(strL1);
                                }
                                if (p3Var.g1() > 0) {
                                    if (nt0.b2.O(strL1)) {
                                        i26++;
                                    } else {
                                        i19++;
                                        iG1 += p3Var.g1();
                                    }
                                }
                            } else {
                                linkedList.add(strL1);
                            }
                        }
                    }
                    i17++;
                    z16 = true;
                }
                bu0.m mVarX02 = bu0.x2.Ia().x0(enterpriseConversationFmUI.f194412n);
                int i27 = mVarX02 != null ? mVarX02.field_qyUin : 0;
                long j18 = mVarX02 != null ? mVarX02.field_wwCorpId : 0L;
                if (mVarX02 != null) {
                    j16 = j18;
                    j17 = mVarX02.field_wwUserVid;
                } else {
                    j16 = j18;
                    j17 = 0;
                }
                int i28 = (com.tencent.mm.sdk.platformtools.x8.K0(enterpriseConversationFmUI.f194420v) || (mVarX0 = bu0.x2.Ia().x0(enterpriseConversationFmUI.f194420v)) == null) ? 0 : mVarX0.field_qyUin;
                int i29 = iG1 + i18;
                enterpriseConversationFmUI.setUnread(i29, false);
                if (i29 > 0) {
                    enterpriseConversationFmUI.setMMTitle(enterpriseConversationFmUI.f194405d + "(" + i29 + ")");
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnterpriseConversationUI", "redNumSum:%s, redBizChatNumSum:%s", Integer.valueOf(iG1), Integer.valueOf(i18));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12892, enterpriseConversationFmUI.f194412n, Integer.valueOf(enterpriseConversationFmUI.f194421w), Integer.valueOf(count), "", Integer.valueOf(enterpriseConversationFmUI.f194418t), Integer.valueOf(iG1), Integer.valueOf(i26), Integer.valueOf(i19), Long.valueOf(enterpriseConversationFmUI.f194419u), Integer.valueOf(i28), Integer.valueOf(i27), Long.valueOf(j16), Long.valueOf(j17));
                if (linkedList.size() > 0) {
                    ((com.tencent.mm.storage.q3) nt0.n8.b().s()).m(linkedList);
                    enterpriseConversationFmUI.f194410i.q();
                }
                if (bu0.x2.da().c(enterpriseConversationFmUI.f194412n, null)) {
                    bu0.x2.Ia().g1(enterpriseConversationFmUI.f194412n, null);
                }
                bu0.d dVarDa = bu0.x2.da();
                if (enterpriseConversationFmUI.f194411m == null) {
                    String strM1 = bu0.x2.Ka().m1(enterpriseConversationFmUI.f194412n);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strM1)) {
                        strM1 = "";
                    }
                    enterpriseConversationFmUI.f194411m = strM1;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(enterpriseConversationFmUI.f194411m)) {
                    cVar = null;
                    str = null;
                } else {
                    str = enterpriseConversationFmUI.f194411m;
                    cVar = null;
                }
                dVarDa.c(str, cVar);
                if (linkedList2.size() > 0) {
                    for (int i36 = 0; i36 < linkedList2.size(); i36++) {
                        bu0.x2.da().c((String) linkedList2.get(i36), cVar);
                    }
                }
            }
        }
    }
}
