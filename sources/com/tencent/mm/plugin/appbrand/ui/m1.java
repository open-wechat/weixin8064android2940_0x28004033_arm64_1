package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes12.dex */
public final class m1 extends gi5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandCircleProgressView f84627b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Object obj, AppBrandCircleProgressView appBrandCircleProgressView) {
        super(obj);
        this.f84627b = appBrandCircleProgressView;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj).intValue();
        this.f84627b.getCirclePaint().setColor(iIntValue);
    }
}
