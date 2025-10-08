package com.tencent.mm.plugin.appbrand.launching;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class ec implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fc f79716d;

    public ec(fc fcVar) {
        this.f79716d = fcVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/launching/ShowFallbackErrorReloadUITask$handleRequest$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        fc fcVar = this.f79716d;
        fcVar.closeByHomeButton = true;
        fcVar.finishProcess(null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/launching/ShowFallbackErrorReloadUITask$handleRequest$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
