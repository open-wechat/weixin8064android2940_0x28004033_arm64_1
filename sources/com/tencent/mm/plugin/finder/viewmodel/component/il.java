package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public final class il extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f126677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il(FinderHomeUIC finderHomeUIC) {
        super(1);
        this.f126677d = finderHomeUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderHomeTabFragment it = (FinderHomeTabFragment) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f126677d.f125539i.contains(Integer.valueOf(it.f121580p)));
    }
}
