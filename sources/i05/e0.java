package i05;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ Runnable f266023d;

    public e0(j0 j0Var, Runnable runnable) {
        this.f266023d = runnable;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        Runnable runnable = this.f266023d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
