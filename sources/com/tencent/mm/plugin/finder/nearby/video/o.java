package com.tencent.mm.plugin.finder.nearby.video;

import c75.s0;
import com.tencent.mm.plugin.finder.convert.zv;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class o extends zv {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ r f115276r;

    public o(r rVar) {
        this.f115276r = rVar;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        BaseFinderFeed item = (BaseFinderFeed) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        r.f(this.f115276r, holder, item);
    }
}
