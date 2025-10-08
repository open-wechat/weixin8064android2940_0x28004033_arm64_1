package androidx.preference;

import android.content.DialogInterface;
import java.util.HashSet;

/* loaded from: classes12.dex */
public class k implements DialogInterface.OnMultiChoiceClickListener {

    /* renamed from: a */
    public final /* synthetic */ MultiSelectListPreferenceDialogFragmentCompat f7508a;

    public k(MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat) {
        this.f7508a = multiSelectListPreferenceDialogFragmentCompat;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public void onClick(DialogInterface dialogInterface, int i16, boolean z16) {
        MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat = this.f7508a;
        if (z16) {
            multiSelectListPreferenceDialogFragmentCompat.f7419p = ((HashSet) multiSelectListPreferenceDialogFragmentCompat.f7418o).add(multiSelectListPreferenceDialogFragmentCompat.f7421r[i16].toString()) | multiSelectListPreferenceDialogFragmentCompat.f7419p;
            return;
        }
        multiSelectListPreferenceDialogFragmentCompat.f7419p = ((HashSet) multiSelectListPreferenceDialogFragmentCompat.f7418o).remove(multiSelectListPreferenceDialogFragmentCompat.f7421r[i16].toString()) | multiSelectListPreferenceDialogFragmentCompat.f7419p;
    }
}
