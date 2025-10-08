package xk3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t4;

/* loaded from: classes6.dex */
public class b implements t4 {

    /* renamed from: d */
    public final /* synthetic */ i f424456d;

    public b(i iVar) {
        this.f424456d = iVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        i iVar = this.f424456d;
        if (itemId == 0) {
            if (x8.K0(iVar.f424481d.D)) {
                m2.s("MicroMsg.BankRemitBankcardInputUI", "paylist url is null", null);
            } else {
                com.tencent.mm.wallet_core.ui.r1.Y(iVar.f424481d.getContext(), iVar.f424481d.D, false);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14673, 6);
            return;
        }
        if (itemId != 1) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(iVar.f424481d.getContext(), "https://" + w9.a(R.string.fy2) + "/touch/scene_product.html?scene_id=kf4568", true);
    }
}
