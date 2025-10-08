package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import java.util.List;

/* loaded from: classes8.dex */
public final class fa extends com.tencent.luggage.sdk.launching.h implements c65.a {

    /* renamed from: e, reason: collision with root package name */
    public AppBrandRuntime f79731e;

    /* renamed from: f, reason: collision with root package name */
    public final String f79732f;

    /* renamed from: g, reason: collision with root package name */
    public da1.o f79733g;

    public fa(AppBrandRuntime appBrandRuntime, String str, da1.o oVar, kotlin.jvm.internal.i iVar) {
        this.f79731e = appBrandRuntime;
        this.f79732f = str;
        this.f79733g = oVar;
        if (appBrandRuntime != null) {
            appBrandRuntime.keep(this);
        }
    }

    @Override // com.tencent.luggage.sdk.launching.h
    public void a(Parcelable parcelable) {
        ModularizingPkgRetrieverContract$IPCCallResult modularizingPkgRetrieverContract$IPCCallResult = (ModularizingPkgRetrieverContract$IPCCallResult) parcelable;
        if (modularizingPkgRetrieverContract$IPCCallResult == null) {
            return;
        }
        try {
            int i16 = modularizingPkgRetrieverContract$IPCCallResult.f79574d;
            if (i16 == 1) {
                da1.o oVar = this.f79733g;
                if (oVar != null) {
                    WxaPkgLoadProgress wxaPkgLoadProgress = modularizingPkgRetrieverContract$IPCCallResult.f79575e;
                    kotlin.jvm.internal.o.d(wxaPkgLoadProgress);
                    oVar.a(wxaPkgLoadProgress);
                    return;
                }
                return;
            }
            if (i16 != 2) {
                return;
            }
            StringBuilder sb6 = new StringBuilder("onResult, appId:");
            AppBrandRuntime appBrandRuntime = this.f79731e;
            sb6.append(appBrandRuntime != null ? appBrandRuntime.f70470m : null);
            sb6.append(", module:");
            sb6.append(this.f79732f);
            sb6.append(", succeed:");
            sb6.append(modularizingPkgRetrieverContract$IPCCallResult.f79577g);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ModularizingPkgRetrieverContract.IPCCallback", sb6.toString(), null);
            if (modularizingPkgRetrieverContract$IPCCallResult.f79577g) {
                da1.o oVar2 = this.f79733g;
                if (oVar2 != null) {
                    List list = modularizingPkgRetrieverContract$IPCCallResult.f79576f;
                    kotlin.jvm.internal.o.d(list);
                    oVar2.b(true, list);
                }
            } else {
                da1.o oVar3 = this.f79733g;
                if (oVar3 != null) {
                    oVar3.b(false, null);
                }
            }
            dead();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ModularizingPkgRetrieverContract.IPCCallback", "IPCCallTask.onCallback t=" + th6, null);
            ((rd5.t0) rd5.t0.f344539d).B(new ea(th6));
        }
    }

    @Override // c65.a
    public void dead() {
        AppBrandRuntime appBrandRuntime = this.f79731e;
        if (appBrandRuntime != null) {
            appBrandRuntime.Z3(this);
        }
        this.f79731e = null;
        this.f79733g = null;
    }
}
