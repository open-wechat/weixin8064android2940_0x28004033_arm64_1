package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;

/* loaded from: classes12.dex */
public class AppCompatDialogFragment extends DialogFragment {
    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new i0(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void setupDialog(Dialog dialog, int i16) {
        if (!(dialog instanceof i0)) {
            super.setupDialog(dialog, i16);
            return;
        }
        i0 i0Var = (i0) dialog;
        if (i16 != 1 && i16 != 2) {
            if (i16 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        i0Var.v(1);
    }
}
