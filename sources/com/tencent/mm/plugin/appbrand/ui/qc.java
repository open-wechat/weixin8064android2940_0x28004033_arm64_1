package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class qc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sc f84741d;

    public qc(sc scVar) {
        this.f84741d = scVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/FakeNativeSnapshotDisplayLoadingSplash$setupActionBarLoading$1$onViewAttachedToWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.appbrand.k6 runtime = this.f84741d.getRuntime();
        if (runtime != null) {
            runtime.O();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/FakeNativeSnapshotDisplayLoadingSplash$setupActionBarLoading$1$onViewAttachedToWindow$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
