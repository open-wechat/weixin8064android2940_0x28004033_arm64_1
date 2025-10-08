package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class t8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w8 f108390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(w8 w8Var) {
        super(0);
        this.f108390d = w8Var;
    }

    @Override // di5.a
    public Object invoke() {
        xi0.l lVar = xi0.m.f423963a;
        w8 w8Var = this.f108390d;
        int i16 = w8Var.f108822s + 1;
        w8Var.f108822s = i16;
        w8Var.f108821r.setText(lVar.b(i16, ":"));
        return oh5.f0.f319900a;
    }
}
