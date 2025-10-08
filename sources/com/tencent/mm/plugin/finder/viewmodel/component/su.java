package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.FinderPoiRelateLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiRelateListUI;

/* loaded from: classes9.dex */
public final class su extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ av f127804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su(av avVar) {
        super(0);
        this.f127804d = avVar;
    }

    @Override // di5.a
    public Object invoke() {
        av avVar = this.f127804d;
        String str = (String) ((oh5.n) avVar.f125790i).getValue();
        FinderPoiRelateListUI activity = av.B3(avVar);
        kotlin.jvm.internal.o.g(activity, "activity");
        return new FinderPoiRelateLoader(str, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
    }
}
