package i52;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes2.dex */
public final class n implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f267093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentShareDialogFragment f267094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f267095f;

    public n(View view, FinderCommentShareDialogFragment finderCommentShareDialogFragment, i1 i1Var) {
        this.f267093d = view;
        this.f267094e = finderCommentShareDialogFragment;
        this.f267095f = i1Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View container = this.f267093d;
        ViewTreeObserver viewTreeObserver = container.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        kotlin.jvm.internal.o.f(container, "$container");
        View view = this.f267095f.Q;
        FinderCommentShareDialogFragment.O(this.f267094e, container, view != null ? view.getMeasuredHeight() : 0, container.getMeasuredHeight());
    }
}
