package com.tencent.mm.plugin.appbrand;

/* loaded from: classes6.dex */
public final class o0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f81180a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f81181b;

    /* renamed from: c */
    public final /* synthetic */ String f81182c;

    /* renamed from: d */
    public final /* synthetic */ int f81183d;

    public o0(com.tencent.mm.ui.widget.dialog.o3 o3Var, di5.a aVar, String str, int i16) {
        this.f81180a = o3Var;
        this.f81181b = aVar;
        this.f81182c = str;
        this.f81183d = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f81180a.z();
        di5.a aVar = this.f81181b;
        if (aVar != null) {
            aVar.invoke();
        }
        s0 s0Var = s0.f83349a;
        String str = this.f81182c;
        if (str == null) {
            str = "";
        }
        s0Var.a(str, this.f81183d, 3);
    }
}
