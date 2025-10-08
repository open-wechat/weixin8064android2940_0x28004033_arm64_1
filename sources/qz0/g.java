package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactIntroUI;

/* loaded from: classes3.dex */
public class g implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindGoogleContactIntroUI f341016d;

    public g(BindGoogleContactIntroUI bindGoogleContactIntroUI) {
        this.f341016d = bindGoogleContactIntroUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f341016d.f68698o);
    }
}
