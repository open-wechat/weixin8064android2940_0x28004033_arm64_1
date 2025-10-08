package y32;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class s implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final RelativeLayout f429313a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f429314b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f429315c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f429316d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderRefreshLayout f429317e;

    /* renamed from: f, reason: collision with root package name */
    public final WxRecyclerView f429318f;

    public s(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, RecyclerView recyclerView, FinderRefreshLayout finderRefreshLayout, WxRecyclerView wxRecyclerView) {
        this.f429313a = relativeLayout;
        this.f429314b = linearLayout;
        this.f429315c = linearLayout2;
        this.f429316d = textView;
        this.f429317e = finderRefreshLayout;
        this.f429318f = wxRecyclerView;
    }

    @Override // q5.a
    public View h() {
        return this.f429313a;
    }
}
