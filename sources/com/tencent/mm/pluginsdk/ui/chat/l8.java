package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class l8 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f180090a;

    public l8(k8 k8Var, i40.d0 d0Var) {
        this.f180090a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceClickListener", "openLiteApp fail %s.", this.f180090a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceClickListener", "openLiteApp success %s.", this.f180090a.f266620a);
    }
}
