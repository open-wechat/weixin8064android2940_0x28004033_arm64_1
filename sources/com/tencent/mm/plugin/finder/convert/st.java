package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class st extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f98857e;

    public st(di5.a aVar) {
        this.f98857e = aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b9b;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setOnClickListener(new rt(this));
    }
}
