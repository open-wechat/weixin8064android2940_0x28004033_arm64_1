package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163202d;

    public q(AuthorizationDetailUI authorizationDetailUI) {
        this.f163202d = authorizationDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/AuthorizationDetailUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f163202d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/AuthorizationDetailUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
