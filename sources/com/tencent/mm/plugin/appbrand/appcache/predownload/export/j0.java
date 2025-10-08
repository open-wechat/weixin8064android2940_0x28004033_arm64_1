package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.launching.m6;
import com.tencent.mm.plugin.appbrand.launching.y5;
import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m6 f71413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f5 f71414e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m6 m6Var, f5 f5Var) {
        super(2);
        this.f71413d = m6Var;
        this.f71414e = f5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y5 err = (y5) obj;
        String str = (String) obj2;
        kotlin.jvm.internal.o.g(err, "err");
        StringBuilder sb6 = new StringBuilder("startDownloadPkg, onError, request:");
        sb6.append(this.f71413d);
        sb6.append(", errCode:");
        int i16 = err.f80537d;
        sb6.append(i16);
        sb6.append(", errMsg:");
        sb6.append(str);
        m2.e("MicroMsg.WxaPkgDownloaderExportServiceImpl", sb6.toString(), null);
        f5 f5Var = this.f71414e;
        if (f5Var != null) {
            f5Var.a(i16, str);
        }
        return oh5.f0.f319900a;
    }
}
