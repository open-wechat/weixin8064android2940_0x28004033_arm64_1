package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class a9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f186977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n8 f186978e;

    public a9(n8 n8Var, String str) {
        this.f186978e = n8Var;
        this.f186977d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        com.tencent.mm.storage.e2 e2VarG0;
        String str = this.f186977d;
        n8 n8Var = this.f186978e;
        try {
            boolean z17 = v55.c1.f378898a.i(v55.y.RepairerConfig_Pay_UnionTransfer_Int, 0) == 1;
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("AssociatechatroomPayTransferEntranceGrayscaleStatus", 0);
            if (z17) {
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str)) == null) {
                z16 = false;
            } else {
                z16 = (e2VarG0.field_chatroomStatus & 134217728) > 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "chatroom openIM grey:%s showTransferEntry:%b ChatroomStatus:%s", Integer.valueOf(iB), Boolean.valueOf(z16), Integer.valueOf(e2VarG0.field_chatroomStatus));
            }
            if (iB == 1) {
                if (z16) {
                    return;
                }
                n8Var.f187816e.R(14);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "chatroom openIM disableServiceRemittance, grey is 1, but showTransferEntry false", null);
                return;
            }
            if (iB != 2) {
                n8Var.f187816e.R(16);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "chatroom openIM disableServiceRemittance, close", null);
                return;
            }
            boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_union_transfer_chatroom, 0) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "chatroom openIM grey is 2, abtest: %s showTransferEntry: %s", Boolean.valueOf(z18), Boolean.valueOf(z16));
            if (!z18 && !z16) {
                n8Var.f187816e.R(15);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.FootComponent", "chatroom openIM disableServiceRemittance, grey is 2, but showTransferEntry and abtest is false", null);
            }
        } catch (Exception e16) {
            n8Var.f187816e.R(17);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.FootComponent", e16, "", new Object[0]);
        }
    }
}
