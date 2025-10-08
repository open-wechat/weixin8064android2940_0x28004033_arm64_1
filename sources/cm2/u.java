package cm2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f25224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f25225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f25226f;

    public u(View view, ViewGroup viewGroup, int i16) {
        this.f25224d = view;
        this.f25225e = viewGroup;
        this.f25226f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f25224d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$8", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f25224d;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = this.f25225e.getHeight();
            view2.setLayoutParams(layoutParams);
        }
        View view3 = this.f25224d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$8", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/uniComments/convert/TextStatusFeedCommentLevel2Convert$onBindViewHolder$8", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.animate().alpha(0.0f).setDuration(1000L).setListener(new t(view2, this.f25226f)).start();
    }
}
