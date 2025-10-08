package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class e2 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l3 f106459a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f106460b;

    public e2(l3 l3Var, String str) {
        this.f106459a = l3Var;
        this.f106460b = str;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.r1 r1Var = yc2.r1.f434417b2;
            l3 l3Var = this.f106459a;
            String str = ((zd2.v0) l3Var.P0(zd2.v0.class)).f444185n;
            long j18 = ((zd2.x0) l3Var.P0(zd2.x0.class)).f444317q.getLong(0);
            HashMap map = new HashMap();
            map.put("milestone", this.f106460b);
            p0Var.je(r1Var, str, j18, map);
        }
    }
}
