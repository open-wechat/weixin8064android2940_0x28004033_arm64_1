package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class lj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderSharePostUI f104514d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(FinderSharePostUI finderSharePostUI) {
        super(0);
        this.f104514d = finderSharePostUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSharePostUI finderSharePostUI = this.f104514d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = finderSharePostUI.f103801r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        View view = finderSharePostUI.f103804u;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderSharePostUI$showTipsDialog$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderSharePostUI$showTipsDialog$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
