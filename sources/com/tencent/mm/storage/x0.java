package com.tencent.mm.storage;

/* loaded from: classes6.dex */
public final class x0 extends ht4.l0 {

    /* renamed from: e */
    public static final String[] f183882e;

    /* renamed from: d */
    public final ht4.i0 f183883d;

    static {
        ht4.e0 e0Var = v0.D;
        f183882e = new String[]{ht4.l0.getCreateSQLs(v0.D, "BizScreenshotInfo")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(ht4.i0 db6) {
        super(db6, v0.D, "BizScreenshotInfo", gl.i1.f249991r);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = v0.D;
        this.f183883d = db6;
    }

    public final v0 x0(String screenshotPath) {
        kotlin.jvm.internal.o.g(screenshotPath, "screenshotPath");
        new v0().field_screenshotPath = screenshotPath;
        lt4.d0 d0VarI = gl.i1.f249988o.i();
        d0VarI.f300465d = gl.i1.f249989p.j(screenshotPath);
        d0VarI.f300464c = "MicroMsg.SDK.BaseBizScreenshotInfo";
        return (v0) d0VarI.a().o(this.f183883d, v0.class);
    }
}
