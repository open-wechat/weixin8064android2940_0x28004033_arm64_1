package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindGuardianUI f163116d;

    public h1(BindGuardianUI bindGuardianUI) {
        this.f163116d = bindGuardianUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/BindGuardianUI$updateView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BindGuardianUI.f162927i;
        this.f163116d.L6(false);
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/BindGuardianUI$updateView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
