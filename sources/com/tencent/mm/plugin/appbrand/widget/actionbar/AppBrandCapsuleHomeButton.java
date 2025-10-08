package com.tencent.mm.plugin.appbrand.widget.actionbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.tencent.mm.R;
import u3.e;
import u3.j;

/* loaded from: classes8.dex */
public final class AppBrandCapsuleHomeButton extends AppBrandOptionButton {
    public AppBrandCapsuleHomeButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton
    public String getDefaultAccessibilityLabel() {
        return getContext().getString(R.string.f45992im);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandOptionButton
    public Drawable getDefaultImageDrawable() {
        Context context = getContext();
        Object obj = j.f369215a;
        return e.b(context, R.drawable.bv5);
    }

    public AppBrandCapsuleHomeButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
