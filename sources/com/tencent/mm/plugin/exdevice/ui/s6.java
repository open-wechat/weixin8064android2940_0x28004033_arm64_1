package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class s6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94116d;

    public s6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94116d = exdeviceRankInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = ExdeviceRankInfoUI.W;
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94116d;
        exdeviceRankInfoUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) exdeviceRankInfoUI.getContext(), 1, false);
        i1Var.f198461i = new k6(exdeviceRankInfoUI);
        i1Var.f198469q = new l6(exdeviceRankInfoUI);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
