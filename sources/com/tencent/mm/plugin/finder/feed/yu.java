package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class yu extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f105309d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu(yx yxVar) {
        super(0);
        this.f105309d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f105309d.f105314g.getIntent().getIntExtra("KEY_BY_PASS_INFO_TYPE", 0));
    }
}
