package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes8.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WxaPkgV8SnapshotInfo f85435d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo) {
        super(1);
        this.f85435d = wxaPkgV8SnapshotInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String wxaPkgPath = (String) obj;
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        s3 s3VarO = f3.f85458d.o();
        return Boolean.valueOf((s3VarO != null ? s3VarO.O0(wxaPkgPath, this.f85435d.f85420h) : null) != null);
    }
}
