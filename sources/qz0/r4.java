package qz0;

import android.app.ProgressDialog;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;

/* loaded from: classes7.dex */
public class r4 implements yz0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341122a;

    public r4(MobileFriendUI mobileFriendUI) {
        this.f341122a = mobileFriendUI;
    }

    @Override // yz0.f
    public void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileFriendUI", "syncAddrBookAndUpload onSyncEnd suc:%b", Boolean.valueOf(z16));
        if (z16) {
            System.currentTimeMillis();
            rg0.j1.d().g(new rz0.s1(rz0.p0.f(), rz0.p0.d()));
        } else {
            MobileFriendUI mobileFriendUI = this.f341122a;
            ProgressDialog progressDialog = mobileFriendUI.f68854h;
            if (progressDialog != null) {
                progressDialog.dismiss();
                mobileFriendUI.f68854h = null;
            }
        }
    }
}
