package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.magicar.MagicAR;
import com.tencent.mm.libmmwebrtc.MMWebRTCBinding;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e0 implements com.tencent.mm.plugin.appbrand.jsruntime.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f28914d;

    public e0(z zVar) {
        this.f28914d = zVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
    public void onDestroy() {
        m2.j("Luggage.BaseAppBrandServiceLogic", "hy: bindings triggered destroy", null);
        z zVar = this.f28914d;
        MMWebRTCBinding mMWebRTCBinding = zVar.f29068h;
        if (mMWebRTCBinding != null) {
            mMWebRTCBinding.destroy();
        }
        if (zVar.f29069i != null) {
            m2.j("Luggage.BaseAppBrandServiceLogic", "uint wemedia", null);
            zVar.f29069i.uint();
            zVar.f29069i = null;
            m2.j("Luggage.BaseAppBrandServiceLogic", "uint wemedia done", null);
        }
        if (zVar.f29071n != null) {
            m2.j("Luggage.BaseAppBrandServiceLogic", "before destroy gameaccelerate", null);
            zVar.f29071n.b();
            zVar.f29071n = null;
            m2.j("Luggage.BaseAppBrandServiceLogic", "after destroy gameaccelerate", null);
        }
        e eVar = zVar.f29066f;
        if (eVar != null) {
            eVar.f28913b.b();
            zVar.f29066f.f28912a.notifyDestroy();
        }
        MagicAR magicAR = zVar.f29070m;
        if (magicAR != null) {
            magicAR.destroy();
        }
        zVar.f29070m = null;
    }
}
