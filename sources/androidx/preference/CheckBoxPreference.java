package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;

/* loaded from: classes12.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public final a W;

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.W = new a(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7492b, i16, 0);
        this.R = w3.r.h(typedArrayObtainStyledAttributes, 5, 0);
        if (this.T) {
            n();
        }
        this.S = w3.r.h(typedArrayObtainStyledAttributes, 4, 1);
        if (!this.T) {
            n();
        }
        this.V = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void B(View view) {
        super.B(view);
        if (((AccessibilityManager) this.f7423d.getSystemService("accessibility")).isEnabled()) {
            M(view.findViewById(R.id.checkbox));
            L(view.findViewById(R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(View view) {
        boolean z16 = view instanceof CompoundButton;
        if (z16) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.T);
        }
        if (z16) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.W);
        }
    }

    @Override // androidx.preference.Preference
    public void r(f0 f0Var) {
        super.r(f0Var);
        M(f0Var.h(R.id.checkbox));
        L(f0Var.h(R.id.summary));
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, com.tencent.mm.R.attr.f34985bq, R.attr.checkBoxPreferenceStyle));
    }
}
