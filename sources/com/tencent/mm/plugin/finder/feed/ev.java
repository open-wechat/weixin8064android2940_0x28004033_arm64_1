package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class ev extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f100818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ev(yx yxVar) {
        super(0);
        this.f100818d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderHomeTabFragment finderHomeTabFragment = this.f100818d.f105315h;
        if (finderHomeTabFragment != null) {
            ((com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class)).D3();
        }
        return oh5.f0.f319900a;
    }
}
