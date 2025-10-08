package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class i0 implements Runnable, com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ AllRemindMsgUI f195729d;

    public i0(AllRemindMsgUI allRemindMsgUI) {
        this.f195729d = allRemindMsgUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.AllRemindMsgUI", "[onSceneEnd] errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() != 866) {
                return;
            }
            ot4.d.b(new h0(this, n1Var), "MicroMsg.emoji.AllRemindMsgUI[onSceneEnd]");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.AllRemindMsgUI", "[onSceneEnd] errType:%s,errCode:%s,errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            AllRemindMsgUI allRemindMsgUI = this.f195729d;
            allRemindMsgUI.f184977e.setVisibility(0);
            allRemindMsgUI.f184978f.setVisibility(8);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        nt0.n8.e().g(new com.tencent.mm.modelsimple.p0());
    }
}
