package vx4;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes6.dex */
public class a extends wh1.a {
    @Override // wh1.t, wh1.w
    public Bitmap getBitmap() {
        return super.getBitmap();
    }

    @Override // wh1.t, wh1.w
    public View getContentView() {
        View contentView = super.getContentView();
        if (contentView != null) {
            return contentView;
        }
        ViewGroup viewGroupA = a();
        int width = 1;
        View view = null;
        int height = 1;
        for (int i16 = 0; i16 < viewGroupA.getChildCount(); i16++) {
            View childAt = viewGroupA.getChildAt(i16);
            if (childAt != null && childAt.getHeight() * childAt.getWidth() > width * height) {
                width = childAt.getWidth();
                height = childAt.getHeight();
                view = childAt;
            }
        }
        return view;
    }

    @Override // wh1.t, wh1.w
    public View getMaskView() {
        ViewGroup viewGroupA = a();
        int width = 1;
        View view = null;
        int height = 1;
        for (int i16 = 0; i16 < viewGroupA.getChildCount(); i16++) {
            View childAt = viewGroupA.getChildAt(i16);
            if (childAt != null && childAt.getHeight() * childAt.getWidth() > width * height) {
                width = childAt.getWidth();
                height = childAt.getHeight();
                view = childAt;
            }
        }
        return view;
    }

    @Override // wh1.t, wh1.w
    public boolean p() {
        return true;
    }
}
