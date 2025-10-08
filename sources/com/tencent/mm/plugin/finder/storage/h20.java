package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class h20 extends com.tencent.mm.plugin.finder.convert.lj {

    /* renamed from: s */
    public final /* synthetic */ di5.q f119746s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h20(di5.q qVar, int i16, ql2.b bVar, xm2.j7 j7Var) {
        super(i16, bVar, j7Var, null, 8, null);
        this.f119746s = qVar;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        di5.q qVar = this.f119746s;
        if (qVar != null) {
            qVar.invoke(holder, item, Integer.valueOf(i16));
        }
    }
}
