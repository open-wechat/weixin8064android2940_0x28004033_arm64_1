package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes4.dex */
public abstract class te {
    public static void a(Canvas canvas, View view, float f16, float f17) {
        if (view.getVisibility() != 0) {
            return;
        }
        if (view instanceof TextureView) {
            Bitmap bitmap = ((TextureView) view).getBitmap(view.getWidth(), view.getHeight());
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            canvas.drawBitmap(bitmap, f16, f17, (Paint) null);
            return;
        }
        if (!(view instanceof ViewGroup)) {
            canvas.save();
            canvas.translate(f16, f17);
            view.draw(canvas);
            canvas.restore();
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
            View childAt = viewGroup.getChildAt(i16);
            a(canvas, childAt, childAt.getX() + f16, childAt.getY() + f17);
        }
    }

    public static boolean b(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        boolean zB = false;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt instanceof TextureView) {
                zB = true;
            }
            if (childAt instanceof ViewGroup) {
                zB = b((ViewGroup) childAt);
            }
            if (zB) {
                break;
            }
        }
        return zB;
    }
}
