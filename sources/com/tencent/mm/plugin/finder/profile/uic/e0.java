package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f116716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var) {
        super(0);
        this.f116716d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f116716d.getIntent().getIntExtra("finder_from_feed_comment_scene", 0));
    }
}
