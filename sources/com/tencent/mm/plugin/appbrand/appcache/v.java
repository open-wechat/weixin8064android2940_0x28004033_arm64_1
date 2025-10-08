package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.autogen.events.WxaGetDownloadUrlReportEvent;
import dl.d30;

/* loaded from: classes8.dex */
public class v implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f71596a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f71597b;

    public v(u uVar, long j16) {
        this.f71597b = uVar;
        this.f71596a = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        WxaGetDownloadUrlReportEvent wxaGetDownloadUrlReportEvent = new WxaGetDownloadUrlReportEvent();
        d30 d30Var = wxaGetDownloadUrlReportEvent.f52344g;
        d30Var.f212553a = this.f71597b;
        d30Var.f212555c = this.f71596a;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        d30Var.f212556d = System.currentTimeMillis();
        d30Var.f212554b = fVar;
        wxaGetDownloadUrlReportEvent.e();
        return fVar;
    }
}
