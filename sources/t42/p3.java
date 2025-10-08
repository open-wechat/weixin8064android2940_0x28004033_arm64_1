package t42;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f361155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361156e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f361157f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(View view, View view2, View view3) {
        super(0);
        this.f361155d = view;
        this.f361156e = view2;
        this.f361157f = view3;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f361155d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f361156e;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f361157f;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f361156e;
        if (view4 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view4;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt != null) {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList4);
                    ie0.a.d(childAt, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.setAlpha(((Float) arrayList4.get(0)).floatValue());
                    ie0.a.f(childAt, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt.animate().alpha(1.0f).setDuration(250L).start();
                }
            }
        }
        View view5 = this.f361157f;
        if (view5 instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) view5;
            int childCount2 = viewGroup2.getChildCount();
            for (int i17 = 0; i17 < childCount2; i17++) {
                View childAt2 = viewGroup2.getChildAt(i17);
                if (childAt2 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList5);
                    ie0.a.d(childAt2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    childAt2.setAlpha(((Float) arrayList5.get(0)).floatValue());
                    ie0.a.f(childAt2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver$handleExpand$1$1", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
