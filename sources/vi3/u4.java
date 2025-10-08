package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i5 f382733d;

    public u4(i5 i5Var) {
        this.f382733d = i5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewB = this.f382733d.b();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewB, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initLogic$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewB, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuRatioPlugin$initLogic$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
