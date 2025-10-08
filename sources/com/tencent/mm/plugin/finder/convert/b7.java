package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class b7 extends c75.r {

    /* renamed from: e */
    public final u42.b f97427e = new u42.b(this, n());

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        u42.b bVar = this.f97427e;
        bVar.getClass();
        ah0.v.V(new u42.a(bVar));
    }

    public List n() {
        return ph5.b0.c(v32.a.class);
    }

    public void o(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        this.f97427e.d(holder, item, i16, i17, z16, list);
    }
}
