package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.m7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCloseTaskView f86691d;

    public e(AppBrandCloseTaskView appBrandCloseTaskView) {
        this.f86691d = appBrandCloseTaskView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCloseTaskView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandCloseTaskView appBrandCloseTaskView = this.f86691d;
        if (appBrandCloseTaskView.getTaskViewListener() != null) {
            m7 m7Var = (m7) appBrandCloseTaskView.getTaskViewListener();
            m7Var.getClass();
            m2.j("MicroMsg.AppBrandPageViewWC", "onClickClose", null);
            h7 h7Var = m7Var.f81778c;
            h7Var.L1 = 2;
            h7Var.K1 = false;
            h7Var.J1.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCloseTaskView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
