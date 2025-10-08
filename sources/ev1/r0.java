package ev1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.capture.StickerSelectFrame;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class r0 implements pj0.p {

    /* renamed from: a */
    public final /* synthetic */ StickerSelectFrame f224193a;

    public r0(StickerSelectFrame stickerSelectFrame) {
        this.f224193a = stickerSelectFrame;
    }

    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) {
        pu4.o task = (pu4.o) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        String str = task.f330818f.f183206e;
        StickerSelectFrame stickerSelectFrame = this.f224193a;
        if (kotlin.jvm.internal.o.b(str, stickerSelectFrame.f93149h)) {
            pj0.u uVar = pj0.u.f327774f;
            View view = stickerSelectFrame.f93147f;
            if (status == uVar) {
                view.setBackgroundResource(stickerSelectFrame.f93146e);
                View view2 = stickerSelectFrame.f93148g;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "notifyLoadingResult", "(Lcom/tencent/mm/loader/loader/WorkStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "notifyLoadingResult", "(Lcom/tencent/mm/loader/loader/WorkStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            view.setBackgroundResource(stickerSelectFrame.f93145d);
            View view3 = stickerSelectFrame.f93148g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "notifyLoadingResult", "(Lcom/tencent/mm/loader/loader/WorkStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/emojicapture/ui/capture/StickerSelectFrame", "notifyLoadingResult", "(Lcom/tencent/mm/loader/loader/WorkStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
