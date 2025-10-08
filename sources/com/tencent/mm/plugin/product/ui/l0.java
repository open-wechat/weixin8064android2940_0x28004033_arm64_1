package com.tencent.mm.plugin.product.ui;

/* loaded from: classes13.dex */
public class l0 implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallProductSelectSkuUI f144508a;

    public l0(MallProductSelectSkuUI mallProductSelectSkuUI) {
        this.f144508a = mallProductSelectSkuUI;
    }

    @Override // com.tencent.mm.plugin.product.ui.v
    public void a(int i16, int i17, String str) {
        MallProductSelectSkuUI mallProductSelectSkuUI = this.f144508a;
        if (i16 == 0 && i17 == 0) {
            int i18 = MallProductSelectSkuUI.f144412u;
            mallProductSelectSkuUI.K6();
        } else {
            mallProductSelectSkuUI.f144389e = str;
            mallProductSelectSkuUI.showDialog(-10001);
        }
    }
}
