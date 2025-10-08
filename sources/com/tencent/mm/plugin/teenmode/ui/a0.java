package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationRequestUI f163020d;

    public a0(AuthorizationRequestUI authorizationRequestUI) {
        this.f163020d = authorizationRequestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/AuthorizationRequestUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((l44.a0) bv4.n0.c(l44.a0.class)).zb(this.f163020d, 101);
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/AuthorizationRequestUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
