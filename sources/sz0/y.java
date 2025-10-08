package sz0;

import android.app.ProgressDialog;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public class y implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ a0 f359785d;

    public y(a0 a0Var) {
        this.f359785d = a0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        a0 a0Var = this.f359785d;
        ProgressDialog progressDialog = a0Var.f359699d.f68904h;
        FindMContactInviteUI findMContactInviteUI = a0Var.f359699d;
        if (progressDialog != null) {
            progressDialog.dismiss();
            findMContactInviteUI.f68904h = null;
        }
        if (findMContactInviteUI.f68912s != null) {
            rg0.j1.d().s(v2helper.EMethodSetSendToNetworkOn, findMContactInviteUI.f68912s);
            findMContactInviteUI.f68912s = null;
        }
        l01.a.e(findMContactInviteUI.f68916w);
        findMContactInviteUI.hideVKB();
        findMContactInviteUI.N6(1);
    }
}
