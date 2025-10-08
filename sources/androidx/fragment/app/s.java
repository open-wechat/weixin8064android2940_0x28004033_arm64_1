package androidx.fragment.app;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class s implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f7145d;

    public s(DialogFragment dialogFragment) {
        this.f7145d = dialogFragment;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogFragment dialogFragment = this.f7145d;
        if (dialogFragment.mDialog != null) {
            dialogFragment.onDismiss(dialogFragment.mDialog);
        }
    }
}
