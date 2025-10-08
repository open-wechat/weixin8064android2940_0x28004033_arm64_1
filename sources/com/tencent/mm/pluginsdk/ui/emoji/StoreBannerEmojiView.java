package com.tencent.mm.pluginsdk.ui.emoji;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.plugin.gif.MMAnimateView;

/* loaded from: classes3.dex */
public class StoreBannerEmojiView extends MMAnimateView {
    public StoreBannerEmojiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i16, int i17) {
        Context context = getContext();
        int[] iArr = new int[2];
        if (context instanceof Activity) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics.widthPixels;
            iArr[1] = displayMetrics.heightPixels;
        } else {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            iArr[0] = defaultDisplay.getWidth();
            iArr[1] = defaultDisplay.getHeight();
        }
        int i18 = iArr[0];
        int i19 = ((i18 * 3) / 8) + 1;
        if (i18 <= 0 || i19 <= 0) {
            super.onMeasure(i16, i17);
        } else {
            setMeasuredDimension(i18, i19);
        }
    }

    public StoreBannerEmojiView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
