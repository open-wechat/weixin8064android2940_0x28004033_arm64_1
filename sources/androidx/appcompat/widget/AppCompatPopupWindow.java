package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes12.dex */
class AppCompatPopupWindow extends PopupWindow {
    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a(context, attributeSet, i16, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i16, int i17) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.a.f234474t, i16, i17);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            androidx.core.widget.r.c(this, typedArrayObtainStyledAttributes.getBoolean(2, false));
        }
        setBackgroundDrawable((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : h0.a.a(context, resourceId));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i16, int i17) {
        super.showAsDropDown(view, i16, i17);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i16, int i17, int i18, int i19) {
        super.update(view, i16, i17, i18, i19);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i16, int i17, int i18) {
        super.showAsDropDown(view, i16, i17, i18);
    }

    public AppCompatPopupWindow(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        a(context, attributeSet, i16, i17);
    }
}
