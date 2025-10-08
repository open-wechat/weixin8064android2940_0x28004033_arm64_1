package nc1;

import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;

/* loaded from: classes8.dex */
public class y implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309879d;

    public y(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309879d = appBrandIDCardUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        AppBrandIDCardUI appBrandIDCardUI = this.f309879d;
        if (zBooleanValue) {
            int i16 = AppBrandIDCardUI.D;
            appBrandIDCardUI.M6(14);
            return null;
        }
        int i17 = AppBrandIDCardUI.D;
        appBrandIDCardUI.M6(15);
        return null;
    }
}
