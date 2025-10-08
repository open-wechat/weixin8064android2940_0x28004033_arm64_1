package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class qa implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f189285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f189286b;

    public qa(String str, kotlin.jvm.internal.h0 h0Var) {
        this.f189285a = str;
        this.f189286b = h0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ra raVar = ra.f189311a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MpShareViewUtil", "getplayurl errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        ra raVar2 = ra.f189311a;
        ra.f189312b.remove(this.f189285a);
        com.tencent.mm.sdk.platformtools.x3.h(new pa(this.f189286b, i16, i17, str, oVar));
    }
}
