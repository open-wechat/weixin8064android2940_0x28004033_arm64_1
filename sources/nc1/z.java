package nc1;

import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;

/* loaded from: classes8.dex */
public class z implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309880d;

    public z(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309880d = appBrandIDCardUI;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandIDCardUI appBrandIDCardUI = this.f309880d;
        appBrandIDCardUI.setResult(0);
        appBrandIDCardUI.finish();
        return null;
    }
}
