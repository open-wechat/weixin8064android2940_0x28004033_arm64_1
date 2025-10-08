package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KvInfoUI f94295d;

    public e0(KvInfoUI kvInfoUI) {
        this.f94295d = kvInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/KvInfoUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        KvInfoUI kvInfoUI = this.f94295d;
        kvInfoUI.L6(kvInfoUI.e.getText().toString().trim());
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/KvInfoUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
