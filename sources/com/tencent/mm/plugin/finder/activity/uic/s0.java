package com.tencent.mm.plugin.finder.activity.uic;

import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96458d;

    public s0(c1 c1Var) {
        this.f96458d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckBox checkBox = this.f96458d.f96364r;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        checkBox.setChecked(!checkBox.isChecked());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
