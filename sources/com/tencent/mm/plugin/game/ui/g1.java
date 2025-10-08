package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f132952d;

    /* renamed from: e */
    public final /* synthetic */ e1 f132953e;

    /* renamed from: f */
    public final /* synthetic */ di5.p f132954f;

    /* renamed from: g */
    public final /* synthetic */ int f132955g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(GameDebugView gameDebugView, e1 e1Var, di5.p pVar, int i16) {
        super(2);
        this.f132952d = gameDebugView;
        this.f132953e = e1Var;
        this.f132954f = pVar;
        this.f132955g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f132955g | 1;
        e1 e1Var = this.f132953e;
        di5.p pVar = this.f132954f;
        this.f132952d.H6(e1Var, pVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
