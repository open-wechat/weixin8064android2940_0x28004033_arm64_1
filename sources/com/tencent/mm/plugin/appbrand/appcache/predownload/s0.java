package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;
import h21.p4;

/* loaded from: classes8.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71495d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f71496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(String str, long j16) {
        super(0);
        this.f71495d = str;
        this.f71496e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f71495d;
        b5 b5VarG1 = h9.Pa().G1(str, "appInfo");
        p4 p4VarD0 = b5VarG1 != null ? b5VarG1.D0() : null;
        if (p4VarD0 != null) {
            boolean zB = p4VarD0.b();
            long j16 = this.f71496e;
            if (zB) {
                m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchWeAppQRCode tryPreload WAGAME username:" + str + ", timestamp:" + j16, null);
                com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().O(LuggageServiceType.f29143f, r5.f83596t);
            } else if (p4VarD0.c()) {
                m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchWeAppQRCode tryPreload FAKE NATIVE username:" + str + ", timestamp:" + j16, null);
                com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().O(LuggageServiceType.f29142e, r5.f83596t);
            } else {
                m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchWeAppQRCode tryPreload WASERVICE username:" + str + ", timestamp:" + j16, null);
                com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().O(LuggageServiceType.f29142e, r5.f83596t);
            }
        }
        return oh5.f0.f319900a;
    }
}
