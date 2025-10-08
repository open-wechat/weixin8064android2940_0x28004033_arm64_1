package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptDebugUI f94301d;

    public k(ExptDebugUI exptDebugUI) {
        this.f94301d = exptDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptDebugUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExptDebugUI exptDebugUI = this.f94301d;
        oy1.e.Hb().Rb(exptDebugUI.p.getText().toString().trim());
        exptDebugUI.p.setText("");
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptDebugUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
