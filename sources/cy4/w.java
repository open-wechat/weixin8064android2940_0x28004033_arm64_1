package cy4;

import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f206901d;

    public w(y yVar) {
        this.f206901d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar;
        y yVar = this.f206901d;
        Window window = yVar.getActivity().getWindow();
        yVar.getClass();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (window.getStatusBarColor() != 0) {
                yVar.B = window.getStatusBarColor();
                window.setStatusBarColor(0);
            }
            window.getDecorView().setBackgroundColor(0);
            WeakReference weakReference = yVar.A;
            if (weakReference == null || (mVar = (m) weakReference.get()) == null) {
                return;
            }
            mVar.setBackgroundColor(0);
        }
    }
}
