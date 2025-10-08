package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;

/* loaded from: classes.dex */
public class qa implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ c0 f77972d;

    /* renamed from: e */
    public final /* synthetic */ int f77973e;

    /* renamed from: f */
    public final /* synthetic */ ra f77974f;

    public qa(ra raVar, c0 c0Var, int i16) {
        this.f77974f = raVar;
        this.f77972d = c0Var;
        this.f77973e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("ret", "fail");
        string.equals("ok");
        String strO = this.f77974f.o(string);
        int i16 = this.f77973e;
        c0 c0Var = this.f77972d;
        c0Var.a(i16, strO);
        if (bundle.getInt("closeWindow", 0) == 1) {
            c0Var.getRuntime().n();
        }
    }
}
