package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.WeAppOpenUICallbackIPCProxy;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f85907d;

    public d0(AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f85907d = appBrandInitConfigWC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandInitConfigWC appBrandInitConfigWC = this.f85907d;
        WeAppOpenUICallbackIPCProxy weAppOpenUICallbackIPCProxy = appBrandInitConfigWC.f72877p2;
        if (weAppOpenUICallbackIPCProxy == null) {
            new HalfScreenManger$EventOnHalfPageCommonHeaderShareButtonClick(appBrandInitConfigWC.D1.f72952w.f72970e).e();
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String token = appBrandInitConfigWC.D1.f72952w.f72970e;
        kotlin.jvm.internal.o.g(token, "token");
        weAppOpenUICallbackIPCProxy.f79605f.a(new IPCString(token));
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$trySetupHalfScreenCapsuleBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
