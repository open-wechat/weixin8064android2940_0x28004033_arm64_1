package tw4;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class j0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f367687d;

    public j0(WeakReference weakReference) {
        this.f367687d = weakReference;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = (DialogInterface.OnCancelListener) this.f367687d.get();
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
        m9.a(false, null);
    }
}
