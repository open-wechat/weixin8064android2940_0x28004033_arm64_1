package t42;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f360827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f360828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f360829f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(View view, View view2, View view3) {
        super(0);
        this.f360827d = view;
        this.f360828e = view2;
        this.f360829f = view3;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f360827d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f360827d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f360828e;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f360829f;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/feed/component/FinderBaseCarouseCardJumperObserver$expandAnimateViewChange$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view5 = this.f360829f;
        view5.animate().cancel();
        view5.animate().alpha(1.0f).setDuration(100L).start();
        return oh5.f0.f319900a;
    }
}
