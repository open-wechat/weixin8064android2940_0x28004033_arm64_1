package e91;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemJsApiInfoCGIStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o3;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.launching.ILaunchWxaAppInfoNotify$PluginIpcWrapper;
import com.tencent.mm.plugin.appbrand.launching.eb;
import com.tencent.mm.plugin.appbrand.launching.gb;
import com.tencent.mm.plugin.appbrand.launching.m9;
import com.tencent.mm.plugin.appbrand.launching.x2;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.plugin.appbrand.report.quality.s;
import com.tencent.mm.plugin.appbrand.utils.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fl.l0;
import fl.m0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import wq4.u17;
import wq4.u20;
import wq4.v17;
import wq4.w17;
import wq4.x17;

/* loaded from: classes8.dex */
public class m extends com.tencent.mm.plugin.appbrand.networking.d {

    /* renamed from: o */
    public final String f219863o;

    /* renamed from: p */
    public final int f219864p;

    /* renamed from: q */
    public final u17 f219865q;

    /* renamed from: r */
    public final QualitySession f219866r;

    /* renamed from: s */
    public final gb f219867s;

    /* renamed from: u */
    public final WeAppQualitySystemJsApiInfoCGIStruct f219869u;

    /* renamed from: t */
    public volatile boolean f219868t = false;

    /* renamed from: v */
    public volatile HashMap f219870v = new HashMap();

