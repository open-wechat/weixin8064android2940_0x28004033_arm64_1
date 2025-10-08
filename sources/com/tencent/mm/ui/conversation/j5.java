package com.tencent.mm.ui.conversation;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f194881d;

    public j5(b4 b4Var) {
        this.f194881d = b4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b4 b4Var = this.f194881d;
        View view = b4Var.f194572t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = b4Var.f194571s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
