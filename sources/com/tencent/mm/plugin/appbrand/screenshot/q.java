package com.tencent.mm.plugin.appbrand.screenshot;

/* loaded from: classes7.dex */
public final class q extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final p f83405e = new p(null);

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f83406f = {ht4.l0.getCreateSQLs(gl.e0.H, "AppBrandScreenshotInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f83407d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ht4.i0 db6) {
        super(db6, gl.e0.H, "AppBrandScreenshotInfo", gl.e0.f249064v);
        kotlin.jvm.internal.o.g(db6, "db");
        this.f83407d = db6;
    }

    public final AppBrandScreenshotInfo x0(String screenshotPath) {
        kotlin.jvm.internal.o.g(screenshotPath, "screenshotPath");
        new AppBrandScreenshotInfo().field_screenshotPath = screenshotPath;
        lt4.d0 d0VarI = gl.e0.f249059q.i();
        d0VarI.f300465d = gl.e0.f249060r.j(screenshotPath);
        d0VarI.f300464c = "MicroMsg.SDK.BaseAppBrandScreenshotInfo";
        return (AppBrandScreenshotInfo) d0VarI.a().o(this.f83407d, AppBrandScreenshotInfo.class);
    }
}
