package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class hd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ id f84545d;

    public hd(id idVar) {
        this.f84545d = idVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/SimplifiedActionBarForPluginSplash$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f84545d.f84561d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/SimplifiedActionBarForPluginSplash$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
