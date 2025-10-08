package nc1;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class v implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309875d;

    public v(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309875d = appBrandIDCardUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = AppBrandIDCardUI.D;
        AppBrandIDCardUI appBrandIDCardUI = this.f309875d;
        appBrandIDCardUI.M6(16);
        if (TextUtils.isEmpty(appBrandIDCardUI.f84307g)) {
            m2.e("MicroMsg.AppBrandIDCardUI", "wecoin protocol url is null", null);
        } else {
            AppBrandIDCardUI.K6(appBrandIDCardUI, appBrandIDCardUI.f84307g);
        }
        return null;
    }
}
