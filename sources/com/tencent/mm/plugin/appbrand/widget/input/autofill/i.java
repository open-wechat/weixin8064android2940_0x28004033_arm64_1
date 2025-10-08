package com.tencent.mm.plugin.appbrand.widget.input.autofill;

/* loaded from: classes12.dex */
public class i extends j {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f86071b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar) {
        super(null);
        this.f86071b = kVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.autofill.e0
    public void a(String str, d0 d0Var) {
        if (d0Var == d0.DELETE) {
            k kVar = this.f86071b;
            kVar.b(kVar.f86073a.getText());
        }
        e0 e0Var = this.f86072a;
        if (e0Var != null) {
            e0Var.a(str, d0Var);
        }
    }
}
