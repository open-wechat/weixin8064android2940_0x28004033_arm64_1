package com.tencent.mm.plugin.finder.playlist;

/* loaded from: classes2.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(t1 t1Var) {
        super(0);
        this.f115523d = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f115523d.i().getStringExtra("key_from_user_name");
        return stringExtra == null ? "" : stringExtra;
    }
}
