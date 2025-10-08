package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class s0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f429319a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f429320b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f429321c;

    /* renamed from: d, reason: collision with root package name */
    public final ProgressBar f429322d;

    /* renamed from: e, reason: collision with root package name */
    public final WxRecyclerView f429323e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f429324f;

    /* renamed from: g, reason: collision with root package name */
    public final FinderRefreshLayout f429325g;

    public s0(ConstraintLayout constraintLayout, TextView textView, FrameLayout frameLayout, ProgressBar progressBar, WxRecyclerView wxRecyclerView, TextView textView2, FinderRefreshLayout finderRefreshLayout, ConstraintLayout constraintLayout2) {
        this.f429319a = constraintLayout;
        this.f429320b = textView;
        this.f429321c = frameLayout;
        this.f429322d = progressBar;
        this.f429323e = wxRecyclerView;
        this.f429324f = textView2;
        this.f429325g = finderRefreshLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f429319a;
    }
}
