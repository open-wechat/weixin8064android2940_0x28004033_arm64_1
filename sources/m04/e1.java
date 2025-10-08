package m04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.t4;

/* loaded from: classes9.dex */
public final class e1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f301707d;

    public e1(t4 t4Var) {
        this.f301707d = t4Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setOnFooterMenuSelectedListener$1");
        this.f301707d.onMMMenuItemSelected(menuItem, i16);
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$setOnFooterMenuSelectedListener$1");
    }
}
