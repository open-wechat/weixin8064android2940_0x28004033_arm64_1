package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import androidx.appcompat.widget.SwitchCompat;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public final l0 W;
    public CharSequence X;
    public CharSequence Y;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.W = new l0(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7502l, i16, 0);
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
            M(view.findViewById(R.id.f43382nt0));
            L(view.findViewById(android.R.id.summary));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(View view) {
        boolean z16 = view instanceof SwitchCompat;
        if (z16) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.T);
        }
        if (z16) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.X);
            switchCompat.setTextOff(this.Y);
            switchCompat.setOnCheckedChangeListener(this.W);
        }
    }

    @Override // androidx.preference.Preference
    public void r(f0 f0Var) {
        super.r(f0Var);
        M(f0Var.h(R.id.f43382nt0));
        L(f0Var.h(android.R.id.summary));
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.j_);
    }
}
