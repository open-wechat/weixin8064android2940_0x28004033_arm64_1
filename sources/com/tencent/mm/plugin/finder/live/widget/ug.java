package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ug implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ah f113306d;

    public ug(ah ahVar) {
        this.f113306d = ahVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget$updateViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ah ahVar = this.f113306d;
        EditText editText = ahVar.f111252o;
        editText.setVisibility(0);
        ahVar.f111251n.setVisibility(8);
        View view2 = ahVar.f111256s;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget", "changeToInputMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget", "changeToInputMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        editText.requestFocus();
        editText.setSelection(editText.getText().length());
        Object systemService = ahVar.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansModifyGiftWidget$updateViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
