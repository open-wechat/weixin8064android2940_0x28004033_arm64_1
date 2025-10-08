package com.tencent.mm.plugin.product.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class n0 implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallProductSelectSkuUI f144514a;

    public n0(MallProductSelectSkuUI mallProductSelectSkuUI) {
        this.f144514a = mallProductSelectSkuUI;
    }

    public void a(int i16) {
        MallProductSelectSkuUI mallProductSelectSkuUI = this.f144514a;
        mallProductSelectSkuUI.f144421q.f310903f = i16;
        mallProductSelectSkuUI.f144416i.setVisibility(8);
    }

    public void b(int i16, int i17) {
        MallProductSelectSkuUI mallProductSelectSkuUI = this.f144514a;
        if (i17 == 1) {
            mallProductSelectSkuUI.f144416i.setText(R.string.gru);
            mallProductSelectSkuUI.f144416i.setVisibility(0);
        } else {
            if (i17 != 3) {
                return;
            }
            mallProductSelectSkuUI.f144416i.setText(mallProductSelectSkuUI.getString(R.string.grv, Integer.valueOf(i16)));
            mallProductSelectSkuUI.f144416i.setVisibility(0);
        }
    }
}
