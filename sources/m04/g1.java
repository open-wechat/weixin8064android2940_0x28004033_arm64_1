package m04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.t4;

/* loaded from: classes9.dex */
public final class g1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ t4 f301718d;

    /* renamed from: e */
    public final /* synthetic */ l1 f301719e;

    public g1(t4 t4Var, l1 l1Var) {
        this.f301718d = t4Var;
        this.f301719e = l1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setSheetSelectedListener$1");
        this.f301718d.onMMMenuItemSelected(menuItem, i16);
        this.f301719e.i(menuItem.getItemId());
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setSheetSelectedListener$1");
    }
}
