package kz3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class n0 extends g {

    /* renamed from: f */
    public final oh5.g f294739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294739f = oh5.h.a(new m0(this));
    }

    @Override // kz3.g
    public boolean i(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        if (menuItem.getItemId() == 4 || menuItem.getItemId() == 28 || menuItem.getItemId() == 30 || menuItem.getItemId() == 5 || menuItem.getItemId() == 3 || menuItem.getItemId() == 32 || menuItem.getItemId() == 10 || menuItem.getItemId() == 22 || menuItem.getItemId() == 2 || menuItem.getItemId() == 23 || menuItem.getItemId() == 24) {
            nz3.p pVarC = c();
            if (pVarC == null) {
                super.i(menuItem, i16);
                SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
                return false;
            }
            ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ga(12076, "FavFeedCount", pVarC.f1());
        }
        super.i(menuItem, i16);
        SnsMethodCalculate.markEndTimeMs("handleMenuClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveLinkClick");
        return false;
    }
}
