package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class z3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(g4 g4Var) {
        super(0);
        this.f117543d = g4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f117543d.getIntent().getLongExtra("finder_read_feed_id", 0L));
    }
}
