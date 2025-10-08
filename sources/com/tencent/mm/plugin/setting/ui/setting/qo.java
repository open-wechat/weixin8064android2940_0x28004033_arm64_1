package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class qo implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f151944d;

    public qo(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f151944d = unfamiliarContactDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f151944d, 1, false);
        i1Var.f198461i = new oo(this);
        i1Var.f198469q = new po(this);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
