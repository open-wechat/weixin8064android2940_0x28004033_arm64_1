package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class jw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101296d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw(yx yxVar) {
        super(0);
        this.f101296d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f101296d.f105314g.getIntent().getBooleanExtra("insert_source_feed", false));
    }
}
