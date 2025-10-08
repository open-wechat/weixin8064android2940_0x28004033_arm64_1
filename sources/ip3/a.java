package ip3;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public final class a implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f271850a;

    /* renamed from: b, reason: collision with root package name */
    public final RelativeLayout f271851b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f271852c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f271853d;

    /* renamed from: e, reason: collision with root package name */
    public final ProgressBar f271854e;

    /* renamed from: f, reason: collision with root package name */
    public final LoadMoreRecyclerView f271855f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f271856g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f271857h;

    public a(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, TextView textView, ProgressBar progressBar, LoadMoreRecyclerView loadMoreRecyclerView, WeImageView weImageView, TextView textView2) {
        this.f271850a = relativeLayout;
        this.f271851b = relativeLayout2;
        this.f271852c = linearLayout;
        this.f271853d = textView;
        this.f271854e = progressBar;
        this.f271855f = loadMoreRecyclerView;
        this.f271856g = weImageView;
        this.f271857h = textView2;
    }

    @Override // q5.a
    public View h() {
        return this.f271850a;
    }
}
