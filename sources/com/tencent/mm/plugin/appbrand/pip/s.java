package com.tencent.mm.plugin.appbrand.pip;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.AppBrandPipContainerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f82455d;

    public s(y yVar) {
        this.f82455d = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandPipContainerView appBrandPipContainerView = this.f82455d.f82471a.f82427f;
        if (appBrandPipContainerView.H) {
            m2.j("MicroMsg.AppBrand.AppBrandPipContainerView", "showOnLoading", null);
            View view = appBrandPipContainerView.B;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "showOnLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/AppBrandPipContainerView", "showOnLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
