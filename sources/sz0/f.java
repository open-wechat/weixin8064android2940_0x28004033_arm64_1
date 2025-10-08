package sz0;

import android.app.ProgressDialog;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v3;

/* loaded from: classes13.dex */
public class f implements v3 {

    /* renamed from: a */
    public final /* synthetic */ FindMContactAddUI f359725a;

    public f(FindMContactAddUI findMContactAddUI) {
        this.f359725a = findMContactAddUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        FindMContactAddUI findMContactAddUI = this.f359725a;
        try {
            findMContactAddUI.f68898w = qo4.b.e(findMContactAddUI);
        } catch (Exception e16) {
            m2.n("MicroMsg.FindMContactAddUI", e16, "", new Object[0]);
        }
        rz0.m0 m0Var = findMContactAddUI.f68885g;
        m0Var.f350964g = findMContactAddUI.f68898w;
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        rg0.j1.b().c();
        nz0.k.da().getClass();
        m0Var.g(null);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        FindMContactAddUI findMContactAddUI = this.f359725a;
        ProgressDialog progressDialog = findMContactAddUI.f68886h;
        if (progressDialog != null) {
            progressDialog.dismiss();
            findMContactAddUI.f68886h = null;
        }
        findMContactAddUI.f68885g.notifyDataSetChanged();
        return false;
    }

    public String toString() {
        return super.toString() + "|listMFriendData";
    }
}
