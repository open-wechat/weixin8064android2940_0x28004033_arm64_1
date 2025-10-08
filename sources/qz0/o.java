package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;

/* loaded from: classes6.dex */
public class o implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ BindGoogleContactUI f341088d;

    public o(BindGoogleContactUI bindGoogleContactUI) {
        this.f341088d = bindGoogleContactUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        BindGoogleContactUI bindGoogleContactUI = this.f341088d;
        bindGoogleContactUI.f68712q = true;
        if (bindGoogleContactUI.f68711p != null) {
            rg0.j1.d().d(bindGoogleContactUI.f68711p);
        }
    }
}
