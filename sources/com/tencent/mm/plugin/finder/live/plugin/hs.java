package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;

/* loaded from: classes3.dex */
public final class hs implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ ks f106909d;

    public hs(ks ksVar) {
        this.f106909d = ksVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        List<ub2.k> data;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        ub2.k kVar = (ub2.k) holder.f20435i;
        kVar.f371842e = true;
        ks ksVar = this.f106909d;
        ((zd2.b2) ksVar.f107218d.P0(zd2.b2.class)).S3(kVar.f371841d);
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null && (data = wxRecyclerAdapter.getData()) != null) {
            for (ub2.k kVar2 : data) {
                if (!kotlin.jvm.internal.o.b(kVar2, kVar)) {
                    kVar2.f371842e = false;
                }
            }
            adapter.notifyItemRangeChanged(0, data.size(), 1);
        }
        ksVar.e();
    }
}
