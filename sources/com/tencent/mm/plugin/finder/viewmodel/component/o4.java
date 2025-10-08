package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderAtFeedManageUIC f127252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(FinderAtFeedManageUIC finderAtFeedManageUIC) {
        super(0);
        this.f127252d = finderAtFeedManageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f127252d.getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false));
    }
}
