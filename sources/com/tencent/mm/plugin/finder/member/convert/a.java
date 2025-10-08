package com.tencent.mm.plugin.finder.member.convert;

import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class a extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f45356dd1;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        kf2.g item = (kf2.g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        holder.q(R.id.gcc, holder.f20431e.getString(R.string.leq, Integer.valueOf(item.f289108d)));
    }
}
