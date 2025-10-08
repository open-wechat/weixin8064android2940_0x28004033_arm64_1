package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l0 f80681d;

    public d0(l0 l0Var) {
        this.f80681d = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.lifecycle.o lifecycle;
        Activity activityU = this.f80681d.f80758a.U();
        if (activityU == null) {
            return;
        }
        final le1.j jVar = new le1.j(activityU, true);
        jVar.a(activityU.getString(R.string.lbn));
        View viewFindViewById = jVar.getContentView().findViewById(R.id.lbi);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast", "setLoading", "(Z)Lcom/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast", "setLoading", "(Z)Lcom/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPopupToast;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = jVar.f297966e;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        AppCompatActivity appCompatActivity = activityU instanceof AppCompatActivity ? (AppCompatActivity) activityU : null;
        if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
            lifecycle.a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.NewSDKInvokeProcess$navigateBack$1$1$1
                @Override // androidx.lifecycle.f, androidx.lifecycle.h
                public void onDestroy(androidx.lifecycle.y owner) {
                    kotlin.jvm.internal.o.g(owner, "owner");
                    jVar.dismiss();
                }
            });
        }
        jVar.b(Database.DictDefaultMatchValue);
    }
}
