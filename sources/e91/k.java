package e91;

import android.os.Build;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.e7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.launching.ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper;
import com.tencent.mm.plugin.appbrand.launching.j9;
import com.tencent.mm.plugin.appbrand.launching.jb;
import com.tencent.mm.plugin.appbrand.launching.k9;
import com.tencent.mm.plugin.appbrand.launching.x2;
import com.tencent.mm.plugin.appbrand.permission.appidABTest.AppRuntimeAppidABTestPermissionBundle;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import vn.w0;
import wq4.lx2;
import wq4.rz6;
import wq4.sz6;
import wq4.tz6;
import wq4.uz6;

/* loaded from: classes8.dex */
public class k extends com.tencent.mm.modelbase.i {

    /* renamed from: m, reason: collision with root package name */
    public final String f219857m;

    /* renamed from: n, reason: collision with root package name */
    public final int f219858n;

    /* renamed from: o, reason: collision with root package name */
    public final QualitySession f219859o;

    /* renamed from: p, reason: collision with root package name */
    public volatile boolean f219860p = false;

    /* renamed from: q, reason: collision with root package name */
    public volatile HashMap f219861q = new HashMap();

    public k(String str, int i16, List list, boolean z16, QualitySession qualitySession, jb jbVar) {
        this.f219857m = str;
        this.f219858n = i16;
        this.f219859o = qualitySession;
        String str2 = z.f182616a;
        sz6 sz6Var = new sz6();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            rz6 rz6Var = new rz6();
            rz6Var.f409462d = oVar.f219871a;
            rz6Var.f409463e = oVar.f219872b;
            rz6Var.f409464f = oVar.f219873c;
            sz6Var.f410342d.add(rz6Var);
        }
        sz6Var.f410343e = w0.m();
        sz6Var.f410344f = Build.BRAND;
        sz6Var.f410345g = Build.MANUFACTURER;
        String str3 = Build.VERSION.RELEASE;
        sz6Var.f410346h = str3;
        sz6Var.f410349n = str3;
        sz6Var.f410350o = Build.VERSION.INCREMENTAL;
        sz6Var.f410351p = Build.DISPLAY;
        ICommLibReader iCommLibReaderA = e7.a();
        if (iCommLibReaderA != null) {
            sz6Var.f410347i = iCommLibReaderA.Z0();
            sz6Var.f410348m = iCommLibReaderA.i();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5124;
        lVar.f66576c = "/cgi-bin/mmgame-bin/getwxagameabtestinfo";
        lVar.f66574a = sz6Var;
        lVar.f66575b = new tz6();
        k(lVar.a());
        Object[] objArr = new Object[5];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        StringBuilder sb6 = new StringBuilder("[");
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            o oVar2 = (o) it5.next();
            sb6.append("{appId:");
            sb6.append(oVar2.f219871a);
            sb6.append(", appType:");
            sb6.append(oVar2.f219872b);
            sb6.append(", versionType:");
            sb6.append(oVar2.f219873c);
            sb6.append("}");
        }
        sb6.append("]");
        objArr[2] = sb6.toString();
        objArr[3] = Boolean.valueOf(z16);
        objArr[4] = this.f219859o.f83042d;
        m2.j("MicroMsg.AppBrand.CgiWxaAppidABTestInfo", "<init> appId:%s, versionType:%d, appIdList:%s, sync:%b, instanceId:%s", objArr);
    }

    public static String p(String str, int i16, int i17) {
        return str + (i16 == 1 ? "_weApp" : i16 == 2 ? "_plugin" : "") + i17;
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        String str2;
        LinkedList linkedList;
        rz6 rz6Var;
        tz6 tz6Var = (tz6) fVar;
        if (tz6Var == null) {
            str2 = "NULL";
        } else if (tz6Var.f411197d == null) {
            str2 = "NULL_API_INFO_LIST";
        } else {
            str2 = "API_INFO_LIST SIZE:" + tz6Var.f411197d.size();
        }
        m2.j("MicroMsg.AppBrand.CgiWxaAppidABTestInfo", "zbql:onCgiBack, errType %d, errCode %d, errMsg %s, req[sync %B], resp[%s]", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(this.f219860p), str2);
        if (i16 != 0 || i17 != 0 || tz6Var == null || (linkedList = tz6Var.f411197d) == null) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (true) {
            byte[] byteArray = null;
            if (!it.hasNext()) {
                break;
            }
            uz6 uz6Var = (uz6) it.next();
            if (!((uz6Var == null || (rz6Var = uz6Var.f412120d) == null || rz6Var.f409462d == null || uz6Var.f412121e == null) ? false : true)) {
                m2.j("MicroMsg.AppBrand.CgiWxaAppidABTestInfo", "zbql: error! response is invalid", null);
                break;
            }
            String str3 = uz6Var.f412120d.f409462d;
            lx2 lx2Var = uz6Var.f412122f;
            if (lx2Var != null) {
                try {
                    byteArray = lx2Var.toByteArray();
                } catch (IOException e16) {
                    m2.e("MicroMsg.AppBrand.CgiWxaAppidABTestInfo", "getGameRewardDataByteArray error: ", e16);
                }
            }
            k9 k9Var = (k9) h9.Ma(k9.class);
            rz6 rz6Var2 = uz6Var.f412120d;
            int i18 = rz6Var2.f409463e;
            int i19 = rz6Var2.f409464f;
            byte[] bArrG = uz6Var.f412121e.g();
            k9Var.getClass();
            if (x8.K0(str3) || x8.M0(bArrG)) {
                m2.j("MicroMsg.LaunchWxaAppidABTestInfoStorage", "setWxaAppidABTestInfo,invalid input %s", str3);
            } else {
                m2.j("MicroMsg.LaunchWxaAppidABTestInfoStorage", "insertOrUpdate, appId:%s , appType :%d, versionType :%d", str3, Integer.valueOf(i18), Integer.valueOf(i19));
                j9 j9Var = new j9();
                j9Var.field_appId = str3;
                j9Var.field_appType = i18;
                j9Var.field_versionType = i19;
                j9Var.field_permissionBytes = bArrG;
                boolean z16 = k9Var.get(j9Var, new String[0]);
                j9Var.field_permissionBytes = bArrG;
                j9Var.field_gameRewardsData = byteArray;
                if (z16 ? k9Var.update(j9Var, new String[0]) : k9Var.insert(j9Var)) {
                    m2.j("MicroMsg.LaunchWxaAppidABTestInfoStorage", "setWxaAppidABTestInfo appId:%s ok", str3);
                }
            }
            HashMap map = this.f219861q;
            rz6 rz6Var3 = uz6Var.f412120d;
            map.put(p(str3, rz6Var3.f409463e, rz6Var3.f409464f), new AppRuntimeAppidABTestPermissionBundle(uz6Var.f412121e.g(), byteArray));
            m2.j("MicroMsg.AppBrand.CgiWxaAppidABTestInfo", "zbql:wxaAppidABTest AppId:%s, size:%d", str3, Integer.valueOf(uz6Var.f412121e.g().length));
        }
        if (this.f219860p) {
            return;
        }
        String str4 = this.f219857m;
        int i26 = this.f219858n;
        String str5 = this.f219859o.f83042d;
        HashMap map2 = this.f219861q;
        x2 x2VarJ = x2.j(str5);
        if (x2VarJ != null) {
            Object[] objArr = new Object[4];
            objArr[0] = str4;
            objArr[1] = Integer.valueOf(i26);
            objArr[2] = str5;
            objArr[3] = Integer.valueOf(map2 == null ? 0 : map2.size());
            m2.j("MicroMsg.AppBrand.ILaunchWxaAppInfoNotify.INSTANCE[permission]", "notifyAppidABTestPermissionInfoUpdate [update deferred process] appId[%s], type[%d], instanceId[%s], appidABTestMapSize:[%d]", objArr);
            if (x2VarJ.f80455n != null) {
                AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) x2VarJ.f80455n.a(0);
                if (appBrandSysConfigWC == null) {
                    m2.e("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "notifyAppidABTestPermissionInfoUpdate null config with appId(%s)", str4);
                } else {
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = str4;
                    objArr2[1] = Integer.valueOf(i26);
                    objArr2[2] = str5;
                    objArr2[3] = Integer.valueOf(map2 == null ? 0 : map2.size());
                    m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[ILaunchWxaAppInfoNotify][notifyAppidABTestPermissionInfoUpdate] fillLaunchConfig to pending launchResult appId[%s] type[%d] instanceId[%s] info[%d]", objArr2);
                    appBrandSysConfigWC.C = map2;
                    x2VarJ.f80455n = h65.j.d(appBrandSysConfigWC, null, x2VarJ.S);
                }
            } else {
                Object[] objArr3 = new Object[4];
                objArr3[0] = str4;
                objArr3[1] = Integer.valueOf(i26);
                objArr3[2] = str5;
                objArr3[3] = Integer.valueOf(map2 == null ? 0 : map2.size());
                m2.j("MicroMsg.AppBrand.AppLaunchPrepareProcess[applaunch]", "[ILaunchWxaAppInfoNotify][notifyAppidABTestPermissionInfoUpdate] set mMaybeUpdatedAppidABTestPermissionMap appId[%s] type[%d] instanceId[%s] info[%d]", objArr3);
                x2VarJ.f80461q1 = map2;
            }
        }
        try {
            Object[] objArr4 = new Object[4];
            objArr4[0] = str4;
            objArr4[1] = Integer.valueOf(i26);
            objArr4[2] = str5;
            objArr4[3] = Integer.valueOf(map2 == null ? 0 : map2.size());
            m2.j("MicroMsg.AppBrand.ILaunchWxaAppInfoNotify.INSTANCE[permission]", "notifyAppidABTestPermissionInfoUpdate [update remote] appId[%s], type[%d], instanceId[%s], appidABTestMapSize:[%d]", objArr4);
            ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper iLaunchWxaAppInfoNotify$AppidABTestIpcWrapper = new ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper();
            iLaunchWxaAppInfoNotify$AppidABTestIpcWrapper.f79554d = str4;
            iLaunchWxaAppInfoNotify$AppidABTestIpcWrapper.f79555e = i26;
            iLaunchWxaAppInfoNotify$AppidABTestIpcWrapper.f79556f = map2;
            hc1.j.a(str4, iLaunchWxaAppInfoNotify$AppidABTestIpcWrapper);
        } catch (Throwable th6) {
            Object[] objArr5 = new Object[4];
            objArr5[0] = str4;
            objArr5[1] = Integer.valueOf(i26);
            objArr5[2] = str5;
            objArr5[3] = Integer.valueOf(map2 != null ? map2.size() : 0);
            m2.n("MicroMsg.AppBrand.ILaunchWxaAppInfoNotify.INSTANCE[permission]", th6, "notifyAppidABTestPermissionInfoUpdate [update remote] appId[%s], type[%d], instanceId[%s], appidABTestMapSize:[%d]", objArr5);
        }
    }
}
