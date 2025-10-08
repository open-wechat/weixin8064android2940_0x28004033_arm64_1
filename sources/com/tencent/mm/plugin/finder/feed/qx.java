package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class qx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f103011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(yx yxVar) {
        super(0);
        this.f103011d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f103011d.f105314g.getIntent().getIntExtra("key_reuqest_scene", -1));
    }
}
