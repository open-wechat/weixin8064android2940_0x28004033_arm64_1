package ss1;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class d implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ DialogInterface.OnCancelListener f358593d;

    public d(k kVar, DialogInterface.OnCancelListener onCancelListener) {
        this.f358593d = onCancelListener;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f358593d;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
