package com.tencent.mm.plugin.card.ui;

import com.tencent.mm.plugin.card.model.CardInfo;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class r2 extends um1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardInvalidCardUI f89769a;

    public r2(CardInvalidCardUI cardInvalidCardUI) {
        this.f89769a = cardInvalidCardUI;
    }

    @Override // um1.p, um1.q
    public void a() {
        int i16 = CardInvalidCardUI.f89495x;
        CardInvalidCardUI cardInvalidCardUI = this.f89769a;
        cardInvalidCardUI.f89267n = true;
        LinkedList linkedList = new LinkedList();
        for (int i17 = 0; i17 < cardInvalidCardUI.f89262f.getCount(); i17++) {
            CardInfo cardInfo = (CardInfo) cardInvalidCardUI.f89269p.getItem(i17);
            if (cardInfo != null) {
                linkedList.add(cardInfo.field_card_id);
            }
        }
        cardInvalidCardUI.a7(true);
        rg0.j1.n().f345592b.g(new gm1.z(linkedList));
    }
}
