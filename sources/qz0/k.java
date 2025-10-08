package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactUI;

/* loaded from: classes6.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f341056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BindGoogleContactUI f341057e;

    public k(BindGoogleContactUI bindGoogleContactUI, String str) {
        this.f341057e = bindGoogleContactUI;
        this.f341056d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = BindGoogleContactUI.f68702t;
        BindGoogleContactUI bindGoogleContactUI = this.f341057e;
        bindGoogleContactUI.f68706h = this.f341056d;
        bindGoogleContactUI.K6(0);
    }
}
