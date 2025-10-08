package j52;

import android.content.DialogInterface;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class h implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnDismissListener f277019a;

    public h(DialogInterface.OnDismissListener onDismissListener) {
        this.f277019a = onDismissListener;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() throws JSONException {
        m.f277097a.d("154");
        DialogInterface.OnDismissListener onDismissListener = this.f277019a;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(null);
        }
    }
}
