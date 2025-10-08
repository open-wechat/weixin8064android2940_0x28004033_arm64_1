package com.tencent.mm.plugin.multitalk.model;

import nt0.lc;

/* loaded from: classes13.dex */
public class d3 implements lc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e3 f141110a;

    public d3(e3 e3Var) {
        this.f141110a = e3Var;
    }

    @Override // nt0.lc
    public boolean a() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SubCoreMultiTalk", "HERE UninitForUEH is called! multitalk", null);
        if (this.f141110a.f141134e != null) {
            this.f141110a.f141134e.d(true);
            if (this.f141110a.f141134e.f141370t != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreMultiTalk", "dump multiTalkGroup: %s", o2.b(this.f141110a.f141134e.f141370t));
            }
        }
        return true;
    }
}
