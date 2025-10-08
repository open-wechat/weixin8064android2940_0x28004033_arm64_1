package jn2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f281421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f281422e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f281423f;

    public e(View view, View view2, di5.a aVar) {
        this.f281421d = view;
        this.f281422e = view2;
        this.f281423f = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f281421d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper$lockSpeed$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper$lockSpeed$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f281422e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper$lockSpeed$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper$lockSpeed$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f281423f.invoke();
    }
}
