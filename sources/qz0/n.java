package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;

/* loaded from: classes6.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindGoogleContactUI f341075d;

    public n(BindGoogleContactUI bindGoogleContactUI) {
        this.f341075d = bindGoogleContactUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = BindGoogleContactUI.f68702t;
        BindGoogleContactUI bindGoogleContactUI = this.f341075d;
        bindGoogleContactUI.getClass();
        try {
            com.tencent.xweb.d.g().e();
        } catch (Exception unused) {
        }
        bindGoogleContactUI.M6();
    }
}
