package com.tencent.mm.plugin.finder.live.widget;

import java.util.Map;
import wq4.rv1;

/* loaded from: classes.dex */
public final class q2 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rv1 f112884a;

    public q2(rv1 rv1Var) {
        this.f112884a = rv1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        if (kotlin.jvm.internal.o.b(str, "view_clk")) {
            return ph5.b1.d(new oh5.l("live_reserve_action_type", Integer.valueOf(this.f112884a.getInteger(1) == 1 ? 0 : 1)));
        }
        return ph5.q0.f327432d;
    }
}
