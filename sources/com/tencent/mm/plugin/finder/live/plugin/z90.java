package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Map;

/* loaded from: classes3.dex */
public final class z90 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ za0 f109242a;

    public z90(za0 za0Var) {
        this.f109242a = za0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return ph5.b1.d(new oh5.l("live_follow_type", Integer.valueOf(this.f109242a.B1() ? 1 : 0)));
    }
}
