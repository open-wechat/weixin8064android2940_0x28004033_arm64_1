package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public final class vn implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sn f138930a;

    public vn(sn snVar) {
        this.f138930a = snVar;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUIDefualtRedPacketSkinUIC", "[openSkinPlazaLiteApp] OpenLiteApp failed, do open local envelopeLayout", null);
        ((rd5.t0) rd5.t0.f344539d).B(new tn(this.f138930a));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUIDefualtRedPacketSkinUIC", "[openSkinPlazaLiteApp] OpenLiteApp success", null);
        ((rd5.t0) rd5.t0.f344539d).B(new un(this.f138930a));
    }
}
