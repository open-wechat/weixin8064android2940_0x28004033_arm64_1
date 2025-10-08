package com.tencent.mm.plugin.finder.activity.uic;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(FinderActivityParticipateUIC finderActivityParticipateUIC) {
        super(0);
        this.f96451d = finderActivityParticipateUIC;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f96451d.getIntent().getStringExtra("key_activity_newlife_enter_src_type");
        return stringExtra == null ? "3" : stringExtra;
    }
}
