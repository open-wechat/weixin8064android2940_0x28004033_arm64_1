package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.content.Intent;

/* loaded from: classes10.dex */
public class g implements ue.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f75827a;

    public g(h hVar) {
        this.f75827a = hVar;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        h hVar = this.f75827a;
        if (i16 == 0) {
            hVar.f75831f.a(hVar.f75832g, hVar.f75833h.o("cancel"));
        } else {
            hVar.f75831f.a(hVar.f75832g, hVar.f75833h.o("ok"));
        }
    }
}
