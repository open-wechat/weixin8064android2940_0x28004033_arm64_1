package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class pw implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102906d;

    public pw(yx yxVar) {
        this.f102906d = yxVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        FinderHomeTabFragment finderHomeTabFragment = this.f102906d.f105315h;
        if (finderHomeTabFragment != null) {
            ((com.tencent.mm.plugin.finder.viewmodel.component.l1) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.l1.class)).D3();
        }
    }
}
