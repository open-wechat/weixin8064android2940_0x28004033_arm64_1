package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f382467d;

    public a(View view) {
        this.f382467d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f382467d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin$hideIndicator$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitIndicatorPlugin$hideIndicator$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
