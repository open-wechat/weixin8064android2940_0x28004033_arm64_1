package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.DialogFragment;
import androidx.preference.internal.AbstractMultiSelectListPreference;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class DialogPreference extends Preference {
    public final CharSequence R;
    public final CharSequence S;
    public final Drawable T;
    public final CharSequence U;
    public final CharSequence V;
    public final int W;

    public DialogPreference(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(context, attributeSet, i16, i17);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g0.f7493c, i16, i17);
        String strH = w3.r.h(typedArrayObtainStyledAttributes, 9, 0);
        this.R = strH;
        if (strH == null) {
            this.R = this.f7430n;
        }
        this.S = w3.r.h(typedArrayObtainStyledAttributes, 8, 1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(6);
        this.T = drawable == null ? typedArrayObtainStyledAttributes.getDrawable(2) : drawable;
        this.U = w3.r.h(typedArrayObtainStyledAttributes, 11, 3);
        this.V = w3.r.h(typedArrayObtainStyledAttributes, 10, 4);
        this.W = typedArrayObtainStyledAttributes.getResourceId(7, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void s() {
        DialogFragment multiSelectListPreferenceDialogFragmentCompat;
        z zVar = this.f7424e.f7478i;
        if (zVar != null) {
            PreferenceFragmentCompat preferenceFragmentCompat = (PreferenceFragmentCompat) zVar;
            preferenceFragmentCompat.getActivity();
            if (preferenceFragmentCompat.getFragmentManager().findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG") != null) {
                return;
            }
            boolean z16 = this instanceof EditTextPreference;
            String str = this.f7434r;
            if (z16) {
                multiSelectListPreferenceDialogFragmentCompat = new EditTextPreferenceDialogFragmentCompat();
                Bundle bundle = new Bundle(1);
                bundle.putString("key", str);
                multiSelectListPreferenceDialogFragmentCompat.setArguments(bundle);
            } else if (this instanceof ListPreference) {
                multiSelectListPreferenceDialogFragmentCompat = new ListPreferenceDialogFragmentCompat();
                Bundle bundle2 = new Bundle(1);
                bundle2.putString("key", str);
                multiSelectListPreferenceDialogFragmentCompat.setArguments(bundle2);
            } else {
                if (!(this instanceof AbstractMultiSelectListPreference)) {
                    throw new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                }
                multiSelectListPreferenceDialogFragmentCompat = new MultiSelectListPreferenceDialogFragmentCompat();
                Bundle bundle3 = new Bundle(1);
                bundle3.putString("key", str);
                multiSelectListPreferenceDialogFragmentCompat.setArguments(bundle3);
            }
            multiSelectListPreferenceDialogFragmentCompat.setTargetFragment(preferenceFragmentCompat, 0);
            multiSelectListPreferenceDialogFragmentCompat.show(preferenceFragmentCompat.getFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, w3.r.a(context, R.attr.dy, android.R.attr.dialogPreferenceStyle));
    }
}
