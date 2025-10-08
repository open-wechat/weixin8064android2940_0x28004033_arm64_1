package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes7.dex */
public class b4 implements y3 {

    /* renamed from: a */
    public final /* synthetic */ c4 f178618a;

    public b4(c4 c4Var) {
        this.f178618a = c4Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.y3
    public void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig cdntra NetSceneSendAppMsgForCdn callback %d,%d", Integer.valueOf(i16), Integer.valueOf(i17));
        c4 c4Var = this.f178618a;
        if (i16 != 0 || i17 != 0) {
            t0.N(c4Var.f178624e.f178780f.systemRowid, ms.a.c(i17, i16, "", 222));
        }
        p4 p4Var = c4Var.f178624e;
        p4Var.f178779e.onSceneEnd(i16, i17, "", p4Var);
    }
}
