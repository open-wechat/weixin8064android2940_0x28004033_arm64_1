package sz0;

import android.app.ProgressDialog;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v3;

/* loaded from: classes13.dex */
public class r implements v3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359767a;

    public r(FindMContactInviteUI findMContactInviteUI) {
        this.f359767a = findMContactInviteUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        FindMContactInviteUI findMContactInviteUI = this.f359767a;
        try {
            findMContactInviteUI.f68915v = qo4.b.e(findMContactInviteUI);
        } catch (Exception e16) {
            m2.n("MicroMsg.FindMContactInviteUI", e16, "", new Object[0]);
        }
        rz0.m0 m0Var = findMContactInviteUI.f68903g;
        m0Var.f350964g = findMContactInviteUI.f68915v;
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        rg0.j1.b().c();
        nz0.k.da().getClass();
        m0Var.g(null);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        FindMContactInviteUI findMContactInviteUI = this.f359767a;
        ProgressDialog progressDialog = findMContactInviteUI.f68904h;
        if (progressDialog != null) {
            progressDialog.dismiss();
            findMContactInviteUI.f68904h = null;
        }
        findMContactInviteUI.f68903g.notifyDataSetChanged();
        return false;
    }

    public String toString() {
        return super.toString() + "|listMFriendData";
    }
}
