package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class y2 implements c75.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a3 f149218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f149219b;

    public y2(a3 a3Var, AppCompatActivity appCompatActivity) {
        this.f149218a = a3Var;
        this.f149219b = appCompatActivity;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 data) {
        List data2;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "onScrollStatsChanged", null);
        int i16 = data.f20466e;
        a3 a3Var = this.f149218a;
        WxRecyclerAdapter wxRecyclerAdapter = a3Var.f149014m;
        int size = (wxRecyclerAdapter == null || (data2 = wxRecyclerAdapter.getData()) == null) ? 0 : data2.size();
        if (!a3Var.f149019r && i16 != -1 && size - i16 <= 10 && size > 0) {
            a3Var.C3().v();
        }
        LinkedList linkedList = data.f20470i;
        if (!linkedList.isEmpty()) {
            kotlinx.coroutines.l.d(a3Var.getLifecycleScope(), null, null, new x2(linkedList, a3Var, this.f149219b, null), 3, null);
        }
    }
}
