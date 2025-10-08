package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes5.dex */
public class o2 implements com.tencent.mm.ipcinvoker.wx_extension.v {
    public o2(i4 i4Var) {
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        if (i16 == 0 && i17 == 0 && oVar.f66621b.f66604a != null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "hy: cgiReportLog fail, errType:" + i16 + ",errCode:" + i17, null);
    }
}
