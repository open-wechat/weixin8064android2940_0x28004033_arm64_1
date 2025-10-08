package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public final boolean X;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, w3.r.a(context, R.attr.f35207hx, android.R.attr.preferenceScreenStyle));
        this.X = true;
    }

    @Override // androidx.preference.Preference
    public void s() {
        a0 a0Var;
        if (this.f7435s != null || this.f7436t != null || M() == 0 || (a0Var = this.f7424e.f7479j) == null) {
            return;
        }
        ((PreferenceFragmentCompat) a0Var).getActivity();
    }
}
