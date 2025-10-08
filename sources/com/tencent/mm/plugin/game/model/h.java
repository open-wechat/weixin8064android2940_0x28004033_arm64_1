package com.tencent.mm.plugin.game.model;

import wq4.jl3;

/* loaded from: classes4.dex */
public class h implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131887d;

    public h(String str) {
        this.f131887d = str;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2 = this.f131887d;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCommOpertionProcessor", "pull menu data fail. appid:%s", str2);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCommOpertionProcessor", "pull menu data success. appid:%s", str2);
        rg0.j1.d().s(1369, this);
        com.tencent.mm.sdk.platformtools.x3.h(new g(this, (jl3) ((h3) n1Var).f131895e.f66621b.f66604a));
    }
}
