package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class ChattingImageBGView extends ImageView {

    /* renamed from: d */
    public Bitmap f186591d;

    /* renamed from: e */
    public int f186592e;

    public ChattingImageBGView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f186592e = 0;
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        int i26;
        super.onLayout(z16, i16, i17, i18, i19);
        if (!z16 || this.f186592e == (i26 = i18 - i16)) {
            return;
        }
        this.f186592e = i26;
        post(new b5(this));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f186591d = bitmap;
        super.setImageBitmap(bitmap);
        post(new b5(this));
    }

    public ChattingImageBGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f186592e = 0;
        setScaleType(ImageView.ScaleType.CENTER_CROP);
    }
}
