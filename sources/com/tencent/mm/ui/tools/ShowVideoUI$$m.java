package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final /* synthetic */ class ShowVideoUI$$m implements a12.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f197010a;

    public final void a(boolean z16) {
        View view = this.f197010a;
        int i16 = ShowVideoUI.N;
        int i17 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tools/ShowVideoUI", "lambda$initJumpChat$8", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/tools/ShowVideoUI", "lambda$initJumpChat$8", "(Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
