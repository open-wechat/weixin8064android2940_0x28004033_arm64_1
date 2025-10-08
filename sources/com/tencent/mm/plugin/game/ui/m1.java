package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f133027d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f133028e;

    /* renamed from: f */
    public final /* synthetic */ int f133029f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(GameDebugView gameDebugView, di5.l lVar, int i16) {
        super(2);
        this.f133027d = gameDebugView;
        this.f133028e = lVar;
        this.f133029f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f133029f | 1;
        this.f133027d.I6(this.f133028e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
