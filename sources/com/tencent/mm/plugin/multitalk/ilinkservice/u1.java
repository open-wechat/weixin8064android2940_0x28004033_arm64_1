package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class u1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ v1 f141027a;

    public u1(v1 v1Var) {
        this.f141027a = v1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "on invite result: %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        this.f141027a.f141035e.f141046a.H(new t1(this, i16, i17, str, oVar));
    }
}
