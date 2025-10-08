package com.tencent.mm.plugin.finder.convert;

import android.os.Parcelable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class y1 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f99285e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.wechat.aff.emoticon.s f99286f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f99287g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public Parcelable f99288h;

    public y1(int i16, com.tencent.wechat.aff.emoticon.s sVar) {
        this.f99285e = i16;
        this.f99286f = sVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44889dc1;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        RecyclerView.LayoutManager layoutManager;
        com.tencent.wechat.aff.emoticon.s sVar;
        ArrayList arrayList;
        sf2.l0 item = (sf2.l0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ArrayList arrayList2 = this.f99287g;
        if (arrayList2.isEmpty() && (sVar = this.f99286f) != null && (arrayList = sVar.f202733e) != null) {
            arrayList2.addAll(arrayList);
        }
        RecyclerView recyclerView = (RecyclerView) holder.n(R.id.lqa);
        recyclerView.setLayoutManager(new LinearLayoutManager(holder.f20431e, 0, false));
        if (this.f99288h != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.onRestoreInstanceState(this.f99288h);
        }
        recyclerView.f(new v1(this));
        recyclerView.setAdapter(new x1(this));
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) holder.n(R.id.lqa)).getLayoutManager();
        this.f99288h = layoutManager != null ? layoutManager.onSaveInstanceState() : null;
    }
}
