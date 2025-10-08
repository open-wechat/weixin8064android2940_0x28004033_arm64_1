package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class p extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f195069d = new com.tencent.mm.sdk.platformtools.e4(new o(this), false);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f195070e;

    public p(q qVar) {
        this.f195070e = qVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f195069d;
        if (e4Var != null) {
            e4Var.c(10L, 10L);
        }
    }
}
