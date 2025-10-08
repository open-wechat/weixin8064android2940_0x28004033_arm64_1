package aw2;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class g implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f10105d;

    public g(Dialog dialog) {
        this.f10105d = dialog;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f10105d.setOnCancelListener(null);
    }
}
