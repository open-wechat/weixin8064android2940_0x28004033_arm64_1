package n11;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appcache.m5;
import com.tencent.mm.plugin.appbrand.appcache.y5;
import com.tencent.mm.plugin.appbrand.appcache.z5;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.plugin.appbrand.launching.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Locale;
import java.util.concurrent.ConcurrentSkipListSet;
import oh5.f0;
import rg0.j1;

/* loaded from: classes8.dex */
public class u implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q11.c f308179a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f308180b;

    public u(x xVar, q11.c cVar) {
        this.f308180b = xVar;
        this.f308179a = cVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        WxaPkgWrappingInfo wxaPkgWrappingInfoB;
        final q11.c cVar = this.f308179a;
        m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "try record %s", cVar);
        ((ConcurrentSkipListSet) this.f308180b.f308191f).add(cVar.field_appId);
        m5 m5Var = new m5(cVar.field_appId, cVar.field_packageKey, cVar.field_packageType);
        try {
            wxaPkgWrappingInfoB = v3.b(m5Var.toString(), 0);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", e16, "[Captured crash]", new Object[0]);
            wxaPkgWrappingInfoB = null;
        }
        if (wxaPkgWrappingInfoB == null || wxaPkgWrappingInfoB.pkgVersion < cVar.field_version) {
            if (!cVar.field_firstTimeTried) {
                cVar.field_firstTimeTried = true;
                cVar.field_lastRetryTime = x8.i1();
                ((q11.d) h9.Ma(q11.d.class)).update(cVar, new String[0]);
            } else if (cVar.field_retryTimes <= 0) {
                m2.e("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "record(%s) retryTimes == 0, skip", m5Var.toString());
                ((q11.d) h9.Ma(q11.d.class)).delete(cVar, new String[0]);
            } else if (cVar.field_lastRetryTime + cVar.field_retryInterval > x8.i1()) {
                m2.e("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "exceed record(%s) retryInterval %d, skip", m5Var.toString(), Long.valueOf(cVar.field_retryInterval));
            } else {
                int i16 = cVar.field_retriedCount + 1;
                if (i16 > cVar.field_retryTimes) {
                    m2.e("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "exceed record(%s) retryTimes %d, skip", m5Var.toString(), Integer.valueOf(cVar.field_retryTimes));
                    ((q11.d) h9.Ma(q11.d.class)).delete(cVar, new String[0]);
                } else {
                    cVar.field_retriedCount = i16;
                    cVar.field_lastRetryTime = x8.i1();
                    ((q11.d) h9.Ma(q11.d.class)).update(cVar, new String[0]);
                }
            }
            if (cVar.field_type == 0) {
                z9 z9VarGa = h9.ga();
                String string = m5Var.toString();
                int i17 = cVar.field_version;
                String str = cVar.field_pkgMd5;
                z9VarGa.h(string);
                z9VarGa.l(string, 0, i17, str, null);
                final e65.b bVarB = e65.u.b();
                bVarB.b();
                new m11.i(cVar, new di5.l() { // from class: n11.u$$a
                    @Override // di5.l
                    public final Object invoke(Object obj2) {
                        int i18;
                        Boolean bool = (Boolean) obj2;
                        u uVar = this.f308181d;
                        uVar.getClass();
                        boolean zA = j1.a();
                        q11.c cVar2 = cVar;
                        if (zA) {
                            if (bool.booleanValue() && !TextUtils.isEmpty(cVar2.field_localRequestKey)) {
                                com.tencent.mm.plugin.appbrand.appcache.predownload.d0.f71356a.c(cVar2);
                            } else if (!bool.booleanValue() && (((i18 = cVar2.field_retryTimes) <= 0 || cVar2.field_retriedCount + 1 > i18) && !TextUtils.isEmpty(cVar2.field_localRequestKey))) {
                                com.tencent.mm.plugin.appbrand.appcache.predownload.d0.f71356a.b(cVar2);
                            }
                            bVarB.resume();
                        } else {
                            String str2 = String.format(Locale.ENGLISH, "appId[%s] packageKey[%s] packageType[%d] version[%d]", cVar2.field_appId, cVar2.field_packageKey, Integer.valueOf(cVar2.field_packageType), Integer.valueOf(cVar2.field_version));
                            uVar.f308180b.h();
                            m2.e("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "predownload normal pkg onResult AccountNotReady " + str2, null);
                        }
                        return f0.f319900a;
                    }
                }).c();
            } else {
                z5 z5Var = (z5) h9.Ma(z5.class);
                y5 y5VarO0 = z5Var.O0(cVar.field_appId, cVar.field_type, cVar.field_version);
                if (y5VarO0 != null) {
                    m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "record(%s %d %d) integrated, decryptResult %b", cVar.field_appId, Integer.valueOf(cVar.field_type), Integer.valueOf(cVar.field_version), Boolean.valueOf(n.h(y5VarO0, m.GET_CODE)));
                } else {
                    String str2 = cVar.field_appId;
                    int i18 = cVar.field_type;
                    int i19 = cVar.field_version;
                    String str3 = cVar.field_pkgMd5;
                    y5 y5Var = new y5();
                    y5Var.field_appId = str2;
                    y5Var.field_type = i18;
                    y5Var.field_version = i19;
                    boolean z16 = z5Var.get(y5Var, new String[0]);
                    y5Var.field_pkgMd5 = str3;
                    if (z16) {
                        z5Var.update(y5Var, new String[0]);
                    } else {
                        z5Var.insert(y5Var);
                    }
                    e65.b bVarB2 = e65.u.b();
                    bVarB2.b();
                    ma5.g gVarC = ma5.h.c(cVar);
                    gVarC.H(new m11.e());
                    gVarC.K(new v(this, bVarB2));
                }
            }
        } else {
            m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "available pkg(%s %d) >= record(%s %d), skip", m5Var.toString(), Integer.valueOf(wxaPkgWrappingInfoB.pkgVersion), m5Var.toString(), Integer.valueOf(cVar.field_version));
            ((q11.d) h9.Ma(q11.d.class)).delete(cVar, new String[0]);
        }
        return null;
    }
}
