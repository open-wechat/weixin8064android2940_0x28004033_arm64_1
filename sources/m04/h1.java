package m04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.t4;

/* loaded from: classes9.dex */
public final class h1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f301732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f301733e;

    public h1(t4 t4Var, l1 l1Var) {
        this.f301732d = t4Var;
        this.f301733e = l1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setSheetSelectedListener$2");
        this.f301732d.onMMMenuItemSelected(menuItem, i16);
        this.f301733e.i(menuItem.getItemId());
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setSheetSelectedListener$2");
    }
}
