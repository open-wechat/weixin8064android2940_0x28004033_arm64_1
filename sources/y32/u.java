package y32;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class u implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429340a;

    public u(FrameLayout frameLayout, FrameLayout frameLayout2, CoordinatorLayout coordinatorLayout, RecyclerView recyclerView, FinderRefreshLayout finderRefreshLayout) {
        this.f429340a = frameLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f429340a;
    }
}
