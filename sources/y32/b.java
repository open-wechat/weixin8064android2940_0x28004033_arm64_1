package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429094a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f429095b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f429096c;

    /* renamed from: d, reason: collision with root package name */
    public final WxRecyclerView f429097d;

    /* renamed from: e, reason: collision with root package name */
    public final ProgressBar f429098e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderRefreshLayout f429099f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f429100g;

    public b(FrameLayout frameLayout, FrameLayout frameLayout2, TextView textView, FrameLayout frameLayout3, WxRecyclerView wxRecyclerView, ProgressBar progressBar, FinderRefreshLayout finderRefreshLayout, TextView textView2) {
        this.f429094a = frameLayout;
        this.f429095b = textView;
        this.f429096c = frameLayout3;
        this.f429097d = wxRecyclerView;
        this.f429098e = progressBar;
        this.f429099f = finderRefreshLayout;
        this.f429100g = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f429094a;
    }
}
