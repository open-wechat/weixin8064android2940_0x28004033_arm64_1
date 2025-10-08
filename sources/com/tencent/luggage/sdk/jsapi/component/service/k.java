package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.utils.c3;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;

/* loaded from: classes8.dex */
public class k implements c3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PBool f28968a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f28969b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PInt f28970c;

    public k(f fVar, PBool pBool, zc1.e0 e0Var, PInt pInt) {
        this.f28968a = pBool;
        this.f28969b = e0Var;
        this.f28970c = pInt;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c3
    public void a(fk.k1 k1Var) {
        this.f28969b.f443487a = k1Var;
        this.f28970c.value = k1Var.sourceLength;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        this.f28968a.value = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f28968a.value = true;
    }
}
