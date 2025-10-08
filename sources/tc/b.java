package tc;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f363410d;

    public b(f fVar) {
        this.f363410d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f363410d;
        View view = fVar.f363414d;
        if (view == null) {
            return;
        }
        rc.c.c("MicroMsg.AppBrandUIdRootFrameLayout", "hideInactivePanelView, mPanel %s", view.getClass().getSimpleName());
        for (int i16 = 0; i16 < fVar.getChildCount(); i16++) {
            View childAt = fVar.getChildAt(i16);
            if (childAt != null && childAt != fVar.f363415e && childAt != fVar.f363414d) {
                fVar.getClass();
                if (childAt != null && childAt.getVisibility() != 8) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(childAt, arrayList.toArray(), "com/tencent/liteapp/utils/AppBrandInputRootFrameLayout", "fast_setVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(childAt, "com/tencent/liteapp/utils/AppBrandInputRootFrameLayout", "fast_setVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
        }
    }
}
