package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class c implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429105a;

    /* renamed from: b, reason: collision with root package name */
    public final RefreshLoadMoreLayout f429106b;

    public c(FrameLayout frameLayout, TextView textView, FrameLayout frameLayout2, CoordinatorLayout coordinatorLayout, ProgressBar progressBar, TextView textView2, RefreshLoadMoreLayout refreshLoadMoreLayout, FrameLayout frameLayout3, RecyclerView recyclerView, FrameLayout frameLayout4) {
        this.f429105a = frameLayout;
        this.f429106b = refreshLoadMoreLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f429105a;
    }
}
