package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.FinderProfileCourseLoader;

/* loaded from: classes2.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g2 f117541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(g2 g2Var) {
        super(0);
        this.f117541d = g2Var;
    }

    @Override // di5.a
    public Object invoke() {
        g2 g2Var = this.f117541d;
        String username = g2Var.getUsername();
        kotlin.jvm.internal.o.d(username);
        return new FinderProfileCourseLoader(username, g2Var.getContextObj());
    }
}
