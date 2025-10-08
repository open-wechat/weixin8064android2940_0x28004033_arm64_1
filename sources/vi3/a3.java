package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f382472d;

    public a3(e3 e3Var) {
        this.f382472d = e3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewC = this.f382472d.c();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initLogic$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewC, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordMenuBeautyPlugin$initLogic$2$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
