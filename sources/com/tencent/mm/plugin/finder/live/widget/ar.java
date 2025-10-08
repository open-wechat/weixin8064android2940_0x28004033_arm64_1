package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ar implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cr f111274d;

    public ar(cr crVar) {
        this.f111274d = crVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cr crVar = this.f111274d;
        crVar.T(4);
        View.OnClickListener onClickListener = crVar.f111480t1;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        Object systemService = crVar.f111497e.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        MMEditText mMEditText = crVar.N;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descEdt");
            throw null;
        }
        inputMethodManager.hideSoftInputFromWindow(mMEditText.getWindowToken(), 0);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
