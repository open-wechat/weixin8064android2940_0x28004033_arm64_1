package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class s1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f89774d;

    /* renamed from: e */
    public final /* synthetic */ CardGiftVideoUI f89775e;

    public s1(CardGiftVideoUI cardGiftVideoUI, String str) {
        this.f89775e = cardGiftVideoUI;
        this.f89774d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        CardGiftVideoUI cardGiftVideoUI = this.f89775e;
        if (x8.K0(cardGiftVideoUI.f89471g)) {
            cardGiftVideoUI.f89476o.setVisibility(0);
            wu0.f fVar = new wu0.f();
            fVar.f417286g = vj0.b.D();
            String str = this.f89774d;
            fVar.f417285f = gm1.q.m(str);
            fVar.f417288i = 1;
            fVar.f417281b = true;
            fVar.f417280a = true;
            vu0.a.b().h(str, cardGiftVideoUI.f89476o, fVar.a());
        }
    }
}
