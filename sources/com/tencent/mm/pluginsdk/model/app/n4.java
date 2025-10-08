package com.tencent.mm.pluginsdk.model.app;

import nt0.n8;

/* loaded from: classes7.dex */
public class n4 implements y3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dm.g f178751a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o4 f178752b;

    public n4(o4 o4Var, dm.g gVar) {
        this.f178752b = o4Var;
        this.f178751a = gVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.y3
    public void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneUploadAppAttach", "summerbig cdntra NetSceneSendAppMsgForCdn callback %d,%d", Integer.valueOf(i16), Integer.valueOf(i17));
        o4 o4Var = this.f178752b;
        if (i16 != 4 || i17 != 102) {
            if (i16 == 0 && i17 == 0) {
                o4Var.f178759d.M(this.f178751a);
            }
            p4 p4Var = o4Var.f178759d;
            p4Var.f178779e.onSceneEnd(i16, i17, "", p4Var);
            return;
        }
        p4 p4Var2 = o4Var.f178759d;
        if (p4Var2.f178780f.field_totalLen <= 26214400) {
            rg0.j1.e().j(new m4(this));
            return;
        }
        p4Var2.f178781g.S = "";
        com.tencent.mm.modelbase.s1 s1VarE = n8.e();
        p4 p4Var3 = o4Var.f178759d;
        s1VarE.g(new mp4.e(p4Var3.f178781g, p4Var3.f178780f.field_fileFullPath, p4Var3.f178782h, new l4(this)));
    }
}
