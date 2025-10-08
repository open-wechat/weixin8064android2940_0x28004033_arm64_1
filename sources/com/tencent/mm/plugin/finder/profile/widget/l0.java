package com.tencent.mm.plugin.finder.profile.widget;

/* loaded from: classes2.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(s1 s1Var) {
        super(0);
        this.f117755d = s1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f117755d.f117849b.getIntent().getIntExtra("key_from_comment_scene", 0));
    }
}
