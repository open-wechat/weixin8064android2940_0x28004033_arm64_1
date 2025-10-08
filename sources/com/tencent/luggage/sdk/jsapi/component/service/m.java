package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.utils.c3;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class m implements c3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f28979a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PBool f28980b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f28981c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PString f28983e;

    public m(f fVar, zc1.e0 e0Var, PBool pBool, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, String str, PString pString) {
        this.f28979a = e0Var;
        this.f28980b = pBool;
        this.f28981c = rVar;
        this.f28982d = str;
        this.f28983e = pString;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c3
    public void a(fk.k1 k1Var) {
        this.f28979a.f443487a = k1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        m2.e("MicroMsg.AppBrandJSContextInterface[multicontext]", "injectSdkScript-injectWithFd, contextId:%d, path:%s, onFailure:%s", Integer.valueOf(this.f28981c.o()), this.f28982d, str);
        this.f28983e.value = str;
        this.f28980b.value = false;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        this.f28980b.value = true;
    }
}
