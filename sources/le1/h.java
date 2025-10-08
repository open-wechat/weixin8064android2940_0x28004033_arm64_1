package le1;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h implements Runnable, View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public View f297957d;

    public h(View view) {
        this.f297957d = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f297957d;
        if (view == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPagePromptHelper$ToastViewDismissRunner", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/prompt/AppBrandPagePromptHelper$ToastViewDismissRunner", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.f297957d.getParent() instanceof ViewGroup) {
                ((ViewGroup) this.f297957d.getParent()).removeView(this.f297957d);
            }
        } finally {
            this.f297957d = null;
        }
    }
}
