package nc1;

import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardShowFrag;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;

/* loaded from: classes8.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309825d;

    public g0(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309825d = appBrandIDCardUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandIDCardShowFrag appBrandIDCardShowFrag = new AppBrandIDCardShowFrag();
        AppBrandIDCardUI appBrandIDCardUI = this.f309825d;
        appBrandIDCardUI.f84305e = appBrandIDCardShowFrag;
        ((AppBrandIDCardShowFrag) appBrandIDCardUI.f84305e).f84290d = appBrandIDCardUI.C;
        i2 i2VarBeginTransaction = appBrandIDCardUI.getSupportFragmentManager().beginTransaction();
        int i16 = AppBrandIDCardUI.D;
        i2VarBeginTransaction.k(R.id.f39875xj, appBrandIDCardUI.f84305e, null);
        i2VarBeginTransaction.e();
    }
}
