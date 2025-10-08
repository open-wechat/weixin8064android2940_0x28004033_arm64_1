package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.SpinnerAdapter;

/* loaded from: classes12.dex */
public class r0 extends ListPopupWindow {
    public CharSequence I;

    /* renamed from: J, reason: collision with root package name */
    public ListAdapter f5554J;
    public final Rect K;
    public final /* synthetic */ AppCompatSpinner L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatSpinner appCompatSpinner, Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.L = appCompatSpinner;
        this.K = new Rect();
        this.f5284u = appCompatSpinner;
        this.D = true;
        this.E.setFocusable(true);
        this.f5285v = new o0(this, appCompatSpinner);
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    public void d(ListAdapter listAdapter) {
        super.d(listAdapter);
        this.f5554J = listAdapter;
    }

    public void g() {
        int i16;
        PopupWindow popupWindow = this.E;
        Drawable background = popupWindow.getBackground();
        AppCompatSpinner appCompatSpinner = this.L;
        if (background != null) {
            background.getPadding(appCompatSpinner.f5239n);
            boolean zA = h3.a(appCompatSpinner);
            Rect rect = appCompatSpinner.f5239n;
            i16 = zA ? rect.right : -rect.left;
        } else {
            Rect rect2 = appCompatSpinner.f5239n;
            rect2.right = 0;
            rect2.left = 0;
            i16 = 0;
        }
        int paddingLeft = appCompatSpinner.getPaddingLeft();
        int paddingRight = appCompatSpinner.getPaddingRight();
        int width = appCompatSpinner.getWidth();
        int i17 = appCompatSpinner.f5238m;
        if (i17 == -2) {
            int iA = appCompatSpinner.a((SpinnerAdapter) this.f5554J, popupWindow.getBackground());
            int i18 = appCompatSpinner.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = appCompatSpinner.f5239n;
            int i19 = (i18 - rect3.left) - rect3.right;
            if (iA > i19) {
                iA = i19;
            }
            e(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i17 == -1) {
            e((width - paddingLeft) - paddingRight);
        } else {
            e(i17);
        }
        this.f5275i = h3.a(appCompatSpinner) ? i16 + ((width - paddingRight) - this.f5274h) : i16 + paddingLeft;
    }

    @Override // androidx.appcompat.widget.ListPopupWindow, l0.k0
    public void show() {
        ViewTreeObserver viewTreeObserver;
        boolean zIsShowing = isShowing();
        g();
        PopupWindow popupWindow = this.E;
        popupWindow.setInputMethodMode(2);
        super.show();
        this.f5272f.setChoiceMode(1);
        AppCompatSpinner appCompatSpinner = this.L;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        b1 b1Var = this.f5272f;
        if (isShowing() && b1Var != null) {
            b1Var.setListSelectionHidden(false);
            b1Var.setSelection(selectedItemPosition);
            if (b1Var.getChoiceMode() != 0) {
                b1Var.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = appCompatSpinner.getViewTreeObserver()) == null) {
            return;
        }
        p0 p0Var = new p0(this);
        viewTreeObserver.addOnGlobalLayoutListener(p0Var);
        popupWindow.setOnDismissListener(new q0(this, p0Var));
    }
}
