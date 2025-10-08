package com.tencent.mm.plugin.appbrand;

/* loaded from: classes6.dex */
public final class p0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f81262a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f81263b;

    /* renamed from: c */
    public final /* synthetic */ String f81264c;

    /* renamed from: d */
    public final /* synthetic */ int f81265d;

    public p0(com.tencent.mm.ui.widget.dialog.o3 o3Var, di5.a aVar, String str, int i16) {
        this.f81262a = o3Var;
        this.f81263b = aVar;
        this.f81264c = str;
        this.f81265d = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f81262a.z();
        di5.a aVar = this.f81263b;
        if (aVar != null) {
            aVar.invoke();
        }
        s0 s0Var = s0.f83349a;
        String str = this.f81264c;
        if (str == null) {
            str = "";
        }
        s0Var.a(str, this.f81265d, 3);
    }
}
