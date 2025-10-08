package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class kw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101362d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw(yx yxVar) {
        super(0);
        this.f101362d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f101362d.f105314g.getIntent().getIntExtra("FROM_SCENE_KEY", 2) == 6);
    }
}
