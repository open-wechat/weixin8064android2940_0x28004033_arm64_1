package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x8 f152002d;

    public s8(x8 x8Var) {
        this.f152002d = x8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsBindEmailUIC$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x8 x8Var = this.f152002d;
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(x8Var.getActivity());
        String string = x8Var.getActivity().getString(R.string.o7n);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.f198335s = string;
        f0Var.f(R.string.j0b);
        aVar.E = new u8(x8Var);
        f0Var.e(R.string.n95);
        aVar.A = true;
        f0Var.b(true).show();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsBindEmailUIC$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
