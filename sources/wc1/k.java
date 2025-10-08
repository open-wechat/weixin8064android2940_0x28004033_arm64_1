package wc1;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import tw4.t4;
import vt2.k1;
import vt2.l1;

/* loaded from: classes6.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGameRecordShareUI f390437d;

    public k(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390437d = wAGameRecordShareUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            l1 l1Var = (l1) n0.c(l1.class);
            WAGameRecordShareUI wAGameRecordShareUI = this.f390437d;
            k1 k1Var = wAGameRecordShareUI.f84954g;
            h hVar = new h(wAGameRecordShareUI);
            p0 p0Var = (p0) l1Var;
            p0Var.getClass();
            wv2.b.b(k1Var.f386084a, 3L, 103, 2, 0, k1Var.f386087d, k1Var.f386091h, k1Var.f386090g);
            ((t0) t0.f344539d).g(new com.tencent.mm.plugin.game.t0(p0Var, k1Var, hVar, wAGameRecordShareUI));
            return;
        }
        if (itemId == 1) {
            l1 l1Var2 = (l1) n0.c(l1.class);
            WAGameRecordShareUI wAGameRecordShareUI2 = this.f390437d;
            ((p0) l1Var2).sa(wAGameRecordShareUI2, wAGameRecordShareUI2.f84954g, 1, new i(wAGameRecordShareUI2));
            return;
        }
        if (itemId != 2) {
            m2.e("MicroMsg.WAGameRecordShareUI", "bottom sheet,error itemId", null);
            return;
        }
        l1 l1Var3 = (l1) n0.c(l1.class);
        WAGameRecordShareUI wAGameRecordShareUI3 = this.f390437d;
        ((p0) l1Var3).sa(wAGameRecordShareUI3, wAGameRecordShareUI3.f84954g, 2, new j(wAGameRecordShareUI3));
    }
}
