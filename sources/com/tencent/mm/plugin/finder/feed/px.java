package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class px extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102907d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px(yx yxVar) {
        super(0);
        this.f102907d = yxVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f102907d.f105314g.getIntent().getIntExtra("report_scene", 0));
    }
}
