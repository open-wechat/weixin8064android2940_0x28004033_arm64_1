package xp4;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class j implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f425994d;

    public j(o oVar) {
        this.f425994d = oVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        o oVar = this.f425994d;
        ProgressDialog progressDialog = oVar.f426072p;
        if (progressDialog != null) {
            progressDialog.dismiss();
            oVar.f426072p = null;
        }
    }
}
