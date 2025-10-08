package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.u70;

/* loaded from: classes2.dex */
public final class kv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHomeTabFragment f101360d;

    /* renamed from: e */
    public final /* synthetic */ yx f101361e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv(FinderHomeTabFragment finderHomeTabFragment, yx yxVar) {
        super(0);
        this.f101360d = finderHomeTabFragment;
        this.f101361e = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderHomeTabFragment fragment = this.f101360d;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        ((u70) d05.z.f207384a.b(fragment).a(u70.class)).B3(this.f101361e.f105314g.getIntent());
        return oh5.f0.f319900a;
    }
}
