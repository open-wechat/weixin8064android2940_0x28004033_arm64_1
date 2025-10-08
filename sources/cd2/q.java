package cd2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import s00.u0;

/* loaded from: classes.dex */
public final class q implements u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f23007a;

    public q(r rVar) {
        this.f23007a = rVar;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        if (i16 == 2) {
            View view = this.f23007a.f23015o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/status/Finder3rdLivePullDownView$updateFinderLiveObject$1$1", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/status/Finder3rdLivePullDownView$updateFinderLiveObject$1$1", "onLiveStatusCallback", "(JILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
