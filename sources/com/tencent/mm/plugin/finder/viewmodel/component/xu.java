package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.FinderPoiRelateLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiRelateListUI;

/* loaded from: classes9.dex */
public final class xu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ av f128334d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu(av avVar) {
        super(0);
        this.f128334d = avVar;
    }

    @Override // di5.a
    public Object invoke() {
        av avVar = this.f128334d;
        FinderPoiRelateListUI finderPoiRelateListUIB3 = av.B3(avVar);
        av.B3(avVar).getClass();
        return new com.tencent.mm.plugin.finder.feed.rm(finderPoiRelateListUIB3, 2, 124, (FinderPoiRelateLoader) ((oh5.n) avVar.f125789h).getValue());
    }
}
