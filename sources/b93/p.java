package b93;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f13421d;

    public p(v vVar) {
        this.f13421d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f13421d;
        s83.c cVar = vVar.f13431d;
        if (cVar != null) {
            if ((cVar != null ? cVar.getContentView() : null) != null) {
                s83.c cVar2 = vVar.f13431d;
                View contentView = cVar2 != null ? cVar2.getContentView() : null;
                if (contentView == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/helper/PageMultiTaskHelper$finishPage$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(contentView, "com/tencent/mm/plugin/multitask/helper/PageMultiTaskHelper$finishPage$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
