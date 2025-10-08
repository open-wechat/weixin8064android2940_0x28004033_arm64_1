package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.plugin.game.commlib.view.FixAspectRatioImageView;

/* loaded from: classes3.dex */
public class FixAspectRatioAndTopCropImageView extends FixAspectRatioImageView {
    public FixAspectRatioAndTopCropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i16, int i17, int i18, int i19) {
        float f16;
        float f17;
        if (getDrawable() == null) {
            return super.setFrame(i16, i17, i18, i19);
        }
        Matrix imageMatrix = getImageMatrix();
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int intrinsicWidth = getDrawable().getIntrinsicWidth();
        int intrinsicHeight = getDrawable().getIntrinsicHeight();
        if (intrinsicWidth * height > intrinsicHeight * width) {
            f16 = height;
            f17 = intrinsicHeight;
        } else {
            f16 = width;
            f17 = intrinsicWidth;
        }
        float f18 = f16 / f17;
        imageMatrix.setScale(f18, f18);
        setImageMatrix(imageMatrix);
        return super.setFrame(i16, i17, i18, i19);
    }

    public FixAspectRatioAndTopCropImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
