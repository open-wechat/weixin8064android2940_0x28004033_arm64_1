package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f132582d;

    /* renamed from: e */
    public final /* synthetic */ int f132583e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(GameDebugView gameDebugView, int i16) {
        super(2);
        this.f132582d = gameDebugView;
        this.f132583e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f132583e | 1;
        this.f132582d.K6((j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
