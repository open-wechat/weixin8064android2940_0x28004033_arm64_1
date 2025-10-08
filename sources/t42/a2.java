package t42;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f360747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f360748e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f360749f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f360750g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(View view, View view2, ViewGroup viewGroup, View view3) {
        super(0);
        this.f360747d = view;
        this.f360748e = view2;
        this.f360749f = viewGroup;
        this.f360750g = view3;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f360747d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f360747d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f360748e;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/component/FeedBaseCardJumperObserver$originalExpandAnimate$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f360749f.animate().setDuration(300L).alpha(1.0f);
        View view4 = this.f360750g;
        if (view4.getVisibility() == 0) {
            view4.animate().setDuration(300L).alpha(1.0f);
        }
        return oh5.f0.f319900a;
    }
}
