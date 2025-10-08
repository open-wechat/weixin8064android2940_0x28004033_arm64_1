package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class mw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw(yx yxVar) {
        super(0);
        this.f102661d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f102661d.f105314g.getIntent().getStringExtra("KEY_OBJECT_NONCE_ID");
        return stringExtra == null ? "" : stringExtra;
    }
}
