package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class l1 implements um1.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftReceiveUI f89685d;

    public l1(CardGiftReceiveUI cardGiftReceiveUI) {
        this.f89685d = cardGiftReceiveUI;
    }

    @Override // um1.b
    public void G1(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "CDN  download success! fieldId:" + str, null);
        CardGiftReceiveUI cardGiftReceiveUI = this.f89685d;
        if (cardGiftReceiveUI.f89449g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "CDN  download cardGiftInfo is null return!", null);
        } else if (x8.K0(str) || x8.K0(cardGiftReceiveUI.f89449g.f89282i) || !str.equals(cardGiftReceiveUI.f89449g.f89282i)) {
            cardGiftReceiveUI.Z.post(new k1(this, str, str2));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "CDN  download fromUserContentVideoUrl! return", null);
        }
    }

    @Override // um1.b
    public void K(String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "CDN download pic failure! fieldId:" + str, null);
    }

    @Override // um1.b
    public void b2(String str, int i16, int i17) {
        CardGiftReceiveUI cardGiftReceiveUI = this.f89685d;
        if (cardGiftReceiveUI.f89449g == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftReceiveUI", "CDN  updateProgress cardGiftInfo is null return!", null);
        } else if (x8.K0(str) || x8.K0(cardGiftReceiveUI.f89449g.f89282i) || !str.equals(cardGiftReceiveUI.f89449g.f89282i)) {
            cardGiftReceiveUI.Z.post(new j1(this));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "CDN  updateProgress fromUserContentVideoUrl return!", null);
        }
    }
}
