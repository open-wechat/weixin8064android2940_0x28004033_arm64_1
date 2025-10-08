package ta3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class e implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f362869a;

    /* renamed from: b, reason: collision with root package name */
    public final WxRecyclerView f362870b;

    public e(FrameLayout frameLayout, LinearLayout linearLayout, TextView textView, WxRecyclerView wxRecyclerView, FrameLayout frameLayout2, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        this.f362869a = frameLayout;
        this.f362870b = wxRecyclerView;
    }

    public static e a(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z16) {
        View viewInflate = layoutInflater.inflate(R.layout.c5a, viewGroup, false);
        if (z16) {
            viewGroup.addView(viewInflate);
        }
        int i16 = R.id.dfv;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.dfv);
        if (linearLayout != null) {
            i16 = R.id.iml;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.iml);
            if (textView != null) {
                i16 = R.id.jxv;
                WxRecyclerView wxRecyclerView = (WxRecyclerView) q5.b.a(viewInflate, R.id.jxv);
                if (wxRecyclerView != null) {
                    FrameLayout frameLayout = (FrameLayout) viewInflate;
                    i16 = R.id.nvg;
                    RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) q5.b.a(viewInflate, R.id.nvg);
                    if (refreshLoadMoreLayout != null) {
                        return new e(frameLayout, linearLayout, textView, wxRecyclerView, frameLayout, refreshLoadMoreLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    @Override // q5.a
    public View h() {
        return this.f362869a;
    }
}
