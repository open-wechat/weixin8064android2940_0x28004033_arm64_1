package r93;

import com.tencent.mm.plugin.multitask.ui.minusscreen.MinusScreenGridLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class v implements n93.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f343636a;

    public v(e0 e0Var) {
        this.f343636a = e0Var;
    }

    public void a() {
        WxRecyclerView wxRecyclerView;
        e0 e0Var = this.f343636a;
        WxRecyclerView wxRecyclerView2 = e0Var.f343568i;
        Object layoutManager = wxRecyclerView2 != null ? wxRecyclerView2.getLayoutManager() : null;
        MinusScreenGridLayoutManager minusScreenGridLayoutManager = layoutManager instanceof MinusScreenGridLayoutManager ? (MinusScreenGridLayoutManager) layoutManager : null;
        if (minusScreenGridLayoutManager == null || (wxRecyclerView = e0Var.f343568i) == null) {
            return;
        }
        e0Var.N3(wxRecyclerView, minusScreenGridLayoutManager);
    }
}
