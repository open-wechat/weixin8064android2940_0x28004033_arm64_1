package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f141183d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(k2 k2Var) {
        super(1);
        this.f141183d = k2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String wxUserName = (String) obj;
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        k2 k2Var = this.f141183d;
        Integer num = (Integer) k2Var.f141227b.get(wxUserName);
        oh5.f0 f0Var = oh5.f0.f319900a;
        oh5.f0 f0Var2 = null;
        if (num != null) {
            if (num.intValue() == 104) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkScreenCastManager", "state change from stop to default", null);
            } else {
                k2.b(k2Var, wxUserName);
            }
            f0Var2 = f0Var;
        }
        if (f0Var2 == null) {
            k2.b(k2Var, wxUserName);
        }
        k2Var.f141227b.put(wxUserName, 100);
        if (e3.sa().f141367r1) {
            e3.sa().m().l(wxUserName, 0);
        }
        return f0Var;
    }
}
