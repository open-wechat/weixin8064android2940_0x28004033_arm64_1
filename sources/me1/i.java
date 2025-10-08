package me1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;

/* loaded from: classes9.dex */
public class i extends e2 {

    /* renamed from: a */
    public final /* synthetic */ LinearLayoutManager f304436a;

    /* renamed from: b */
    public final /* synthetic */ LoadMoreRecyclerView f304437b;

    public i(LoadMoreRecyclerView loadMoreRecyclerView, LinearLayoutManager linearLayoutManager) {
        this.f304437b = loadMoreRecyclerView;
        this.f304436a = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        j jVar;
        LoadMoreRecyclerView loadMoreRecyclerView = this.f304437b;
        if (loadMoreRecyclerView.f86830a2 && this.f304436a.y() == loadMoreRecyclerView.U1.getItemCount() - 1 && (jVar = loadMoreRecyclerView.Z1) != null) {
            jVar.a(loadMoreRecyclerView, loadMoreRecyclerView.U1.f304425d);
        }
    }
}
