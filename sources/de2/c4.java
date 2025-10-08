package de2;

import com.tencent.mm.plugin.finder.live.plugin.a80;
import zd2.c6;

/* loaded from: classes3.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210363d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(k4 k4Var) {
        super(1);
        this.f210363d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a80 a80Var;
        uk2.h1 h1Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        k4 k4Var = this.f210363d;
        String str = k4Var.f210430f;
        StringBuilder sb6 = new StringBuilder("prepare shopping:");
        sb6.append(zBooleanValue);
        sb6.append(",list empty:");
        bh0.a aVar = ((c6) k4Var.c(c6.class)).f443652o;
        sb6.append(aVar != null ? Boolean.valueOf(aVar.f15864a.isEmpty()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (zBooleanValue) {
            if (((c6) k4Var.c(c6.class)).C3() && (a80Var = k4Var.f210456v) != null && (h1Var = a80Var.f105943r) != null) {
                h1Var.z();
            }
            uk2.e2.d(uk2.e2.f373655a, k4Var.f389186a, md2.k4.f304092a.X(((c6) k4Var.c(c6.class)).f443651n), false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
