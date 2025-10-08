package com.tencent.mm.plugin.card.ui;

/* loaded from: classes3.dex */
public class a2 implements com.tencent.mm.ui.tools.i3 {

    /* renamed from: a */
    public final /* synthetic */ CardGiftVideoUI f89550a;

    public a2(CardGiftVideoUI cardGiftVideoUI) {
        this.f89550a = cardGiftVideoUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        new com.tencent.mm.sdk.platformtools.q3().post(new z1(this));
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
    }
}
