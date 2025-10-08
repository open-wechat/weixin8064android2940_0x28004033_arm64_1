package com.tencent.luggage.sdk.jsapi.component.service;

import android.content.res.AssetFileDescriptor;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class r extends u {

    /* renamed from: l */
    public String f29026l;

    /* renamed from: m */
    public boolean f29027m;

    /* renamed from: n */
    public final /* synthetic */ Runnable f29028n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(n nVar, String str, AssetFileDescriptor assetFileDescriptor, x xVar, n nVar2, boolean z16, Runnable runnable) {
        super(str, assetFileDescriptor, xVar, nVar2, z16, (o) null);
        this.f29028n = runnable;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.u, com.tencent.mm.plugin.appbrand.utils.c3
    public void a(fk.k1 k1Var) {
        super.a(k1Var);
        if (this.f29027m && "Abort for empty source".equals(this.f29026l)) {
            this.f29028n.run();
        } else {
            super.b(this.f29026l);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.u, com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        m2.e("Luggage.AppBrandMiniProgramServiceLogicImp", "execInternalInitScript with fd, onFailure:%s", str);
        this.f29026l = str;
        this.f29027m = true;
    }
}
