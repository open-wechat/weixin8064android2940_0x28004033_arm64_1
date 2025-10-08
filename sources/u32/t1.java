package u32;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class t1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f369488d;

    /* renamed from: e */
    public final /* synthetic */ View f369489e;

    /* renamed from: f */
    public final /* synthetic */ w2 f369490f;

    /* renamed from: g */
    public final /* synthetic */ sf2.y0 f369491g;

    public t1(View view, View view2, w2 w2Var, sf2.y0 y0Var) {
        this.f369488d = view;
        this.f369489e = view2;
        this.f369490f = w2Var;
        this.f369491g = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$loadMoreL1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f369488d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$loadMoreL1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$loadMoreL1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f369489e;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$loadMoreL1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$loadMoreL1$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f369490f.f369371e.K(this.f369491g, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$loadMoreL1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
