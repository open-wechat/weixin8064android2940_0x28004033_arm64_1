package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class g0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429149a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429150b;

    /* renamed from: c, reason: collision with root package name */
    public final RefreshLoadMoreLayout f429151c;

    /* renamed from: d, reason: collision with root package name */
    public final ProgressBar f429152d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f429153e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f429154f;

    public g0(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, CoordinatorLayout coordinatorLayout, WxRecyclerView wxRecyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout, ProgressBar progressBar, TextView textView, TextView textView2) {
        this.f429149a = frameLayout;
        this.f429150b = frameLayout2;
        this.f429151c = refreshLoadMoreLayout;
        this.f429152d = progressBar;
        this.f429153e = textView;
        this.f429154f = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f429149a;
    }
}
