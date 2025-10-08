package com.tencent.mm.plugin.finder.ui.conv;

import c75.s;
import com.tencent.mm.plugin.finder.storage.xc0;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class c extends xc0 {

    /* renamed from: d */
    public final di5.a f121337d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(di5.a getCurrQuery) {
        super(-1, null, 2, null);
        o.g(getCurrQuery, "getCurrQuery");
        this.f121337d = getCurrQuery;
    }

    @Override // com.tencent.mm.plugin.finder.storage.xc0, com.tencent.mm.plugin.finder.storage.jd0
    public s b(di5.l lVar) {
        return new FinderConvSearchFeedStaggeredConfig$getItemConvertFactory$1(this, lVar);
    }
}
