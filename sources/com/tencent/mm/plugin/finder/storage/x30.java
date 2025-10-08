package com.tencent.mm.plugin.finder.storage;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class x30 extends com.tencent.mm.plugin.finder.convert.cg {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ z30 f120634r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x30(z30 z30Var) {
        super(0, null, null, null, 15, null);
        this.f120634r = z30Var;
    }

    @Override // com.tencent.mm.plugin.finder.convert.cg, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        z30.f(this.f120634r, holder, item);
    }
}
