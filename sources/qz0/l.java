package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;

/* loaded from: classes3.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindGoogleContactUI f341063d;

    public l(BindGoogleContactUI bindGoogleContactUI) {
        this.f341063d = bindGoogleContactUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.u().d().w(208905, Boolean.TRUE);
        this.f341063d.finish();
    }
}
