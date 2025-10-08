package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ry extends WxRecyclerAdapter {
    public boolean H;
    public final /* synthetic */ gz I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry(gz gzVar, c75.s itemConvertFactory, ArrayList data, boolean z16) {
        super(itemConvertFactory, data, z16);
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(data, "data");
        this.I = gzVar;
    }

    @Override // c75.n0
    public String g0(Exception e16, androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(e16, "e");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        if (j5Var instanceof BaseFinderFeed) {
            return j5Var.toString();
        }
        return "Feed[" + j5Var + "] is not BaseFinderFeed";
    }

    @Override // c75.n0
    public String h0(Exception e16, int i16) {
        kotlin.jvm.internal.o.g(e16, "e");
        return super.h0(e16, i16);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    /* renamed from: l0 */
    public void C(c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.C(holder, i16);
        if (this.H) {
            return;
        }
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Fd(((yx) this.I.f100993e).D0(), "ShowResult");
        this.H = true;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter
    public void u0(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
    }
}
