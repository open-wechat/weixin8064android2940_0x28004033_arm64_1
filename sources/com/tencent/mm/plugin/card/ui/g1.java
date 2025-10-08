package com.tencent.mm.plugin.card.ui;

import android.R;
import android.view.ViewTreeObserver;

/* loaded from: classes10.dex */
public class g1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftReceiveUI f89631d;

    public g1(CardGiftReceiveUI cardGiftReceiveUI) {
        this.f89631d = cardGiftReceiveUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        CardGiftReceiveUI cardGiftReceiveUI = this.f89631d;
        int iB = is4.a.b(cardGiftReceiveUI.getContext(), 67);
        int height = cardGiftReceiveUI.f89451i.getChildAt(0).getHeight() + iB;
        int height2 = cardGiftReceiveUI.getWindow().findViewById(R.id.content).getHeight();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftReceiveUI", "bottomHeight: %d  totalViewHeight:%d  screenHeight:%d ", Integer.valueOf(iB), Integer.valueOf(height), Integer.valueOf(height2));
        cardGiftReceiveUI.f89451i.setFillViewport(true);
        if (height > height2) {
            CardGiftReceiveUI.K6(cardGiftReceiveUI, true);
        } else {
            CardGiftReceiveUI.K6(cardGiftReceiveUI, false);
        }
        cardGiftReceiveUI.f89451i.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
