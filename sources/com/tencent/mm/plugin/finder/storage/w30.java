package com.tencent.mm.plugin.finder.storage;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class w30 extends com.tencent.mm.plugin.finder.convert.mj {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ z30 f120587r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(z30 z30Var) {
        super(0, null, null, null, 15, null);
        this.f120587r = z30Var;
    }

    @Override // com.tencent.mm.plugin.finder.convert.mj, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        z30.f(this.f120587r, holder, item);
    }
}
