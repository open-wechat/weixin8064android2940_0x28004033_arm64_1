package ul2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f373996d;

    public m(n nVar) {
        this.f373996d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f373996d;
        m2.j(nVar.f374001e, "showFeedBackFrameOne", null);
        ViewGroup viewGroup = nVar.f374002f;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        View view = nVar.f374003g;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$showFeedBackFrameOne$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$showFeedBackFrameOne$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = nVar.f374004h;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$showFeedBackFrameOne$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/liveAdUtil/FinderLiveAdFeedbackWidget$showFeedBackFrameOne$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup2 = nVar.f374002f;
        if (viewGroup2 != null) {
            viewGroup2.setBackgroundResource(R.color.UN_BW_0_Alpha_0_5);
        }
    }
}
