package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class rc implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oc f138753a;

    public rc(oc ocVar) {
        this.f138753a = ocVar;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[openSkinPlazaLiteApp] OpenLiteApp failed, do open local envelopeLayout", null);
        ((rd5.t0) rd5.t0.f344539d).B(new pc(this.f138753a));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewPrepareUIDefualtRedPacketSkinUIC", "[openSkinPlazaLiteApp] OpenLiteApp success", null);
        ((rd5.t0) rd5.t0.f344539d).B(new qc(this.f138753a));
    }
}
