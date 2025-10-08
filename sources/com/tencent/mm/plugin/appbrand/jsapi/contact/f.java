package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;

/* loaded from: classes10.dex */
public class f implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ h f75823a;

    public f(h hVar) {
        this.f75823a = hVar;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        h hVar = this.f75823a;
        if (i16 == 0) {
            hVar.f75831f.a(hVar.f75832g, hVar.f75833h.o("cancel"));
        } else {
            hVar.f75831f.a(hVar.f75832g, hVar.f75833h.o("ok"));
        }
    }
}
