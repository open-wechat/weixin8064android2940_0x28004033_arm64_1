package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f132633d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f132634e;

    /* renamed from: f */
    public final /* synthetic */ int f132635f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(GameDebugView gameDebugView, di5.l lVar, int i16) {
        super(2);
        this.f132633d = gameDebugView;
        this.f132634e = lVar;
        this.f132635f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f132635f | 1;
        this.f132633d.F6(this.f132634e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
