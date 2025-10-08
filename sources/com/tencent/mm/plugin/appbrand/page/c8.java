package com.tencent.mm.plugin.appbrand.page;

import android.view.View;

/* loaded from: classes8.dex */
public class c8 implements com.tencent.mm.plugin.appbrand.widget.recent.k0 {

    /* renamed from: d */
    public final /* synthetic */ View f81424d;

    /* renamed from: e */
    public final /* synthetic */ d8 f81425e;

    public c8(d8 d8Var, View view) {
        this.f81425e = d8Var;
        this.f81424d = view;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.k0
    public void b(int i16) {
        d8 d8Var = this.f81425e;
        d8Var.f81489d.H1.setRefreshListener(null);
        d8Var.a(this.f81424d);
    }
}
