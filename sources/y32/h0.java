package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class h0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429160a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429161b;

    /* renamed from: c, reason: collision with root package name */
    public final RefreshLoadMoreLayout f429162c;

    /* renamed from: d, reason: collision with root package name */
    public final ProgressBar f429163d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f429164e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f429165f;

    public h0(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, CoordinatorLayout coordinatorLayout, WxRecyclerView wxRecyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout, ProgressBar progressBar, TextView textView, TextView textView2) {
        this.f429160a = frameLayout;
        this.f429161b = frameLayout2;
        this.f429162c = refreshLoadMoreLayout;
        this.f429163d = progressBar;
        this.f429164e = textView;
        this.f429165f = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f429160a;
    }
}
