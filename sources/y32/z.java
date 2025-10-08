package y32;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class z implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429378a;

    /* renamed from: b, reason: collision with root package name */
    public final WxRecyclerView f429379b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderRefreshLayout f429380c;

    public z(FrameLayout frameLayout, FrameLayout frameLayout2, WxRecyclerView wxRecyclerView, FinderRefreshLayout finderRefreshLayout) {
        this.f429378a = frameLayout;
        this.f429379b = wxRecyclerView;
        this.f429380c = finderRefreshLayout;
    }

    public static z a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i16 = R.id.f42764la3;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(view, R.id.f42764la3);
        if (wxRecyclerView != null) {
            i16 = R.id.lr8;
            FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) q5.b.a(view, R.id.lr8);
            if (finderRefreshLayout != null) {
                return new z(frameLayout, frameLayout, wxRecyclerView, finderRefreshLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f429378a;
    }
}
