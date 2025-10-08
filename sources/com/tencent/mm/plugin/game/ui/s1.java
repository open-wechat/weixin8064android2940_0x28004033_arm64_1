package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f133297d;

    /* renamed from: e */
    public final /* synthetic */ j1.u2 f133298e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(GameDebugView gameDebugView, j1.u2 u2Var) {
        super(0);
        this.f133297d = gameDebugView;
        this.f133298e = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.game.commlib.i.n().f386316d = 2;
        this.f133298e.setValue(this.f133297d.M6());
        return oh5.f0.f319900a;
    }
}
