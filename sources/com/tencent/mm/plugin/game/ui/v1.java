package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j1.u2 f133342d;

    /* renamed from: e */
    public final /* synthetic */ j1.u2 f133343e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(j1.u2 u2Var, j1.u2 u2Var2) {
        super(0);
        this.f133342d = u2Var;
        this.f133343e = u2Var2;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = GameDebugView.f132298d;
        com.tencent.mm.plugin.game.model.w.d("GameDebugID.ReddotMockUrl", (String) this.f133342d.getValue());
        com.tencent.mm.plugin.game.model.w.d("GameDebugID.ReddotMockContent", (String) this.f133343e.getValue());
        return oh5.f0.f319900a;
    }
}
