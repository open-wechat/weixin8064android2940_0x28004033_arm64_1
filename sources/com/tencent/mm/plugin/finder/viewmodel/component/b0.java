package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f125797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(r0 r0Var) {
        super(0);
        this.f125797d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f125797d.getIntent().getStringExtra("profile_username");
        return stringExtra == null ? "" : stringExtra;
    }
}
