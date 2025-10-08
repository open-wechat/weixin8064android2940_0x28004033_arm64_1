package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class nw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw(yx yxVar) {
        super(0);
        this.f102731d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f102731d.f105314g.getIntent().getLongExtra("KEY_OBJECT_ID", 0L));
    }
}
