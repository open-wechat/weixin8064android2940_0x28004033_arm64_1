package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f146994d;

    public u0(a1 a1Var) {
        this.f146994d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a1 a1Var = this.f146994d;
        if (a1Var.r() && a1Var.m()) {
            TextView textView = a1Var.f146912x;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view2 = a1Var.f146909u;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "hideSearchCategoryTitle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent", "hideSearchCategoryTitle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            a1Var.t();
            a1Var.n();
        } else {
            a1Var.c(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/component/MusicSearchInputComponent$initSearchInputViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
