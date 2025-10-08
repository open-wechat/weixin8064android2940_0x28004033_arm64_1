package iz2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegMobileVerifyUI;
import rg0.j1;

/* loaded from: classes12.dex */
public final class u implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ gz2.h f275226d;

    /* renamed from: e */
    public final /* synthetic */ KidsWatchRegMobileVerifyUI f275227e;

    public u(gz2.h hVar, KidsWatchRegMobileVerifyUI kidsWatchRegMobileVerifyUI) {
        this.f275226d = hVar;
        this.f275227e = kidsWatchRegMobileVerifyUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f275226d);
        j1.d().s(5888, this.f275227e);
    }
}
