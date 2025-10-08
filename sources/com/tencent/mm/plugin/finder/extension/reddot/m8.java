package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes9.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h9 f99931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(h9 h9Var) {
        super(0);
        this.f99931d = h9Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zBooleanValue = ((Boolean) ((oh5.n) ((to2.g1) d05.u.f207372a.e(dz0.w6.class).a(to2.g1.class)).f366233g).getValue()).booleanValue();
        h9 h9Var = this.f99931d;
        return zBooleanValue ? new r7(h9Var, h9Var.f99697d) : new e8(h9Var, h9Var.f99761f, h9Var.f99697d);
    }
}
