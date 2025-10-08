package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class e0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429130a;

    /* renamed from: b, reason: collision with root package name */
    public final RefreshLoadMoreLayout f429131b;

    /* renamed from: c, reason: collision with root package name */
    public final ProgressBar f429132c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f429133d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f429134e;

    public e0(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, CoordinatorLayout coordinatorLayout, WxRecyclerView wxRecyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout, ProgressBar progressBar, TextView textView, TextView textView2) {
        this.f429130a = frameLayout;
        this.f429131b = refreshLoadMoreLayout;
        this.f429132c = progressBar;
        this.f429133d = textView;
        this.f429134e = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f429130a;
    }
}
