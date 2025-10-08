package androidx.fragment.app;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class r implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f7137d;

    public r(DialogFragment dialogFragment) {
        this.f7137d = dialogFragment;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogFragment dialogFragment = this.f7137d;
        if (dialogFragment.mDialog != null) {
            dialogFragment.onCancel(dialogFragment.mDialog);
        }
    }
}
