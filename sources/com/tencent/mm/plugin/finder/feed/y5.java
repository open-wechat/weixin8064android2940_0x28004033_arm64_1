package com.tencent.mm.plugin.finder.feed;

import java.util.Map;

/* loaded from: classes2.dex */
public final class y5 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b7 f105258a;

    public y5(b7 b7Var) {
        this.f105258a = b7Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        g7 g7Var = this.f105258a.Y;
        boolean z16 = false;
        if (g7Var != null && g7Var.a()) {
            z16 = true;
        }
        return ph5.b1.d(new oh5.l("comment_area_filter_type", Integer.valueOf(z16 ? 1 : 2)));
    }
}
