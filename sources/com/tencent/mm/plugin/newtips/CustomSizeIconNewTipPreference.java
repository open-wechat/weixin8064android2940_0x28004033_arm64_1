package com.tencent.mm.plugin.newtips;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class CustomSizeIconNewTipPreference extends NormalIconNewTipPreference {
    public CustomSizeIconNewTipPreference(Context context) {
        super(context);
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference
    public void p0(Bitmap bitmap) throws Resources.NotFoundException {
        if (bitmap == null || bitmap.getHeight() <= 0) {
            return;
        }
        float width = bitmap.getWidth() / bitmap.getHeight();
        Context context = this.Q1;
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.i0);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.j3);
        m2.j("MicroMsg.CustomSizeIconNewTipPreference", "radioWH:%f, maxRadio:%f", Float.valueOf(width), Float.valueOf(1.7777778f));
        if (width == 1.0d) {
            f0(dimensionPixelOffset, dimensionPixelOffset);
            int i16 = dimensionPixelOffset + dimensionPixelOffset2;
            c0(i16, i16);
        } else if (width < 1.7777778f) {
            int i17 = (int) (dimensionPixelOffset * width);
            f0(i17, dimensionPixelOffset);
            c0(i17 + dimensionPixelOffset2, dimensionPixelOffset + dimensionPixelOffset2);
        } else {
            int i18 = (int) (dimensionPixelOffset * 1.7777778f);
            int i19 = (int) (i18 / width);
            f0(i18, i19);
            c0(i18 + dimensionPixelOffset2, i19 + dimensionPixelOffset2);
        }
    }

    public CustomSizeIconNewTipPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomSizeIconNewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
