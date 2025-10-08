package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 f143800d;

    public d0(com.tencent.mm.ui.widget.dialog.h2 h2Var) {
        this.f143800d = h2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/offline/ui/OfflineErrorHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f143800d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/offline/ui/OfflineErrorHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
