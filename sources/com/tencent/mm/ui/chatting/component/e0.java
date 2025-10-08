package com.tencent.mm.ui.chatting.component;

/* loaded from: classes14.dex */
public final class e0 extends y {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f187287f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(com.tencent.mm.storage.i8 i8Var, g0 g0Var, int i16, String str) {
        super(i16, str);
        this.f187286e = i8Var;
        this.f187287f = g0Var;
    }

    @Override // com.tencent.mm.ui.chatting.component.y
    public rn0.q a() {
        return this.f187287f.n0(this.f187286e);
    }

    @Override // com.tencent.mm.ui.chatting.component.y
    public com.tencent.mm.storage.i8 c() {
        return this.f187286e;
    }
}
