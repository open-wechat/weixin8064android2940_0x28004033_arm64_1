package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes7.dex */
public class g4 implements y3 {

    /* renamed from: a */
    public final /* synthetic */ p4 f178677a;

    public g4(p4 p4Var) {
        this.f178677a = p4Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.y3
    public void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig cdntra NetSceneSendAppMsgForCdn callback %d,%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 4 && i17 == 102) {
            rg0.j1.e().j(new f4(this));
        } else {
            p4 p4Var = this.f178677a;
            p4Var.f178779e.onSceneEnd(i16, i17, "", p4Var);
        }
    }
}
