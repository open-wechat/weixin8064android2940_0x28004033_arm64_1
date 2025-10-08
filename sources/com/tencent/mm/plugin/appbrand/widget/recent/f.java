package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.m7;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandCapsuleHomeButton;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCloseTaskView f86694d;

    public f(AppBrandCloseTaskView appBrandCloseTaskView) {
        this.f86694d = appBrandCloseTaskView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCloseTaskView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandCloseTaskView appBrandCloseTaskView = this.f86694d;
        if (appBrandCloseTaskView.getTaskViewListener() != null) {
            final m7 m7Var = (m7) appBrandCloseTaskView.getTaskViewListener();
            m7Var.getClass();
            m2.j("MicroMsg.AppBrandPageViewWC", "onClickHome", null);
            h7 h7Var = m7Var.f81778c;
            h7Var.L1 = 4;
            h7Var.J1.a();
            h7Var.K1 = false;
            x3.i(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.m7$$a
                @Override // java.lang.Runnable
                public final void run() {
                    cb1.i iVar = m7Var.f81778c.T1().f70493y.f21685c;
                    if (iVar == null) {
                        kotlin.jvm.internal.o.o("capsuleBarView");
                        throw null;
                    }
                    AppBrandCapsuleHomeButton capsuleHomeButton = iVar.getCapsuleHomeButton();
                    kotlin.jvm.internal.o.f(capsuleHomeButton, "getCapsuleHomeButton(...)");
                    capsuleHomeButton.performClick();
                }
            }, 250L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCloseTaskView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
