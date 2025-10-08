package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class ib extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ TextStatusHalfScreenLikeListUI f164065a;

    public ib(TextStatusHalfScreenLikeListUI textStatusHalfScreenLikeListUI) {
        this.f164065a = textStatusHalfScreenLikeListUI;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        TextStatusHalfScreenLikeListUI textStatusHalfScreenLikeListUI = this.f164065a;
        View view = textStatusHalfScreenLikeListUI.f163695i;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusHalfScreenLikeListUI$initData$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/TextStatusHalfScreenLikeListUI$initData$1", "onChanged", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (textStatusHalfScreenLikeListUI.f163692f.isEmpty()) {
            TextView textView = textStatusHalfScreenLikeListUI.f163694h;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            return;
        }
        TextView textView2 = textStatusHalfScreenLikeListUI.f163694h;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }
}
