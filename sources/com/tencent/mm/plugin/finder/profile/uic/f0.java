package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f116744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var) {
        super(0);
        this.f116744d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f116744d.getIntent().getLongExtra("finder_from_feed_id", 0L));
    }
}
