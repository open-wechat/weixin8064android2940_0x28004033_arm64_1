package nc1;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberAddUI;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;

/* loaded from: classes8.dex */
public class a0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309809d;

    public a0(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309809d = appBrandIDCardUI;
    }

    @Override // di5.a
    public Object invoke() throws ClassNotFoundException {
        AppBrandIDCardUI appBrandIDCardUI = this.f309809d;
        Intent intent = new Intent(appBrandIDCardUI.getContext(), (Class<?>) PhoneNumberAddUI.class);
        intent.putExtra("APPID", appBrandIDCardUI.f84306f);
        appBrandIDCardUI.startActivityForResult(intent, 10000);
        return null;
    }
}
