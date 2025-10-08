package cy4;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ub;

/* loaded from: classes7.dex */
public final class c extends ub {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f206855e;

    public c(y yVar) {
        this.f206855e = yVar;
    }

    @Override // com.tencent.mm.ui.ub
    public int a() {
        return 0;
    }

    @Override // com.tencent.mm.ui.ub
    public void c(MenuItem menuItem) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        y yVar = this.f206855e;
        int iI4 = yVar.i4();
        if (numValueOf != null && numValueOf.intValue() == iI4) {
            lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
            ((kq1.a) vVar).yc("yuanbao_chat_maxmum", "view_clk", ((kq1.a) vVar).Ia(yVar.getActivity()), 34004);
            yVar.g4();
            return;
        }
        oh5.g gVar = y.E;
        StringBuilder sb6 = new StringBuilder("[-] onRightTopBtnClickCb: unexpected item id: ");
        sb6.append(menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null);
        m2.e("MicroMsg.ExpandableHalfScreenChattingUIC", sb6.toString(), null);
    }
}
