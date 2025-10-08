package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptDebugUI f94307d;

    public o(ExptDebugUI exptDebugUI) {
        this.f94307d = exptDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptDebugUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        ExptDebugUI exptDebugUI = this.f94307d;
        arrayList2.add(Integer.valueOf(exptDebugUI.q));
        oy1.e.Hb().Nc(0, arrayList2, null, null);
        exptDebugUI.m.setText(" del :" + exptDebugUI.q);
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptDebugUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
