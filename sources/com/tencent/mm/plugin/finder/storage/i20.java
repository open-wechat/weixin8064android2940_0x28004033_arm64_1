package com.tencent.mm.plugin.finder.storage;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.List;

/* loaded from: classes2.dex */
public final class i20 extends com.tencent.mm.plugin.finder.convert.mj {

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ di5.q f119797r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i20(di5.q qVar, int i16, ql2.b bVar) {
        super(i16, bVar, null, null, 12, null);
        this.f119797r = qVar;
    }

    @Override // com.tencent.mm.plugin.finder.convert.mj, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        di5.q qVar = this.f119797r;
        if (qVar != null) {
            qVar.invoke(holder, item, Integer.valueOf(i16));
        }
    }
}
