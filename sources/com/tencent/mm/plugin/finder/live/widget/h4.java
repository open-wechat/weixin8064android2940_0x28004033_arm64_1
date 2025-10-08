package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f111955d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(r4 r4Var) {
        super(1);
        this.f111955d = r4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        if (!((Boolean) obj).booleanValue()) {
            r4 r4Var = this.f111955d;
            r4Var.f112990c.K0(8);
            com.tencent.mm.plugin.finder.live.plugin.i iVar = r4Var.f112990c;
            com.tencent.mm.plugin.finder.live.plugin.v5 v5Var = iVar instanceof com.tencent.mm.plugin.finder.live.plugin.v5 ? (com.tencent.mm.plugin.finder.live.plugin.v5) iVar : null;
            if (v5Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j(v5Var.f108639q, "releaseDynamicCardEnv", null);
                pk0.f0 f0Var = v5Var.f108641s;
                if (f0Var != null && (str = f0Var.f327876e) != null) {
                    ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).fa(str);
                }
                v5Var.f108641s = null;
                ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).ga(null);
                ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).getClass();
                o34.m.f316349a.a(2000L);
            }
        }
        return oh5.f0.f319900a;
    }
}
