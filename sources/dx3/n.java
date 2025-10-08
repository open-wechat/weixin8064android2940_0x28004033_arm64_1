package dx3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.x0;
import tw4.t4;

/* loaded from: classes3.dex */
public final class n implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f216984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f216985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f216986f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f216987g;

    public n(x0 x0Var, String str, int i16, di5.l lVar) {
        this.f216984d = x0Var;
        this.f216985e = str;
        this.f216986f = i16;
        this.f216987g = lVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2");
        if (menuItem.getItemId() == 1) {
            kotlinx.coroutines.l.d(this.f216984d, null, null, new m(this.f216985e, this.f216986f, this.f216987g, null), 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2");
    }
}
