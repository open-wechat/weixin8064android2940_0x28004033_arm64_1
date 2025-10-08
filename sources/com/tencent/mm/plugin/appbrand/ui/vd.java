package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public final class vd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f85062d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(xd xdVar) {
        super(0);
        this.f85062d = xdVar;
    }

    @Override // di5.a
    public Object invoke() {
        xd xdVar = this.f85062d;
        com.tencent.mm.plugin.appbrand.page.od odVarV = xdVar.f85109d.V();
        if (odVarV != null) {
            return odVarV.b(xdVar.f85109d.f70463d, rd1.b.class);
        }
        return null;
    }
}
