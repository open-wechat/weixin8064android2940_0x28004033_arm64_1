package sz0;

import android.app.ProgressDialog;
import android.content.Intent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes13.dex */
public class a implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ FindMContactAddUI f359698d;

    public a(FindMContactAddUI findMContactAddUI) {
        this.f359698d = findMContactAddUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        FindMContactAddUI findMContactAddUI = this.f359698d;
        ProgressDialog progressDialog = findMContactAddUI.f68886h;
        if (progressDialog != null) {
            progressDialog.dismiss();
            findMContactAddUI.f68886h = null;
        }
        if (findMContactAddUI.f68894s != null) {
            rg0.j1.d().s(30, findMContactAddUI.f68894s);
            findMContactAddUI.f68894s = null;
        }
        if (i16 == 4 && i17 == -24 && !x8.K0(str)) {
            ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(a3.f181960a, str);
            return;
        }
        String str2 = findMContactAddUI.f68895t;
        if (str2 == null || !str2.contains("2")) {
            findMContactAddUI.R6();
            return;
        }
        Intent intent = new Intent(findMContactAddUI, (Class<?>) FindMContactInviteUI.class);
        intent.putExtra("regsetinfo_ticket", findMContactAddUI.f68893r);
        intent.putExtra("login_type", findMContactAddUI.f68897v);
        intent.putExtra("regsetinfo_NextStyle", findMContactAddUI.f68896u);
        MMWizardActivity.O6(findMContactAddUI, intent);
    }
}
