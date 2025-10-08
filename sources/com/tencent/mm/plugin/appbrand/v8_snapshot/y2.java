package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes8.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f85600d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(l3 l3Var) {
        super(1);
        this.f85600d = l3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String wxaPkgPath = (String) obj;
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        s3 s3VarO = f3.f85458d.o();
        return Boolean.valueOf((s3VarO != null ? s3VarO.O0(wxaPkgPath, this.f85600d) : null) != null);
    }
}
