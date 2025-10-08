package m11;

import com.tencent.mm.autogen.mmdata.rpt.WAPrefetchGetCodeResultStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.j;
import com.tencent.mm.plugin.appbrand.launching.h6;
import com.tencent.mm.plugin.appbrand.launching.j6;
import com.tencent.mm.plugin.appbrand.launching.m6;
import com.tencent.mm.plugin.appbrand.launching.p5;
import com.tencent.mm.plugin.appbrand.launching.q5;
import com.tencent.mm.plugin.appbrand.launching.t6;
import com.tencent.mm.plugin.appbrand.launching.v6;
import com.tencent.mm.plugin.appbrand.report.quality.s;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.stubs.logger.Log;
import di5.l;
import h21.b5;
import h21.p4;
import h21.s3;
import kotlin.jvm.internal.o;
import rd5.t0;
import wq4.u20;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final q11.c f301956a;

    /* renamed from: b, reason: collision with root package name */
    public final l f301957b;

    /* renamed from: c, reason: collision with root package name */
    public final int f301958c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f301959d;

    public i(q11.c record, l onComplete) {
        o.g(record, "record");
        o.g(onComplete, "onComplete");
        this.f301956a = record;
        this.f301957b = onComplete;
        this.f301958c = record.field_reportId;
        this.f301959d = record.field_retriedCount > 0;
    }

    public static final void b(i iVar, boolean z16) {
        boolean z17 = iVar.f301959d;
        o11.f.INSTANCE.b(iVar.f301958c, z16 ? z17 ? 52 : 47 : z17 ? 53 : 48);
        WAPrefetchGetCodeResultStruct wAPrefetchGetCodeResultStruct = new WAPrefetchGetCodeResultStruct();
        j jVar = (j) h9.Ma(j.class);
        q11.c cVar = iVar.f301956a;
        wAPrefetchGetCodeResultStruct.f59082d = wAPrefetchGetCodeResultStruct.b("Username", jVar.O0(cVar.field_appId), true);
        wAPrefetchGetCodeResultStruct.f59083e = wAPrefetchGetCodeResultStruct.b("Appid", cVar.field_appId, true);
        wAPrefetchGetCodeResultStruct.f59084f = cVar.field_version;
        wAPrefetchGetCodeResultStruct.f59085g = 0L;
        wAPrefetchGetCodeResultStruct.f59086h = s.c();
        wAPrefetchGetCodeResultStruct.f59087i = z16 ? 1L : 0L;
        wAPrefetchGetCodeResultStruct.f59088j = cVar.field_retriedCount;
        wAPrefetchGetCodeResultStruct.f59089k = cVar.field_cmdSequence;
        wAPrefetchGetCodeResultStruct.f59090l = cVar.field_reportId;
        wAPrefetchGetCodeResultStruct.f59091m = cVar.field_packageType;
        wAPrefetchGetCodeResultStruct.f59092n = wAPrefetchGetCodeResultStruct.b("PackageKey", cVar.field_packageKey, true);
        wAPrefetchGetCodeResultStruct.k();
    }

    public final void a(int i16, String str) {
        Log.printFormat(i16, "MicroMsg.AppBrand.PreDownload.ActionGetNormalPkg", "appId:" + this.f301956a.field_appId + ", packageKey:" + this.f301956a.field_packageKey + ", packageType:" + this.f301956a.field_packageType + ", version:" + this.f301956a.field_version + ", " + str, new Object[0]);
        if (14 == this.f301956a.field_scene) {
            String str2 = z.f182616a;
            if (vs4.c.a()) {
                ((t0) t0.f344539d).B(new f(str));
            }
        }
    }

    public final void c() {
        b5 b5VarV1;
        p4 p4VarD0;
        o11.f.INSTANCE.b(this.f301958c, this.f301959d ? 51 : 46);
        int i16 = q5.f80206a;
        p5 p5Var = p5.f80007b;
        s3 s3VarPa = h9.Pa();
        boolean z16 = false;
        q11.c cVar = this.f301956a;
        if (s3VarPa != null && (b5VarV1 = s3VarPa.v1(cVar.field_appId, "appInfo")) != null && (p4VarD0 = b5VarV1.D0()) != null && p4VarD0.b()) {
            z16 = true;
        }
        boolean z17 = !p5Var.a(z16, e7.a());
        h6 h6Var = v6.f80392a;
        String field_appId = cVar.field_appId;
        o.f(field_appId, "field_appId");
        m6 m6Var = new m6(field_appId, cVar.field_packageKey, cVar.field_packageType, 0, new t6(cVar.field_version, 0L, 2, null), z17);
        j6 j6Var = new j6(cVar.field_scene, cVar.field_localRequestUsername, cVar.field_localRequestAppId);
        u20 u20Var = new u20();
        u20Var.f411239f = 1;
        h6.a(h6Var, m6Var, new g(this), new h(this), null, null, u20Var, j6Var, null, null, null, 920, null);
    }
}
