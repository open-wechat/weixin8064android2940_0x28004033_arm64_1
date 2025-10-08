package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class hd implements qq4.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121642a;

    public hd(FinderSelectCoverUI finderSelectCoverUI) {
        this.f121642a = finderSelectCoverUI;
    }

    @Override // qq4.m
    public void a() {
        FinderSelectCoverUI finderSelectCoverUI = this.f121642a;
        View view = finderSelectCoverUI.f121042y;
        if (view == null) {
            kotlin.jvm.internal.o.o("footerView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMoveStop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMoveStop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = finderSelectCoverUI.f121037w;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("cropOperationLayout");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMoveStop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMoveStop", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // qq4.m
    public void b(Boolean bool) {
        if (kotlin.jvm.internal.o.b(bool, Boolean.TRUE)) {
            FinderSelectCoverUI finderSelectCoverUI = this.f121642a;
            View view = finderSelectCoverUI.f121042y;
            if (view == null) {
                kotlin.jvm.internal.o.o("footerView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMove", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMove", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = finderSelectCoverUI.f121037w;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("cropOperationLayout");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMove", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI$initEditor$2$2", "onTextMove", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // qq4.m
    public boolean c(gf0.p pVar) {
        return false;
    }
}
