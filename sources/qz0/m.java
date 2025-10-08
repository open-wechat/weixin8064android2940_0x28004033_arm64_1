package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;

/* loaded from: classes6.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindGoogleContactUI f341069d;

    public m(BindGoogleContactUI bindGoogleContactUI) {
        this.f341069d = bindGoogleContactUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = BindGoogleContactUI.f68702t;
        this.f341069d.K6(1);
    }
}
