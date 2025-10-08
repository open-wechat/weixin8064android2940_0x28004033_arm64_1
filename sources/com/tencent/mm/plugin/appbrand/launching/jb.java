package com.tencent.mm.plugin.appbrand.launching;

import android.util.Pair;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaPluginCodeInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaWidgetInfo;
import com.tencent.mm.plugin.appbrand.permission.appidABTest.AppRuntimeAppidABTestPermissionBundle;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class jb extends db {

    /* renamed from: h */
    public final WxaAttributes$WxaVersionInfo f79837h;

    /* renamed from: i */
    public final String f79838i;

    /* renamed from: m */
    public final int f79839m;

    /* renamed from: n */
    public final int f79840n;

    /* renamed from: o */
    public final QualitySession f79841o;

    /* renamed from: p */
    public List f79842p = new LinkedList();

    public jb(String str, int i16, int i17, String str2, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, QualitySession qualitySession) {
        this.f79838i = str;
        this.f79839m = i16;
        this.f79840n = com.tencent.mm.plugin.appbrand.appcache.g0.b(i16) ? i17 : 0;
        this.f79837h = wxaAttributes$WxaVersionInfo;
        this.f79841o = qualitySession;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo", "<init> hash:%d, appId:%s,versionType:%d", Integer.valueOf(hashCode()), str, Integer.valueOf(i16));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        HashMap map = new HashMap();
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = this.f79837h;
        LinkedList linkedList = new LinkedList();
        e91.o oVar = new e91.o();
        oVar.f219871a = this.f79838i;
        oVar.f219872b = 1;
        oVar.f219873c = this.f79839m;
        linkedList.add(oVar);
        List list = wxaAttributes$WxaVersionInfo.f73036t;
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<WxaAttributes$WxaPluginCodeInfo> list2 = ((WxaAttributes$WxaWidgetInfo) it.next()).f73055f;
                if (list2 != null && list2.size() > 0) {
                    for (WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo : list2) {
                        e91.o oVar2 = new e91.o();
                        oVar2.f219871a = wxaAttributes$WxaPluginCodeInfo.f73012d;
                        oVar2.f219872b = 2;
                        oVar2.f219873c = !com.tencent.mm.sdk.platformtools.x8.K0(wxaAttributes$WxaPluginCodeInfo.f73019n) ? 1 : 0;
                        if (!linkedList.contains(oVar2)) {
                            linkedList.add(oVar2);
                        }
                    }
                }
            }
        }
        this.f79842p = linkedList;
        if (linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo", "call() todoChecAppidInfoList null, return, hash:%d", Integer.valueOf(hashCode()));
            return null;
        }
        k91.d.a(150, this.f79838i, this.f79839m, this.f79840n);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo", "call() todoChecAppidInfoList size:%d", Integer.valueOf(((LinkedList) this.f79842p).size()));
        e9 e9VarCa = com.tencent.mm.plugin.appbrand.app.h9.Ca();
        k9 k9Var = (k9) com.tencent.mm.plugin.appbrand.app.h9.Ma(k9.class);
        int i16 = this.f79840n;
        int i17 = this.f79839m;
        String str = this.f79838i;
        boolean z16 = false;
        if (e9VarCa == null || k9Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo", "needSyncCheckAppidPermission storage null!", null);
            k91.d.a(151, str, i17, i16);
        } else {
            List list3 = this.f79842p;
            if (list3 == null || ((LinkedList) list3).size() <= 0) {
                k91.d.a(162, str, i17, i16);
            } else {
                for (e91.o oVar3 : this.f79842p) {
                    String str2 = oVar3.f219871a;
                    int i18 = oVar3.f219872b;
                    int i19 = oVar3.f219873c;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchWxaAppidABTestInfoStorage", "get, appId:%s , appType :%d, versionType: %d", str2, Integer.valueOf(i18), Integer.valueOf(i19));
                    j9 j9Var = new j9();
                    j9Var.field_appId = str2;
                    j9Var.field_appType = i18;
                    j9Var.field_versionType = i19;
                    if (!k9Var.get(j9Var, new String[0])) {
                        j9Var = null;
                    }
                    if (j9Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo", "needSyncCheckAppidPermission appidABTestInfoStorage not include appId:%s ,appType:%d!", str2, Integer.valueOf(i18));
                        z16 = true;
                        break;
                    }
                    map.put(e91.k.p(str2, i18, i19), new AppRuntimeAppidABTestPermissionBundle(j9Var.field_permissionBytes, j9Var.field_gameRewardsData));
                }
                k91.d.a(162, str, i17, i16);
            }
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo", "zbql:CgiWxaAppidABTestInfo async", null);
            f65.d.f226143b.a(new e91.j(new e91.k(this.f79838i, this.f79839m, this.f79842p, false, this.f79841o, this)));
            return Pair.create(map, Boolean.FALSE);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo", "zbql:CgiWxaAppidABTestInfo sync", null);
        x2 x2Var = ((c3) this).f79653q;
        if (x2Var.f80451h != null) {
            com.tencent.mm.ipcinvoker.r rVar = ((j1) x2Var.f80451h).f79813d;
            if (rVar != null) {
                AppBrandPrepareTask$PrepareResult appBrandPrepareTask$PrepareResult = new AppBrandPrepareTask$PrepareResult();
                appBrandPrepareTask$PrepareResult.f79512d = o1.EVENT_ON_SYNC_APPID_ABTEST_INFO_START;
                rVar.a(appBrandPrepareTask$PrepareResult);
            }
        } else {
            x2Var.f80465s1 = true;
        }
        e91.k kVar = new e91.k(this.f79838i, this.f79839m, this.f79842p, true, this.f79841o, this);
        kVar.f219860p = true;
        com.tencent.mm.modelbase.f fVarA = com.tencent.mm.modelbase.o3.a(kVar);
        if (!ha1.a.b(fVarA) || kVar.f219861q == null) {
            k91.d.a(152, this.f79838i, this.f79839m, this.f79840n);
            if (fVarA == null || fVarA.f66520a != 4) {
                k91.d.a(154, this.f79838i, this.f79839m, this.f79840n);
            } else {
                k91.d.a(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS, this.f79838i, this.f79839m, this.f79840n);
            }
        } else {
            k91.d.a(161, this.f79838i, this.f79839m, this.f79840n);
        }
        return Pair.create(kVar.f219861q, Boolean.TRUE);
    }

    @Override // com.tencent.mm.plugin.appbrand.launching.db
    public String f() {
        return "MicroMsg.AppBrand.PrepareStepCheckAppidABTestPermissionInfo";
    }
}
