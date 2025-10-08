package t42;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.w26;

/* loaded from: classes2.dex */
public final class s3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b52.h f361217d;

    /* renamed from: e */
    public final /* synthetic */ b52.h f361218e;

    /* renamed from: f */
    public final /* synthetic */ t3 f361219f;

    /* renamed from: g */
    public final /* synthetic */ long f361220g;

    public s3(b52.h hVar, b52.h hVar2, t3 t3Var, long j16) {
        this.f361217d = hVar;
        this.f361218e = hVar2;
        this.f361219f = t3Var;
        this.f361220g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        b52.h hVar = this.f361217d;
        View view = hVar.f12655d;
        b52.h hVar2 = this.f361218e;
        View view2 = hVar2.f12655d;
        t3 t3Var = this.f361219f;
        long j16 = this.f361220g;
        if (view == null || view2 == null) {
            return;
        }
        w26 w26Var = hVar.f12660i;
        if (w26Var != null && w26Var.getInteger(2) == 0) {
            w26 w26Var2 = hVar2.f12660i;
            if (w26Var2 != null && w26Var2.getInteger(2) == 5) {
                View view3 = hVar.f12655d;
                View view4 = hVar2.f12655d;
                if (view3 == null || view4 == null) {
                    return;
                }
                w26 w26Var3 = hVar2.f12660i;
                t3Var.F(j16, w26Var3 != null ? w26Var3.getInteger(2) : -1);
                View viewFindViewById2 = view3.findViewById(R.id.h1u);
                if (viewFindViewById2 == null || (viewFindViewById = view4.findViewById(R.id.h1u)) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver", "handleExpand", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver", "handleExpand", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver", "handleExpand", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/component/FeedJumperCombinationLayoutObserver", "handleExpand", "(Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.post(new q3(viewFindViewById2, t3Var, viewFindViewById, view4));
                return;
            }
        }
        hVar.g(200L, view, true, new r3(t3Var, j16, hVar2, view2));
    }
}
