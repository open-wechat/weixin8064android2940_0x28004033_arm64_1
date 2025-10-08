package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f110502d;

    public b2(e2 e2Var) {
        this.f110502d = e2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditText editText = this.f110502d.f110609n;
        if (editText != null) {
            editText.setText("");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveSearchUIC$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
