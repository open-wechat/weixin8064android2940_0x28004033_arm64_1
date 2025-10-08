package com.tencent.mm.pluginsdk.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f2 f179599d;

    public a2(f2 f2Var, MultiSelectContactView multiSelectContactView) {
        this.f179599d = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MultiSelectContactView multiSelectContactView = this.f179599d.f180405e;
        String str = (String) view.getTag();
        int i16 = MultiSelectContactView.f179491x;
        multiSelectContactView.g(str, true, true);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
