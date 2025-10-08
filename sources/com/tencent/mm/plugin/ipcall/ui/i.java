package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class i implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f134379d;

    public i(o oVar) {
        this.f134379d = oVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/DialPadController$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o oVar = this.f134379d;
        if (oVar.f134491r) {
            oVar.f134485l = "+";
            oVar.f134475b.setText("+");
        } else {
            oVar.f134478e.setText("");
            oVar.f134486m = "";
            oVar.e("", -1);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/ipcall/ui/DialPadController$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