    public m(String str, int i16, List list, boolean z16, String str2, QualitySession session, gb gbVar, u20 u20Var) {
        this.f219863o = str;
        this.f219864p = i16;
        this.f219866r = session;
        this.f219867s = gbVar;
        kotlin.jvm.internal.o.g(session, "session");
        WeAppQualitySystemJsApiInfoCGIStruct weAppQualitySystemJsApiInfoCGIStruct = new WeAppQualitySystemJsApiInfoCGIStruct();
        weAppQualitySystemJsApiInfoCGIStruct.f59846e = weAppQualitySystemJsApiInfoCGIStruct.b("AppId", session.f83043e, true);
        weAppQualitySystemJsApiInfoCGIStruct.f59845d = weAppQualitySystemJsApiInfoCGIStruct.b("InstanceId", session.f83042d, true);
        int i17 = session.f83044f;
        weAppQualitySystemJsApiInfoCGIStruct.f59848g = i17 != 1 ? i17 != 2 ? i17 != 3 ? null : l0.demo : l0.debug : l0.release;
        weAppQualitySystemJsApiInfoCGIStruct.f59849h = session.f83045g;
        weAppQualitySystemJsApiInfoCGIStruct.f59851j = session.f83046h;
        weAppQualitySystemJsApiInfoCGIStruct.f59847f = session.f83047i;
        if (0 == weAppQualitySystemJsApiInfoCGIStruct.f59856o) {
            weAppQualitySystemJsApiInfoCGIStruct.f59856o = s.c();
        }
        this.f219869u = weAppQualitySystemJsApiInfoCGIStruct;
        weAppQualitySystemJsApiInfoCGIStruct.f59855n = z16 ? m0.sync : m0.async;
        weAppQualitySystemJsApiInfoCGIStruct.f59856o = s.c();
        this.f219865q = new u17();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            w17 w17Var = new w17();
            w17Var.f413079d = pVar.f219874a;
            w17Var.f413080e = pVar.f219875b;
            this.f219865q.f411233d.add(w17Var);
        }
        u17 u17Var = this.f219865q;
        Objects.requireNonNull(u20Var);
        u17Var.f411234e = u20Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3827;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaattr/wxajsapiinfo";
        lVar.f66574a = this.f219865q;
        lVar.f66575b = new v17();
        k(lVar.a());
        Object[] objArr = new Object[7];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        StringBuilder sb6 = new StringBuilder("[");
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            p pVar2 = (p) it5.next();
            sb6.append("{appId:");
            sb6.append(pVar2.f219874a);
            sb6.append(", appType:");
            sb6.append(pVar2.f219875b);
            sb6.append("}");
        }
        sb6.append("]");
        objArr[2] = sb6.toString();
        objArr[3] = Boolean.valueOf(z16);
        objArr[4] = str2;
        objArr[5] = session.f83042d;
        objArr[6] = ht0.a.a(u20Var);
        m2.j("MicroMsg.AppBrand.CgiWxaJsApiInfo", "<init> appId:%s, versionType:%d, appIdList:%s, sync:%b, sessionId:%s, instanceId:%s, source:%s", objArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String A() {
        return this.f219866r.f83042d;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    /* renamed from: D */
    public void v(int i16, int i17, String str, v17 v17Var, n1 n1Var) {
        String str2;
        LinkedList linkedList;
        WeAppQualitySystemJsApiInfoCGIStruct weAppQualitySystemJsApiInfoCGIStruct = this.f219869u;
        try {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            weAppQualitySystemJsApiInfoCGIStruct.f59853l = jCurrentTimeMillis;
            weAppQualitySystemJsApiInfoCGIStruct.f59850i = jCurrentTimeMillis - weAppQualitySystemJsApiInfoCGIStruct.f59852k;
            if (ha1.a.a(i16, i17, v17Var)) {
                weAppQualitySystemJsApiInfoCGIStruct.f59854m = 0L;
            } else {
                weAppQualitySystemJsApiInfoCGIStruct.f59854m = 1L;
            }
            weAppQualitySystemJsApiInfoCGIStruct.k();
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.CgiWxaJsApiInfo", "quality report e = %s", e16);
        }
        boolean z17 = ((u17) this.f66557f.f66620a.f66594a).f411234e.f411238e;
        if (v17Var == null) {
            str2 = "NULL";
        } else if (v17Var.f412162d == null) {
            str2 = "NULL_API_INFO_LIST";
        } else {
            str2 = "API_INFO_LIST SIZE:" + v17Var.f412162d.size();
        }
        m2.j("MicroMsg.AppBrand.CgiWxaJsApiInfo", "onCgiBack, errType %d, errCode %d, errMsg %s, req[sync %B], resp[%s], isForPreRender[%b]", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(this.f219868t), str2, Boolean.valueOf(z17));
        if (i16 != 0 || i17 != 0 || v17Var == null || (linkedList = v17Var.f412162d) == null) {
            if (!this.f219868t || z17) {
                return;
            }
            eb.b(s0.b(R.string.pc, String.format(Locale.US, " (%d,%d)", Integer.valueOf(i16), Integer.valueOf(i17))), this.f219867s);
            return;
        }
        try {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                x17 x17Var = (x17) it.next();
                if (x17Var.f413939f == 0) {
                    w17 w17Var = x17Var.f413937d;
                    String str3 = w17Var.f413079d;
                    if (w17Var.f413080e == 2) {
                        m9 m9VarFa = h9.Fa();
                        byte[] byteArray = x17Var.f413938e.toByteArray();
                        m9VarFa.getClass();
                        if (x8.K0(str3) || x8.M0(byteArray)) {
                            m2.j("MicroMsg.LaunchWxaJsApiPluginInfoStorage", "setWxaJsApiPluginInfoData,invalid input %s", str3);
                        } else if (m9VarFa.O0(str3, byteArray)) {
                            m2.j("MicroMsg.LaunchWxaJsApiPluginInfoStorage", "setWxaJsApiPluginInfoData appId:%s ok", str3);
                        }
                        this.f219870v.put(str3, new AppRuntimeApiPermissionBundle(x17Var.f413938e));
                        m2.j("MicroMsg.AppBrand.CgiWxaJsApiInfo", "wxaJs plugin AppId:%s,jsApiControlBytes:%d,bg:%d,suspend:%d", str3, Integer.valueOf(x17Var.f413938e.f401144d.f181696a.length), Integer.valueOf(((com.tencent.mm.protobuf.g) x17Var.f413938e.f401145e.get(0)).f181696a.length), Integer.valueOf(((com.tencent.mm.protobuf.g) x17Var.f413938e.f401145e.get(1)).f181696a.length));
                    }
                }
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.AppBrand.CgiWxaJsApiInfo", e17, "IOException", new Object[0]);
        }
        if (this.f219868t) {
            return;
        }
        String str4 = this.f219863o;
        int i18 = this.f219864p;
        String str5 = this.f219869u.f59845d;
        HashMap map = this.f219870v;
        x2 x2VarJ = x2.j(str5);
        if (x2VarJ != null) {
            Object[] objArr = new Object[4];
            objArr[0] = str4;
            objArr[1] = Integer.valueOf(i18);
            objArr[2] = str5;
            objArr[3] = Integer.valueOf(map == null ? 0 : map.size());
            m2.j("MicroMsg.AppBrand.ILaunchWxaAppInfoNotify.INSTANCE[permission]", "notifyPluginPermissionInfoUpdate [update deferred process] appId[%s], type[%d], instanceId[%s], pluginMapSize:[%d]", objArr);
            if (x2VarJ.f80455n != null) {
                AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) x2VarJ.f80455n.a(0);
                if (appBrandSysConfigWC == null) {
                    m2.e("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "notifyLaunchInfoUpdate null config with appId(%s)", str4);
                } else {
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = str4;
                    objArr2[1] = Integer.valueOf(i18);
                    objArr2[2] = str5;
                    objArr2[3] = Integer.valueOf(map == null ? 0 : map.size());
                    m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[ILaunchWxaAppInfoNotify][notifPluginPermissionInfoUpdate] fillLaunchConfig to pending launchResult appId[%s] type[%d] instanceId[%s] info[%d]", objArr2);
                    appBrandSysConfigWC.B = map;
                    x2VarJ.f80455n = h65.j.d(appBrandSysConfigWC, null, x2VarJ.S);
                }
            } else {
                Object[] objArr3 = new Object[4];
                objArr3[0] = str4;
                objArr3[1] = Integer.valueOf(i18);
                objArr3[2] = str5;
                objArr3[3] = Integer.valueOf(map == null ? 0 : map.size());
                m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[ILaunchWxaAppInfoNotify][notifPluginPermissionInfoUpdate] set mMaybeUpdatedPluginPermissionMap appId[%s] type[%d] instanceId[%s] info[%d]", objArr3);
                x2VarJ.f80459p1 = map;
            }
        }
        try {
            Object[] objArr4 = new Object[4];
            objArr4[0] = str4;
            objArr4[1] = Integer.valueOf(i18);
            objArr4[2] = str5;
            objArr4[3] = Integer.valueOf(map == null ? 0 : map.size());
            m2.j("MicroMsg.AppBrand.ILaunchWxaAppInfoNotify.INSTANCE[permission]", "notifyPluginPermissionInfoUpdate [update remote] appId[%s], type[%d], instanceId[%s], pluginMapSize:[%d]", objArr4);
            ILaunchWxaAppInfoNotify$PluginIpcWrapper iLaunchWxaAppInfoNotify$PluginIpcWrapper = new ILaunchWxaAppInfoNotify$PluginIpcWrapper();
            iLaunchWxaAppInfoNotify$PluginIpcWrapper.f79560d = str4;
            iLaunchWxaAppInfoNotify$PluginIpcWrapper.f79561e = i18;
            iLaunchWxaAppInfoNotify$PluginIpcWrapper.f79562f = map;
            hc1.j.a(str4, iLaunchWxaAppInfoNotify$PluginIpcWrapper);
        } catch (Throwable th6) {
            Object[] objArr5 = new Object[4];
            objArr5[0] = str4;
            objArr5[1] = Integer.valueOf(i18);
            objArr5[2] = str5;
            objArr5[3] = Integer.valueOf(map != null ? map.size() : 0);
            m2.n("MicroMsg.AppBrand.ILaunchWxaAppInfoNotify.INSTANCE[permission]", th6, "notifyPluginPermissionInfoUpdate [update remote] appId[%s], type[%d], instanceId[%s], pluginMapSize:[%d]", objArr5);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d, com.tencent.mm.modelbase.i
    public final synchronized ma5.g j() {
        boolean z16 = x8.f182599a;
        this.f219869u.f59852k = System.currentTimeMillis();
        return super.j();
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public com.tencent.mm.modelbase.f q() {
        this.f219868t = true;
        return o3.a(this);
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public String w() {
        return this.f219863o;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.d
    public u20 z() {
        return this.f219865q.f411234e;
    }
}
