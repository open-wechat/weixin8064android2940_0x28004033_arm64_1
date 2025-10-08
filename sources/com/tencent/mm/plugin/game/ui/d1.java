package com.tencent.mm.plugin.game.ui;

/* loaded from: classes12.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GameDebugView f132918d;

    /* renamed from: e */
    public final /* synthetic */ String f132919e;

    /* renamed from: f */
    public final /* synthetic */ boolean f132920f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f132921g;

    /* renamed from: h */
    public final /* synthetic */ int f132922h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(GameDebugView gameDebugView, String str, boolean z16, di5.a aVar, int i16) {
        super(2);
        this.f132918d = gameDebugView;
        this.f132919e = str;
        this.f132920f = z16;
        this.f132921g = aVar;
        this.f132922h = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        this.f132918d.G6(this.f132919e, this.f132920f, this.f132921g, (j1.o) obj, this.f132922h | 1);
        return oh5.f0.f319900a;
    }
}
