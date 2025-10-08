package com.tencent.mm.ui;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class uh implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckBox f197712d;

    public uh(SingleChatInfoUI singleChatInfoUI, CheckBox checkBox) {
        this.f197712d = checkBox;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/SingleChatInfoUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f197712d.setChecked(!r7.isChecked());
        ie0.a.h(this, "com/tencent/mm/ui/SingleChatInfoUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
