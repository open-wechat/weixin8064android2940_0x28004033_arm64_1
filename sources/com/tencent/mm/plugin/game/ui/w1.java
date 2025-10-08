package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ y1.k f133363d;

    /* renamed from: e */
    public final /* synthetic */ j1.u2 f133364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(y1.k kVar, j1.u2 u2Var) {
        super(1);
        this.f133363d = kVar;
        this.f133364e = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f1.h2 $receiver = (f1.h2) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        int i16 = GameDebugView.f132298d;
        com.tencent.mm.plugin.game.model.w.d("GameDebugID.ReddotMockUrl", (String) this.f133364e.getValue());
        y1.j.a(this.f133363d, false, 1, null);
        return oh5.f0.f319900a;
    }
}
