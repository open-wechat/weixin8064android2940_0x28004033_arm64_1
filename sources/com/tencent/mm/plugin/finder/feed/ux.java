package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class ux extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f105004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux(yx yxVar) {
        super(0);
        this.f105004d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f105004d.f105314g.getIntent().getIntExtra("KEY_SOURCE_TYPE", 0));
    }
}
