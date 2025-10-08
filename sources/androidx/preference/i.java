package androidx.preference;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ListPreferenceDialogFragmentCompat f7504d;

    public i(ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat) {
        this.f7504d = listPreferenceDialogFragmentCompat;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat = this.f7504d;
        listPreferenceDialogFragmentCompat.f7414o = i16;
        listPreferenceDialogFragmentCompat.onClick(dialogInterface, -1);
        dialogInterface.dismiss();
    }
}
