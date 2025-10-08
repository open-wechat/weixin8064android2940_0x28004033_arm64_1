package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.drawable.Drawable;
import android.text.Html;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c9 implements Html.ImageGetter {

    /* renamed from: a */
    public final /* synthetic */ e9 f155388a;

    public c9(e9 e9Var) {
        this.f155388a = e9Var;
    }

    @Override // android.text.Html.ImageGetter
    public Drawable getDrawable(String str) {
        Drawable drawableG;
        SnsMethodCalculate.markStartTimeMs("getDrawable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent$1$1$1$1");
        String strL = mx3.t0.l("adId", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL) || !com.tencent.mm.vfs.w6.k(strL)) {
            drawableG = null;
        } else {
            e9 e9Var = this.f155388a;
            drawableG = bv3.z.g(i9.L(e9Var.f155439a.f155453a.f155505f).getResources(), strL);
            if (drawableG != null) {
                drawableG.setBounds(0, 0, drawableG.getIntrinsicHeight() != 0 ? (drawableG.getIntrinsicWidth() * ((int) i9.N(e9Var.f155439a.f155453a.f155505f).G)) / drawableG.getIntrinsicHeight() : drawableG.getIntrinsicWidth(), drawableG.getIntrinsicHeight() != 0 ? (int) i9.N(e9Var.f155439a.f155453a.f155505f).G : drawableG.getIntrinsicHeight());
            }
        }
        SnsMethodCalculate.markEndTimeMs("getDrawable", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent$1$1$1$1");
        return drawableG;
    }
}
