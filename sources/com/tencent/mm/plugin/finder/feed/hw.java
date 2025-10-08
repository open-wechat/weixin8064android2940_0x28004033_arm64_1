package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class hw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101087d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(yx yxVar) {
        super(0);
        this.f101087d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        long longExtra = this.f101087d.f105314g.getIntent().getLongExtra("KEY_GUIDE_BAR_OBJ_ID", -1L);
        if (longExtra != -1) {
            return Long.valueOf(longExtra);
        }
        return null;
    }
}
