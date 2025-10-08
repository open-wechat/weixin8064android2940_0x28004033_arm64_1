package y32;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class d implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f429111a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429112b;

    /* renamed from: c, reason: collision with root package name */
    public final RefreshLoadMoreLayout f429113c;

    /* renamed from: d, reason: collision with root package name */
    public final ProgressBar f429114d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f429115e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f429116f;

    public d(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, Button button, TextView textView2, TextView textView3, LinearLayout linearLayout3, FrameLayout frameLayout, CoordinatorLayout coordinatorLayout, WxRecyclerView wxRecyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout, TextView textView4, ProgressBar progressBar, TextView textView5, TextView textView6) {
        this.f429111a = linearLayout;
        this.f429112b = frameLayout;
        this.f429113c = refreshLoadMoreLayout;
        this.f429114d = progressBar;
        this.f429115e = textView5;
        this.f429116f = textView6;
    }

    @Override // q5.a
    public View h() {
        return this.f429111a;
    }
}
