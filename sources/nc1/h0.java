package nc1;

import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardVerifyPwdFrag;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309828d;

    public h0(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309828d = appBrandIDCardUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandIDCardVerifyPwdFrag appBrandIDCardVerifyPwdFrag = new AppBrandIDCardVerifyPwdFrag();
        AppBrandIDCardUI appBrandIDCardUI = this.f309828d;
        appBrandIDCardUI.f84305e = appBrandIDCardVerifyPwdFrag;
        ((AppBrandIDCardVerifyPwdFrag) appBrandIDCardUI.f84305e).f84324d = appBrandIDCardUI.C;
        i2 i2VarBeginTransaction = appBrandIDCardUI.getSupportFragmentManager().beginTransaction();
        int i16 = AppBrandIDCardUI.D;
        i2VarBeginTransaction.k(R.id.f39875xj, appBrandIDCardUI.f84305e, null);
        i2VarBeginTransaction.e();
    }
}
