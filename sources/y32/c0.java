package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class c0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429107a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429108b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f429109c;

    /* renamed from: d, reason: collision with root package name */
    public final RefreshLoadMoreLayout f429110d;

    public c0(FrameLayout frameLayout, LinearLayout linearLayout, WeImageView weImageView, TextView textView, FrameLayout frameLayout2, FrameLayout frameLayout3, CoordinatorLayout coordinatorLayout, WxRecyclerView wxRecyclerView, RefreshLoadMoreLayout refreshLoadMoreLayout, LinearLayout linearLayout2, TextView textView2, ProgressBar progressBar, TextView textView3, RelativeLayout relativeLayout, TextView textView4, TextView textView5) {
        this.f429107a = frameLayout;
        this.f429108b = frameLayout2;
        this.f429109c = frameLayout3;
        this.f429110d = refreshLoadMoreLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f429107a;
    }
}
