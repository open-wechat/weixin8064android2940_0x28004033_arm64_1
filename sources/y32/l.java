package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class l implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429242a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429243b;

    /* renamed from: c, reason: collision with root package name */
    public final WxRecyclerView f429244c;

    /* renamed from: d, reason: collision with root package name */
    public final FinderRefreshLayout f429245d;

    /* renamed from: e, reason: collision with root package name */
    public final ProgressBar f429246e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f429247f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f429248g;

    public l(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, WxRecyclerView wxRecyclerView, FinderRefreshLayout finderRefreshLayout, ProgressBar progressBar, TextView textView, TextView textView2) {
        this.f429242a = frameLayout;
        this.f429243b = frameLayout3;
        this.f429244c = wxRecyclerView;
        this.f429245d = finderRefreshLayout;
        this.f429246e = progressBar;
        this.f429247f = textView;
        this.f429248g = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f429242a;
    }
}
