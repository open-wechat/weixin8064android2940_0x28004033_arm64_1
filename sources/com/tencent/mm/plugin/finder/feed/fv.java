package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class fv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f100905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(yx yxVar) {
        super(0);
        this.f100905d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var;
        yx yxVar = this.f100905d;
        FinderHomeTabFragment finderHomeTabFragment = yxVar.f105315h;
        if (finderHomeTabFragment != null && (m0Var = ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d) != null) {
            return m0Var;
        }
        MMActivity activity = yxVar.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((com.tencent.mm.plugin.finder.viewmodel.component.a8) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.a8.class)).f125721d;
    }
}
