package f74;

import android.app.Dialog;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.TingPlayerHalfProfileDialogFragment;

/* loaded from: classes9.dex */
public final class k5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TingPlayerHalfProfileDialogFragment f226793d;

    public k5(TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment) {
        this.f226793d = tingPlayerHalfProfileDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        Dialog dialog = this.f226793d.getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.ff);
    }
}
