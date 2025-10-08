package com.tencent.mm.plugin.appbrand;

import android.content.Context;

/* loaded from: classes6.dex */
public final class q0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ Context f82622a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f82623b;

    /* renamed from: c */
    public final /* synthetic */ String f82624c;

    /* renamed from: d */
    public final /* synthetic */ int f82625d;

    public q0(Context context, di5.a aVar, String str, int i16) {
        this.f82622a = context;
        this.f82623b = aVar;
        this.f82624c = str;
        this.f82625d = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        s0 s0Var = s0.f83349a;
        ((com.tencent.mm.plugin.appbrand.app.n2) ((com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class))).aa(this.f82622a, 11, false);
        di5.a aVar = this.f82623b;
        if (aVar != null) {
            aVar.invoke();
        }
        String str = this.f82624c;
        if (str == null) {
            str = "";
        }
        s0Var.a(str, this.f82625d, 4);
    }
}
