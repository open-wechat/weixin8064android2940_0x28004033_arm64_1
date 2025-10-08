package com.tencent.mm.ui.conversation;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f194944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f194945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c5 f194946f;

    public l5(b4 b4Var, ViewGroup.LayoutParams layoutParams, c5 c5Var) {
        this.f194944d = b4Var;
        this.f194945e = layoutParams;
        this.f194946f = c5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b4 b4Var = this.f194944d;
        View view = b4Var.f194572t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$3", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$3", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b4Var.f194569q = 0;
        b4Var.f194571s.setLayoutParams(this.f194945e);
        View view2 = b4Var.f194571s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/conversation/FolderHelper$performItemCollapse$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        b4Var.f194571s.requestLayout();
        c5 c5Var = this.f194946f;
        if (c5Var != null) {
            ((i5) c5Var).a(b4Var);
        }
    }
}
