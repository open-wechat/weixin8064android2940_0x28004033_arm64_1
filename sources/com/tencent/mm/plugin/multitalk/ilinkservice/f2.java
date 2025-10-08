package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.sp6;

/* loaded from: classes13.dex */
public class f2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ g2 f140776a;

    public f2(g2 g2Var) {
        this.f140776a = g2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "on cgiSendCloudIlinkRequest result: %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        sp6 sp6Var = (sp6) oVar.f66621b.f66604a;
        g2 g2Var = this.f140776a;
        if (sp6Var == null || (gVar = sp6Var.f410089d) == null) {
            g0.f140784c.sendResponse(null, 0, -1, g2Var.f140788d.f403734d);
        } else {
            byte[] bArr = gVar.f181696a;
            g0.f140784c.sendResponse(bArr, bArr.length, i17, g2Var.f140788d.f403734d);
        }
    }
}
