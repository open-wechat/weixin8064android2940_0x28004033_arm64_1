package com.tencent.mm.plugin.finder.ui.fav;

import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class t extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ u f121520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar) {
        super(4);
        this.f121520d = uVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        q00.h hVar;
        s0 holder = (s0) obj;
        BaseFinderFeed item = (BaseFinderFeed) obj2;
        int iIntValue = ((Number) obj3).intValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        a aVar = this.f121520d.f121523c;
        g gVar = aVar instanceof g ? (g) aVar : null;
        if (gVar != null && (hVar = gVar.f121490g) != null) {
            hVar.X2(iIntValue, zBooleanValue ? 111 : 222);
        }
        return oh5.f0.f319900a;
    }
}
