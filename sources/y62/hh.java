package y62;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class hh extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ WxRecyclerView f430824d;

    /* renamed from: e */
    public final /* synthetic */ th f430825e;

    public hh(WxRecyclerView wxRecyclerView, th thVar) {
        this.f430824d = wxRecyclerView;
        this.f430825e = thVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        androidx.recyclerview.widget.c2 adapter = parent.getAdapter();
        int itemCount = (adapter != null ? adapter.getItemCount() : 0) - 1;
        WxRecyclerView wxRecyclerView = this.f430824d;
        outRect.left = iT0 == 0 ? s65.x.a(wxRecyclerView.getContext(), 19.0f) : s65.x.a(wxRecyclerView.getContext(), 5.0f);
        outRect.right = iT0 == itemCount ? s65.x.a(wxRecyclerView.getContext(), 19.0f) : s65.x.a(wxRecyclerView.getContext(), 5.0f);
        if (md2.j4.f304079a.E()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f430825e.f431791m, "view:" + view + ",position:" + iT0 + ",lastPosition:" + itemCount, null);
        }
    }
}
