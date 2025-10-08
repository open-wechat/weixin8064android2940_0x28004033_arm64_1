package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.utils.c3;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes8.dex */
public class l implements c3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f28977a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PBool f28978b;

    public l(f fVar, zc1.e0 e0Var, PBool pBool) {
        this.f28977a = e0Var;
        this.f28978b = pBool;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c3
    public void a(fk.k1 k1Var) {
        this.f28977a.f443487a = k1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        this.f28978b.value = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f28978b.value = true;
    }
}
