package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class AppCompatButton extends Button implements androidx.core.widget.d {

    /* renamed from: d, reason: collision with root package name */
    public final d0 f5216d;

    /* renamed from: e, reason: collision with root package name */
    public final t0 f5217e;

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f34969be);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d0 d0Var = this.f5216d;
        if (d0Var != null) {
            d0Var.a();
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            t0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeMaxTextSize();
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            return Math.round(t0Var.f5568h.f5580e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeMinTextSize();
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            return Math.round(t0Var.f5568h.f5579d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeStepGranularity();
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            return Math.round(t0Var.f5568h.f5578c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeTextAvailableSizes();
        }
        t0 t0Var = this.f5217e;
        return t0Var != null ? t0Var.f5568h.f5581f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (androidx.core.widget.d.f6776d0) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            return t0Var.f5568h.f5576a;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        d0 d0Var = this.f5216d;
        if (d0Var != null) {
            return d0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d0 d0Var = this.f5216d;
        if (d0Var != null) {
            return d0Var.c();
        }
        return null;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        t0 t0Var = this.f5217e;
        if (t0Var == null || androidx.core.widget.d.f6776d0) {
            return;
        }
        t0Var.f5568h.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        super.onTextChanged(charSequence, i16, i17, i18);
        t0 t0Var = this.f5217e;
        if (t0Var == null || androidx.core.widget.d.f6776d0) {
            return;
        }
        u0 u0Var = t0Var.f5568h;
        if (u0Var.h() && u0Var.f5576a != 0) {
            u0Var.a();
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.d
    public void setAutoSizeTextTypeUniformWithConfiguration(int i16, int i17, int i18, int i19) {
        if (androidx.core.widget.d.f6776d0) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i16, i17, i18, i19);
            return;
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            t0Var.f(i16, i17, i18, i19);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i16) {
        if (androidx.core.widget.d.f6776d0) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i16);
            return;
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            t0Var.g(iArr, i16);
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.d
    public void setAutoSizeTextTypeWithDefaults(int i16) {
        if (androidx.core.widget.d.f6776d0) {
            super.setAutoSizeTextTypeWithDefaults(i16);
            return;
        }
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            t0Var.h(i16);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d0 d0Var = this.f5216d;
        if (d0Var != null) {
            d0Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i16) {
        super.setBackgroundResource(i16);
        d0 d0Var = this.f5216d;
        if (d0Var != null) {
            d0Var.f(i16);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.a0.f(this, callback));
    }

    public void setSupportAllCaps(boolean z16) {
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            t0Var.f5561a.setAllCaps(z16);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f5216d;
        if (d0Var != null) {
            d0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f5216d;
        if (d0Var != null) {
            d0Var.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i16) {
        super.setTextAppearance(context, i16);
        t0 t0Var = this.f5217e;
        if (t0Var != null) {
            t0Var.e(context, i16);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i16, float f16) {
        boolean z16 = androidx.core.widget.d.f6776d0;
        if (z16) {
            super.setTextSize(i16, f16);
            return;
        }
        t0 t0Var = this.f5217e;
        if (t0Var == null || z16) {
            return;
        }
        u0 u0Var = t0Var.f5568h;
        if (u0Var.h() && u0Var.f5576a != 0) {
            return;
        }
        u0Var.e(i16, f16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        n2.a(context);
        d0 d0Var = new d0(this);
        this.f5216d = d0Var;
        d0Var.d(attributeSet, i16);
        t0 t0Var = new t0(this);
        this.f5217e = t0Var;
        t0Var.d(attributeSet, i16);
        t0Var.b();
    }
}
