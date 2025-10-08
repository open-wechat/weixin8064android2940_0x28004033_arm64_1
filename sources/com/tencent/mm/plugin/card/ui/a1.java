package com.tencent.mm.plugin.card.ui;

/* loaded from: classes3.dex */
public class a1 implements com.tencent.mm.ui.tools.i3 {

    /* renamed from: a */
    public final /* synthetic */ CardGiftImageUI f89549a;

    public a1(CardGiftImageUI cardGiftImageUI) {
        this.f89549a = cardGiftImageUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        new com.tencent.mm.sdk.platformtools.q3().post(new z0(this));
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
    }
}
