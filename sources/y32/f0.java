package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class f0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429142a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429143b;

    /* renamed from: c, reason: collision with root package name */
    public final FrameLayout f429144c;

    /* renamed from: d, reason: collision with root package name */
    public final WxRecyclerView f429145d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderRefreshLayout f429146e;

    public f0(FrameLayout frameLayout, LinearLayout linearLayout, WeImageView weImageView, TextView textView, FrameLayout frameLayout2, FrameLayout frameLayout3, WxRecyclerView wxRecyclerView, FinderRefreshLayout finderRefreshLayout, LinearLayout linearLayout2, TextView textView2, ProgressBar progressBar, TextView textView3, TextView textView4) {
        this.f429142a = frameLayout;
        this.f429143b = frameLayout2;
        this.f429144c = frameLayout3;
        this.f429145d = wxRecyclerView;
        this.f429146e = finderRefreshLayout;
    }

    @Override // q5.a
    public View h() {
        return this.f429142a;
    }
}
