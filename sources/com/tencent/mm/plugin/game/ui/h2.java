package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDebugView f132964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f132965e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(GameDebugView gameDebugView, int i16) {
        super(2);
        this.f132964d = gameDebugView;
        this.f132965e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f132965e | 1;
        this.f132964d.L6((j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
