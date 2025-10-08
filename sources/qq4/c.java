package qq4;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f339108d;

    public c(d dVar) {
        this.f339108d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        View actionBar = this.f339108d.f339109a.f339129a.getActionBar();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(actionBar, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        actionBar.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(actionBar, "com/tencent/mm/presenter/DrawingPresenter$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
