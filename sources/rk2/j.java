package rk2;

import android.view.View;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import kotlin.jvm.internal.q;
import y32.u;

/* loaded from: classes2.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMixSearchFeedFragment f346761d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderMixSearchFeedFragment finderMixSearchFeedFragment) {
        super(0);
        this.f346761d = finderMixSearchFeedFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f346761d.getView();
        kotlin.jvm.internal.o.d(view);
        FrameLayout frameLayout = (FrameLayout) view;
        int i16 = R.id.l9m;
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) q5.b.a(view, R.id.l9m);
        if (coordinatorLayout != null) {
            i16 = R.id.lqa;
            RecyclerView recyclerView = (RecyclerView) q5.b.a(view, R.id.lqa);
            if (recyclerView != null) {
                i16 = R.id.m6e;
                FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) q5.b.a(view, R.id.m6e);
                if (finderRefreshLayout != null) {
                    return new u(frameLayout, frameLayout, coordinatorLayout, recyclerView, finderRefreshLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }
}
