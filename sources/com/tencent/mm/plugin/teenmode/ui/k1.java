package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Button f163143d;

    /* renamed from: e */
    public final /* synthetic */ BindGuardianUI f163144e;

    public k1(Button button, BindGuardianUI bindGuardianUI) {
        this.f163143d = button;
        this.f163144e = bindGuardianUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/BindGuardianUI$updateView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Button button = this.f163143d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(button.getContext());
        BindGuardianUI bindGuardianUI = this.f163144e;
        r1Var.t(bindGuardianUI.getString(R.string.jrd));
        r1Var.g(bindGuardianUI.getString(R.string.jrc));
        r1Var.m(R.string.jre);
        r1Var.k(button.getContext().getResources().getColor(R.color.a31));
        r1Var.b(new j1(bindGuardianUI));
        r1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/BindGuardianUI$updateView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
