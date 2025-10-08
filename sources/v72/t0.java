package v72;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class t0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f379949a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f379950b;

    /* renamed from: c, reason: collision with root package name */
    public final ProgressBar f379951c;

    /* renamed from: d, reason: collision with root package name */
    public final WxRecyclerView f379952d;

    public t0(RelativeLayout relativeLayout, TextView textView, RelativeLayout relativeLayout2, ProgressBar progressBar, WxRecyclerView wxRecyclerView) {
        this.f379949a = relativeLayout;
        this.f379950b = textView;
        this.f379951c = progressBar;
        this.f379952d = wxRecyclerView;
    }

    @Override // q5.a
    public View h() {
        return this.f379949a;
    }
}
