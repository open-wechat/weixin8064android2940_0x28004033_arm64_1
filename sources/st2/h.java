package st2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f358909d;

    /* renamed from: e */
    public final /* synthetic */ j f358910e;

    public h(View view, j jVar) {
        this.f358909d = view;
        this.f358910e = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f358909d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/gallery/utils/AnimChangeVisibilityTask$doAnimUpdateViewVisibility$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/gallery/utils/AnimChangeVisibilityTask$doAnimUpdateViewVisibility$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        di5.a aVar = this.f358910e.f358914f;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
