package vz0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f387274d;

    public w(View view) {
        this.f387274d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f387274d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/model/LoginUtil$Companion$updateLoginAsExdevice$1$show$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/model/LoginUtil$Companion$updateLoginAsExdevice$1$show$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
