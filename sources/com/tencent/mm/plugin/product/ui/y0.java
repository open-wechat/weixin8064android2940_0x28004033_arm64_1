package com.tencent.mm.plugin.product.ui;

/* loaded from: classes13.dex */
public class y0 implements v {

    /* renamed from: a */
    public final /* synthetic */ MallProductSubmitUI f144572a;

    public y0(MallProductSubmitUI mallProductSubmitUI) {
        this.f144572a = mallProductSubmitUI;
    }

    @Override // com.tencent.mm.plugin.product.ui.v
    public void a(int i16, int i17, String str) {
        MallProductSubmitUI mallProductSubmitUI = this.f144572a;
        if (i16 == 0 && i17 == 0) {
            int i18 = MallProductSubmitUI.A;
            mallProductSubmitUI.K6();
        } else {
            mallProductSubmitUI.f144389e = str;
            mallProductSubmitUI.showDialog(-10001);
        }
    }
}
