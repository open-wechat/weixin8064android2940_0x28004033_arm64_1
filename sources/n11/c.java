package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.app.k0;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.plugin.appbrand.appcache.predownload.u0;
import com.tencent.mm.plugin.appbrand.appcache.z5;
import com.tencent.mm.plugin.appbrand.launching.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.TimeUnit;
import rd5.t0;
import wq4.s27;
import wq4.v27;
import zc1.f0;

/* loaded from: classes8.dex */
public class c extends a {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.appcache.predownload.o f308156a;

    /* renamed from: b, reason: collision with root package name */
    public final int f308157b;

    public c(com.tencent.mm.plugin.appbrand.appcache.predownload.o oVar) {
        this.f308156a = oVar;
        this.f308157b = oVar != null ? oVar.f71477p : 0;
    }

    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        int i16;
        u0 u0VarAa;
        v27 v27Var = (v27) obj;
        q11.c cVar = null;
        if (x8.K0(str2)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdGetCode", "getCode nil appId", null);
            return Boolean.FALSE;
        }
        if (x8.K0(v27Var.f412190m)) {
            m2.e("MicroMsg.AppBrand.Predownload.CmdGetCode", "getCode(%s | %s), nil md5", str, str2);
            return Boolean.FALSE;
        }
        m5 m5Var = new m5(str2, v27Var.f412191n, v27Var.f412192o);
        if (this.f308157b == 15 && (u0VarAa = u0.aa()) != null) {
            u0VarAa.fa(m5Var.toString());
            String key = m5Var.toString();
            int i17 = v27Var.f412189i;
            long seconds = TimeUnit.DAYS.toSeconds(30L);
            kotlin.jvm.internal.o.g(key, "key");
            r4 r4VarA = k0.f70805a.a();
            if (r4VarA != null) {
                r4VarA.y(u0VarAa.ga(key, i17), seconds);
            }
        }
        WxaPkgWrappingInfo wxaPkgWrappingInfoB = v3.b(m5Var.toString(), 0);
        if (wxaPkgWrappingInfoB != null && (i16 = wxaPkgWrappingInfoB.pkgVersion) >= v27Var.f412189i) {
            m2.j("MicroMsg.AppBrand.Predownload.CmdGetCode", "call, localUsage(%d) ok, cmd_appId(%s), cmd_version(%d)", Integer.valueOf(i16), str2, Integer.valueOf(v27Var.f412189i));
            o11.f.INSTANCE.b(v27Var.f412184d.f409550f, 44);
            com.tencent.mm.plugin.appbrand.appcache.predownload.o oVar = this.f308156a;
            if (14 == (oVar != null ? oVar.f71477p : 0)) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (vs4.c.a()) {
                    ((t0) t0.f344539d).B(new c$$a());
                }
            }
            return Boolean.FALSE;
        }
        if (v27Var.f412188h && ((z5) h9.Ma(z5.class)).O0(str2, 1, v27Var.f412189i) != null) {
            m2.j("MicroMsg.AppBrand.Predownload.CmdGetCode", "call IsEncrypt=true, encryptPkg ok, cmd_appId(%s), cmd_version(%d)", str2, Integer.valueOf(v27Var.f412189i));
            o11.f.INSTANCE.b(v27Var.f412184d.f409550f, 45);
            return Boolean.FALSE;
        }
        q11.d dVar = (q11.d) h9.Ma(q11.d.class);
        long jB = f0.b(v27Var.f412184d.f409549e);
        com.tencent.mm.plugin.appbrand.appcache.predownload.o oVar2 = this.f308156a;
        dVar.getClass();
        if (!x8.K0(str2)) {
            q11.c cVar2 = new q11.c();
            cVar2.field_appId = str2;
            cVar2.field_version = v27Var.f412189i;
            cVar2.field_type = v27Var.f412188h ? 1 : 0;
            String str4 = v27Var.f412191n;
            if (str4 == null) {
                str4 = "";
            }
            cVar2.field_packageKey = str4;
            cVar2.field_packageType = v27Var.f412192o;
            boolean z16 = dVar.get(cVar2, new String[0]);
            cVar2.field_firstTimeTried = false;
            cVar2.field_lastRetryTime = 0L;
            cVar2.field_retriedCount = 0;
            cVar2.field_retryTimes = v27Var.f412186f;
            cVar2.field_retryInterval = v27Var.f412187g;
            cVar2.field_networkType = v27Var.f412185e;
            cVar2.field_pkgMd5 = v27Var.f412190m;
            cVar2.field_reportId = v27Var.f412184d.f409550f;
            cVar2.field_cmdSequence = jB;
            if (oVar2 != null) {
                cVar2.field_scene = oVar2.f71477p;
                cVar2.field_localRequestKey = oVar2.f71485x;
                cVar2.field_localRequestUsername = oVar2.f71474m;
                cVar2.field_localRequestAppId = oVar2.f71475n;
            }
            if (z16 ? dVar.update(cVar2, new String[0]) : dVar.insert(cVar2)) {
                cVar = cVar2;
            }
        }
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(cVar != null);
        m2.j("MicroMsg.AppBrand.Predownload.CmdGetCode", "getCode, writeCmd %b", objArr);
        ((com.tencent.mm.plugin.appbrand.appstorage.j) h9.Ma(com.tencent.mm.plugin.appbrand.appstorage.j.class)).x0(str2, str);
        return Boolean.valueOf(cVar != null);
    }

    @Override // n11.a
    public s27 d(Object obj) {
        return ((v27) obj).f412184d;
    }

    @Override // n11.a
    public String e() {
        return "CmdGetCode";
    }

    @Override // n11.a
    public boolean f() {
        boolean zI;
        if (u0.aa() == null) {
            return false;
        }
        r4 r4VarA = k0.f70805a.a();
        if (r4VarA != null) {
            zI = r4VarA.i("MicroMsg.AppBrand.PreDownloadServiceExportImpl.CanRetryOnGetCodeSequenceNotChangedForScene:" + this.f308157b, false);
        } else {
            zI = false;
        }
        return zI;
    }
}
