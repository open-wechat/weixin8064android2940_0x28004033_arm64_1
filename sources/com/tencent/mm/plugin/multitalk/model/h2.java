package com.tencent.mm.plugin.multitalk.model;

import android.util.ArrayMap;

/* loaded from: classes13.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f141190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(k2 k2Var) {
        super(1);
        this.f141190d = k2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        c0 c0Var;
        String wxUserName = (String) obj;
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        k2 k2Var = this.f141190d;
        Integer num = (Integer) k2Var.f141227b.get(wxUserName);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ArrayMap arrayMap = k2Var.f141227b;
        oh5.f0 f0Var2 = null;
        boolean z16 = true;
        if (num != null) {
            Integer num2 = (Integer) arrayMap.get(wxUserName);
            if (num2 != null && num2.intValue() == 104) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkScreenCastManager", "error state change from stop to pause", null);
                z16 = false;
            } else if (num2 != null && num2.intValue() == 102) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkScreenCastManager", "state change from pause to pause", null);
            } else {
                c0 c0Var2 = k2Var.f141226a;
                if (c0Var2 != null) {
                    ((a) c0Var2).a(wxUserName);
                }
            }
            f0Var2 = f0Var;
        }
        if (f0Var2 == null && (c0Var = k2Var.f141226a) != null) {
            ((a) c0Var).a(wxUserName);
        }
        if (z16) {
            arrayMap.put(wxUserName, 102);
        }
        return f0Var;
    }
}
