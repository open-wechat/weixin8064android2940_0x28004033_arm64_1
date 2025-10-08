package com.tencent.mm.plugin.wear.model;

/* loaded from: classes10.dex */
public class y extends gh4.d {
    public y(WearMessageLogic wearMessageLogic, v vVar) {
    }

    @Override // gh4.d
    public void a() {
        if (g.fa().c() != null) {
            bh4.a aVar = (bh4.a) g.fa().c();
            aVar.f16172a.disconnect();
            aVar.b();
        }
    }

    @Override // gh4.d
    public String b() {
        return "RefreshConnectTask";
    }
}
