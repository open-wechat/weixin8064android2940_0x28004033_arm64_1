package vk2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.r0 f383898d;

    public u(c75.r0 r0Var) {
        this.f383898d = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f383898d.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$_onBindViewHolder$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/shopping/adapter/FinderLiveShoppingListAdapter$_onBindViewHolder$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
