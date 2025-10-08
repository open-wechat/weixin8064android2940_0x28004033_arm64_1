package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class nv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv(yx yxVar) {
        super(0);
        this.f102730d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var;
        yx yxVar = this.f102730d;
        FinderHomeTabFragment finderHomeTabFragment = yxVar.f105315h;
        if (finderHomeTabFragment != null && (e4Var = ((p62.b4) ((pp2.h7) d05.z.f207384a.b(finderHomeTabFragment).c(pp2.h7.class))).f324651d) != null) {
            return e4Var;
        }
        MMActivity activity = yxVar.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((p62.b4) ((pp2.h7) d05.z.f207384a.a(activity).c(pp2.h7.class))).f324651d;
    }
}
