package com.tencent.mm.plugin.finder.nearby.video;

import android.content.res.Resources;
import c75.s0;
import com.tencent.mm.plugin.finder.convert.cg;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class p extends cg {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ r f115277r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar) {
        super(0, null, null, null, 15, null);
        this.f115277r = rVar;
    }

    @Override // com.tencent.mm.plugin.finder.convert.cg, c75.r
    /* renamed from: q */
    public void h(s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        r.f(this.f115277r, holder, item);
    }
}
