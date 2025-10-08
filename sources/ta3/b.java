package ta3;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class b implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f362851a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f362852b;

    /* renamed from: c, reason: collision with root package name */
    public final WxRecyclerView f362853c;

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f362854d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f362855e;

    public b(FrameLayout frameLayout, FrameLayout frameLayout2, WxRecyclerView wxRecyclerView, RelativeLayout relativeLayout, TextView textView) {
        this.f362851a = frameLayout;
        this.f362852b = frameLayout2;
        this.f362853c = wxRecyclerView;
        this.f362854d = relativeLayout;
        this.f362855e = textView;
    }

    @Override // q5.a
    public View h() {
        return this.f362851a;
    }
}
