package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class t0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f429333a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f429334b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f429335c;

    /* renamed from: d, reason: collision with root package name */
    public final ProgressBar f429336d;

    /* renamed from: e, reason: collision with root package name */
    public final WxRecyclerView f429337e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f429338f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderRefreshLayout f429339g;

    public t0(ConstraintLayout constraintLayout, TextView textView, FrameLayout frameLayout, ProgressBar progressBar, WxRecyclerView wxRecyclerView, TextView textView2, FinderRefreshLayout finderRefreshLayout, ConstraintLayout constraintLayout2) {
        this.f429333a = constraintLayout;
        this.f429334b = textView;
        this.f429335c = frameLayout;
        this.f429336d = progressBar;
        this.f429337e = wxRecyclerView;
        this.f429338f = textView2;
        this.f429339g = finderRefreshLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f429333a;
    }
}
