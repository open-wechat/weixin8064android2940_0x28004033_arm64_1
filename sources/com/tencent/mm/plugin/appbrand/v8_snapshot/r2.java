package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes8.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r2 f85563d = new r2();

    public r2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zDelete;
        String wxaPkgPath = (String) obj;
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        s3 s3VarO = f3.f85458d.o();
        if (s3VarO != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfoStorage", "deleteByWxaPkgPathAllCategory, wxaPkgPath: ".concat(wxaPkgPath), null);
            q3 q3Var = new q3();
            q3Var.field_arch = s3.f85572d;
            q3Var.field_wxaPkgPath = wxaPkgPath;
            zDelete = s3VarO.delete(q3Var, "arch", "wxaPkgPath");
        } else {
            zDelete = false;
        }
        return Boolean.valueOf(zDelete);
    }
}
