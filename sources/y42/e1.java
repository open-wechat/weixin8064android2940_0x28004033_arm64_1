package y42;

import com.tencent.mm.plugin.finder.feed.b7;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;

/* loaded from: classes2.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentDrawer f429530d;

    public e1(FinderCommentDrawer finderCommentDrawer) {
        this.f429530d = finderCommentDrawer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b7 presenter = this.f429530d.getPresenter();
        if (presenter != null) {
            presenter.j0(true);
        }
    }
}
