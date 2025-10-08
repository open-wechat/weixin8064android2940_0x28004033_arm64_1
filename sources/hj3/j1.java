package hj3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f262202d;

    public j1(View view) {
        this.f262202d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f262202d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorPanelHolder$setShow$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorPanelHolder$setShow$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f262202d;
        view2.setTranslationY(view2.getHeight());
        view2.animate().translationY(0.0f).start();
    }
}
