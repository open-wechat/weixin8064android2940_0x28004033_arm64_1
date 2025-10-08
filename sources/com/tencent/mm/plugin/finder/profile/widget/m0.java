package com.tencent.mm.plugin.finder.profile.widget;

/* loaded from: classes2.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f117763d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(s1 s1Var) {
        super(0);
        this.f117763d = s1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f117763d.f117849b.getIntent().getLongExtra("finder_read_feed_id", 0L));
    }
}
