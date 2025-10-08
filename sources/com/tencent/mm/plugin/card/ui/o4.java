package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gm1.b f89723d;

    public o4(q4 q4Var, gm1.b bVar) {
        this.f89723d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CellAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zIsChecked = ((CheckBox) view).isChecked();
        gm1.b bVar = this.f89723d;
        if (zIsChecked) {
            bVar.f254383w = true;
        } else {
            bVar.f254383w = false;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CellAdapter$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
