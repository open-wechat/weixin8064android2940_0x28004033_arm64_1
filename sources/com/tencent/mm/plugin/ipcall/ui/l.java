package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f134418d;

    public l(o oVar) {
        this.f134418d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/DialPadController$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f134418d;
        oVar.f134476c.setCursorVisible(true);
        oVar.f134482i.hideVKB();
        oVar.f134494u = true;
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/DialPadController$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
