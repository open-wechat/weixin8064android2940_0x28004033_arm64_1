package kk1;

import android.app.Dialog;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BizContactInfoDialogFragment f290837d;

    public j(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        this.f290837d = bizContactInfoDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        Dialog dialog = this.f290837d.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.ff);
    }
}
