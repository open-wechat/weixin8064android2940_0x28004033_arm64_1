package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class n0 implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f166714a;

    public n0(g1 g1Var) {
        this.f166714a = g1Var;
    }

    @Override // com.tencent.mm.plugin.voip.model.f1
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "onStartConnectRelay ok", null);
        g1 g1Var = this.f166714a;
        g1Var.getClass();
        x3.h(new a1(g1Var));
        x3.h(new b1(g1Var));
    }
}
