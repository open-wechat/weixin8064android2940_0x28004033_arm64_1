package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class la implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f121781d;

    public la(ArrayList arrayList) {
        this.f121781d = arrayList;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ArrayList<View> arrayList = this.f121781d;
        for (View view : arrayList) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderMsgFeedDetailUI$showThankTips$1$1$1$1$2", "onDismiss", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderMsgFeedDetailUI$showThankTips$1$1$1$1$2", "onDismiss", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        arrayList.clear();
    }
}
