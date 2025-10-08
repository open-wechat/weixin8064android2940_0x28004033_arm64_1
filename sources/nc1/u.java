package nc1;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneNumberManagerUI;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class u implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309873d;

    public u(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309873d = appBrandIDCardUI;
    }

    @Override // di5.a
    public Object invoke() throws ClassNotFoundException {
        AppBrandIDCardUI appBrandIDCardUI = this.f309873d;
        Intent intent = new Intent(appBrandIDCardUI.getContext(), (Class<?>) PhoneNumberManagerUI.class);
        intent.putExtra("APPID", appBrandIDCardUI.f84306f);
        boolean z16 = x8.f182599a;
        intent.putExtra("PAGEPATH", "");
        appBrandIDCardUI.startActivityForResult(intent, 10001);
        return null;
    }
}
