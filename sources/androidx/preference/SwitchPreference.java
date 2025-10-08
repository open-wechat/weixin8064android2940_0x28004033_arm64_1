package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.Switch;

/* loaded from: classes12.dex */
public class SwitchPreference extends TwoStatePreference {
    public final k0 W;
    public CharSequence X;
    public CharSequence Y;

    public SwitchPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.W = new k0(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7501k, i16, 0);
        this.R = w3.r.h(typedArrayObtainStyledAttributes, 7, 0);
        if (this.T) {
            n();
        }
        this.S = w3.r.h(typedArrayObtainStyledAttributes, 6, 1);
        if (!this.T) {
            n();
        }
        this.X = w3.r.h(typedArrayObtainStyledAttributes, 9, 3);
        n();
        this.Y = w3.r.h(typedArrayObtainStyledAttributes, 8, 4);
        n();
        this.V = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void B(View view) {
        super.B(view);
        if (((AccessibilityManager) this.f7423d.getSystemService("accessibility")).isEnabled()) {
            M(view.findViewById(R.id.switch_widget));
            L(view.findViewById(R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(View view) {
        boolean z16 = view instanceof Switch;
        if (z16) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.T);
        }
        if (z16) {
            Switch r46 = (Switch) view;
            r46.setTextOn(this.X);
            r46.setTextOff(this.Y);
            r46.setOnCheckedChangeListener(this.W);
        }
    }

    @Override // androidx.preference.Preference
    public void r(f0 f0Var) {
        super.r(f0Var);
        M(f0Var.h(R.id.switch_widget));
        L(f0Var.h(R.id.summary));
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, com.tencent.mm.R.attr.f35258ja, R.attr.switchPreferenceStyle));
    }
}
