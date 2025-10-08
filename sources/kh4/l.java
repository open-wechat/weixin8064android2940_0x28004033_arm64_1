package kh4;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f289535d;

    /* renamed from: e */
    public final /* synthetic */ int f289536e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, int i16) {
        super(0);
        this.f289535d = jVar;
        this.f289536e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        ih4.i iVar = ih4.i.f270105a;
        j jVar = this.f289535d;
        String appId = jVar.f289533e;
        kotlin.jvm.internal.o.g(appId, "appId");
        int i16 = 0;
        w8 w8VarA = iVar.a(appId, 0);
        if (w8VarA == null) {
            m2.j("MicroMsg.WebCanvasPackageDownManager", "getWxaPkgVersion pkgInfo is null", null);
        } else {
            i16 = w8VarA.field_version;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20781, jVar.f289533e, Integer.valueOf(i16), Integer.valueOf(this.f289536e), 3, "");
        return oh5.f0.f319900a;
    }
}
