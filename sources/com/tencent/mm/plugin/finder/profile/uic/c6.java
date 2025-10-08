package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d6 f116654d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(d6 d6Var) {
        super(0);
        this.f116654d = d6Var;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f116654d.getIntent().getStringExtra("from_user");
    }
}
