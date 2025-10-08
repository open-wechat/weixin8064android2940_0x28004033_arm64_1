package com.tencent.mm.plugin.appbrand.ui;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class k6 extends gi5.b {

    /* renamed from: b */
    public final /* synthetic */ AppBrandPreLoadingUI f84600b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(Object obj, AppBrandPreLoadingUI appBrandPreLoadingUI) {
        super(obj);
        this.f84600b = appBrandPreLoadingUI;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(property, "property");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
        if (!zBooleanValue || zBooleanValue2) {
            return;
        }
        AppBrandPreLoadingUI appBrandPreLoadingUI = this.f84600b;
        if (appBrandPreLoadingUI.f84162p != null) {
            Bundle bundle = Build.VERSION.SDK_INT >= 31 ? ActivityOptions.makeCustomAnimation(appBrandPreLoadingUI, 0, 0).toBundle() : null;
            Intent intent = appBrandPreLoadingUI.f84162p;
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundle);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(appBrandPreLoadingUI, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI$special$$inlined$observable$1", "afterChange", "(Lkotlin/reflect/KProperty;Ljava/lang/Object;Ljava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            appBrandPreLoadingUI.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(1));
            ie0.a.f(appBrandPreLoadingUI, "com/tencent/mm/plugin/appbrand/ui/AppBrandPreLoadingUI$special$$inlined$observable$1", "afterChange", "(Lkotlin/reflect/KProperty;Ljava/lang/Object;Ljava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            appBrandPreLoadingUI.f84162p = null;
        }
    }
}
