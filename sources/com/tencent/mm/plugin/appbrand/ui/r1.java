package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes12.dex */
public final class r1 extends gi5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandCircleProgressView f84749b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(Object obj, AppBrandCircleProgressView appBrandCircleProgressView) {
        super(obj);
        this.f84749b = appBrandCircleProgressView;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        float fFloatValue = ((Number) obj2).floatValue();
        ((Number) obj).floatValue();
        this.f84749b.getProgressPaint().setStrokeWidth(fFloatValue);
    }
}
