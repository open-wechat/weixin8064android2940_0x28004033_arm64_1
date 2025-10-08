package androidx.preference;

import android.os.Bundle;
import androidx.preference.internal.AbstractMultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes12.dex */
public class MultiSelectListPreferenceDialogFragmentCompat extends PreferenceDialogFragmentCompat {

    /* renamed from: o, reason: collision with root package name */
    public final Set f7418o = new HashSet();

    /* renamed from: p, reason: collision with root package name */
    public boolean f7419p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence[] f7420q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence[] f7421r;

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public void S(boolean z16) {
        AbstractMultiSelectListPreference abstractMultiSelectListPreference = (AbstractMultiSelectListPreference) O();
        if (z16 && this.f7419p) {
            Set set = this.f7418o;
            if (abstractMultiSelectListPreference.c(set)) {
                abstractMultiSelectListPreference.O(set);
            }
        }
        this.f7419p = false;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat
    public void T(androidx.appcompat.app.l lVar) {
        int length = this.f7421r.length;
        boolean[] zArr = new boolean[length];
        for (int i16 = 0; i16 < length; i16++) {
            zArr[i16] = ((HashSet) this.f7418o).contains(this.f7421r[i16].toString());
        }
        CharSequence[] charSequenceArr = this.f7420q;
        k kVar = new k(this);
        androidx.appcompat.app.h hVar = lVar.f5045a;
        hVar.f4993m = charSequenceArr;
        hVar.f5001u = kVar;
        hVar.f4997q = zArr;
        hVar.f4998r = true;
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Set set = this.f7418o;
        if (bundle != null) {
            ((HashSet) set).clear();
            set.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.f7419p = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.f7420q = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.f7421r = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        AbstractMultiSelectListPreference abstractMultiSelectListPreference = (AbstractMultiSelectListPreference) O();
        if (abstractMultiSelectListPreference.J() == null || abstractMultiSelectListPreference.L() == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        ((HashSet) set).clear();
        set.addAll(abstractMultiSelectListPreference.M());
        this.f7419p = false;
        this.f7420q = abstractMultiSelectListPreference.J();
        this.f7421r = abstractMultiSelectListPreference.L();
    }

    @Override // androidx.preference.PreferenceDialogFragmentCompat, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.f7418o));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f7419p);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.f7420q);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.f7421r);
    }
}
