package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class fb0 implements c75.y0 {

    /* renamed from: a */
    public final /* synthetic */ ib0 f126345a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f126346b;

    public fb0(ib0 ib0Var, AppCompatActivity appCompatActivity) {
        this.f126345a = ib0Var;
        this.f126346b = appCompatActivity;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 data) {
        List data2;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        ib0 ib0Var = this.f126345a;
        com.tencent.mm.sdk.platformtools.m2.j(ib0Var.f126636d, "onScrollStatsChanged", null);
        int i16 = data.f20466e;
        WxRecyclerAdapter wxRecyclerAdapter = ib0Var.f126644o;
        int size = (wxRecyclerAdapter == null || (data2 = wxRecyclerAdapter.getData()) == null) ? 0 : data2.size();
        if (!ib0Var.f126647r && i16 != -1 && size - i16 <= 10 && size > 0) {
            ib0Var.D3().v();
        }
        LinkedList linkedList = data.f20470i;
        if (!linkedList.isEmpty()) {
            kotlinx.coroutines.l.d(ib0Var.getLifecycleScope(), null, null, new eb0(linkedList, this.f126346b, null), 3, null);
        }
    }
}
