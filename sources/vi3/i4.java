package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f382569d;

    public i4(m4 m4Var) {
        this.f382569d = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewA = this.f382569d.a();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initLogic$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuFilterPlugin$initLogic$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
