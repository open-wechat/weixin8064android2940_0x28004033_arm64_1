package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s5 f126522d;

    /* renamed from: e */
    public final /* synthetic */ View f126523e;

    public h5(s5 s5Var, View view) {
        this.f126522d = s5Var;
        this.f126523e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderBaseCreateAccountHalfScreenUIC$initView$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s5 s5Var = this.f126522d;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = s5Var.f127729d;
        CheckBox checkBox = (v1Var == null || (view2 = v1Var.f198618f) == null) ? null : (CheckBox) view2.findViewById(R.id.g4b);
        if (checkBox != null) {
            checkBox.setChecked(!checkBox.isChecked());
        }
        this.f126523e.setContentDescription(checkBox != null && checkBox.isChecked() ? s5Var.getContext().getString(R.string.d_) : s5Var.getContext().getString(R.string.db));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBaseCreateAccountHalfScreenUIC$initView$2$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
