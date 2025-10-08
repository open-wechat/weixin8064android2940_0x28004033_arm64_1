package androidx.fragment.app;

import android.view.View;
import java.util.Objects;

/* loaded from: classes12.dex */
public class t implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogFragment f7150d;

    public t(DialogFragment dialogFragment) {
        this.f7150d = dialogFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        if (((androidx.lifecycle.y) obj) != null) {
            DialogFragment dialogFragment = this.f7150d;
            if (dialogFragment.mShowsDialog) {
                View viewRequireView = dialogFragment.requireView();
                if (viewRequireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (dialogFragment.mDialog != null) {
                    if (FragmentManager.isLoggingEnabled(3)) {
                        Objects.toString(dialogFragment.mDialog);
                    }
                    dialogFragment.mDialog.setContentView(viewRequireView);
                }
            }
        }
    }
}
