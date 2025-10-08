package androidx.appcompat.app;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class i extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f5003a;

    public i(DialogInterface dialogInterface) {
        this.f5003a = new WeakReference(dialogInterface);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f5003a.get(), message.what);
        } else {
            if (i16 != 1) {
                return;
            }
            ((DialogInterface) message.obj).dismiss();
        }
    }
}
