package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class s extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f110266d;

    public s(k0 k0Var) {
        this.f110266d = k0Var;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        k0.Companion.getClass();
        com.tencent.mm.sdk.platformtools.m2.j(k0.TAG, "onNetworkChange status:" + i16 + '!', null);
        k0.access$networkChange(this.f110266d, i16);
    }
}
