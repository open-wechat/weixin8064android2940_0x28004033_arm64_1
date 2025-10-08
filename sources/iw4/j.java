package iw4;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f274847d;

    public j(l lVar) {
        this.f274847d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f274847d.f274849b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/anim/content/SizeAnimController$requestGone$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/anim/content/SizeAnimController$requestGone$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
