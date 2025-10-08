package m04;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.t4;

/* loaded from: classes.dex */
public final class k1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f301756d;

    public k1(di5.a aVar) {
        this.f301756d = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$updateSheetMenus$3");
        di5.a aVar = this.f301756d;
        if (aVar != null) {
            aVar.invoke();
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$updateSheetMenus$3");
    }
}
