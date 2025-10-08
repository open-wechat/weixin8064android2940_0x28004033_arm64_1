package ei2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f221539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f221540e;

    public c(boolean z16, View view) {
        this.f221539d = z16;
        this.f221540e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        if (this.f221539d || (view = this.f221540e) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC$animBtnLayout$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC$animBtnLayout$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
