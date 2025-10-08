package i52;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.z0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o implements z0 {

    /* renamed from: a */
    public final /* synthetic */ View f267097a;

    /* renamed from: b */
    public final /* synthetic */ FinderCommentShareDialogFragment f267098b;

    /* renamed from: c */
    public final /* synthetic */ i1 f267099c;

    public o(View view, FinderCommentShareDialogFragment finderCommentShareDialogFragment, i1 i1Var) {
        this.f267097a = view;
        this.f267098b = finderCommentShareDialogFragment;
        this.f267099c = i1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public final void onShow() {
        View view = this.f267097a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$onViewCreated$9", "onShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderCommentShareDialogFragment$onViewCreated$9", "onShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View container = this.f267097a;
        kotlin.jvm.internal.o.f(container, "$container");
        i1 i1Var = this.f267099c;
        View view2 = i1Var.Q;
        int measuredHeight = view2 != null ? view2.getMeasuredHeight() : 0;
        int measuredHeight2 = container.getMeasuredHeight();
        FinderCommentShareDialogFragment finderCommentShareDialogFragment = this.f267098b;
        FinderCommentShareDialogFragment.O(finderCommentShareDialogFragment, container, measuredHeight, measuredHeight2);
        ViewTreeObserver viewTreeObserver = container.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new n(container, finderCommentShareDialogFragment, i1Var));
        }
    }
}
