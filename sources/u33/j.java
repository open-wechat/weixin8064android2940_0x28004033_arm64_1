package u33;

import android.os.Bundle;
import android.util.Base64;
import b43.b0;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.plugin.magicbrush.g6;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$MagicPkgScene;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wxmm.v2helper;
import gj1.s;
import hj1.m;
import hj1.q;
import j23.g0;
import j23.k0;
import j23.p;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import kotlin.jvm.internal.o;
import l23.x;
import l23.z;
import rd5.t0;
import rg0.j1;

/* loaded from: classes8.dex */
public class j {

    /* renamed from: a */
    public static j f369577a = null;

    /* renamed from: b */
    public static String f369578b = "magic";

    public static j f() {
        if (f369577a == null) {
            synchronized (j.class) {
                f369577a = new j();
                j();
            }
        }
        return f369577a;
    }

    public static void j() {
        p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgVersionSyncSTORAGE", null);
        if (pVarAa == null) {
            m2.j("MicroMsg.MagicPkgLogic", "init version fail,storage is nil", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        Set set = k0.f276226a;
        for (String str : k0.f276233h) {
            Object[] objArrB = ((z33.e) pVarAa).b(str);
            String str2 = ((z) objArrB[0]) == x.f295367a ? (String) objArrB[1] : null;
            if (str2 != null) {
                sb6.append(str);
                sb6.append(str2);
                sb6.append("-");
            }
        }
        if (sb6.length() > 0) {
            sb6.deleteCharAt(sb6.length() - 1);
            m2.j("MicroMsg.MagicPkgLogic", "initMagicPkgVersion:%s", sb6.toString());
            f369578b = sb6.toString();
        }
        m2.j("MicroMsg.MagicPkgLogic", "init version fail,no vaild data", null);
    }

    public boolean a(String str, String str2, boolean z16, g0 g0Var) {
        m2.j("MicroMsg.MagicPkgLogic", "checkHighLevelMagicPkg pkgId:%s,baseId:%s", str, str2);
        if (x8.K0(str)) {
            m2.j("MicroMsg.MagicPkgLogic", "checkHighLevelMagicPkg invaild pkgid", null);
            return false;
        }
        e(str.toLowerCase(), str2, z16, g0Var, true);
        return true;
    }

    public boolean b(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.MagicPkgLogic", "check high level pkg interval pkgid is nil", null);
            return false;
        }
        p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", null);
        if (pVarAa != null) {
            String str2 = "MagicHighLevelPkgIntervalTime" + str;
            z33.e eVar = (z33.e) pVarAa;
            Object[] objArrB = eVar.b(str2);
            z zVar = (z) objArrB[0];
            long jCurrentTimeMillis = System.currentTimeMillis();
            z zVar2 = x.f295367a;
            String str3 = zVar == zVar2 ? (String) objArrB[1] : null;
            long jE1 = str3 == null ? 0L : x8.E1(str3);
            if (zVar != zVar2 || jE1 == 0) {
                z zVarG = eVar.g(str2, String.valueOf(jCurrentTimeMillis), "String");
                m2.j("MicroMsg.MagicPkgLogic", ":%s try to update high level pkg currentTime %s lastUpdate %s,update interval time,errNo:%d,errMsg:%s", str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jE1), Integer.valueOf(zVarG.f295377a), zVarG.f295378b);
                return true;
            }
            long j16 = jCurrentTimeMillis - jE1;
            if (j16 >= 30000 || j16 < 0) {
                z zVarG2 = eVar.g(str2, String.valueOf(jCurrentTimeMillis), "String");
                m2.j("MicroMsg.MagicPkgLogic", ":%s try to update update high level pkg currentTime %s duration %s,update interval time,errNo:%d,errMsg:%s", str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Integer.valueOf(zVarG2.f295377a), zVarG2.f295378b);
                return true;
            }
            m2.j("MicroMsg.MagicPkgLogic", "It's not time to update update high level pkg:%s. please wait %d second", str, Long.valueOf((30000 - j16) / 1000));
        } else {
            m2.e("MicroMsg.MagicPkgLogic", "check interval high level pkg:%s,get storage fail,storage is nil", str);
        }
        return false;
    }

    public boolean c(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.MagicPkgLogic", "check interval pkgid is nil", null);
            return false;
        }
        p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", null);
        if (pVarAa != null) {
            String str2 = "MagicPkgIntervalTime" + str;
            z33.e eVar = (z33.e) pVarAa;
            Object[] objArrB = eVar.b(str2);
            z zVar = (z) objArrB[0];
            long jCurrentTimeMillis = System.currentTimeMillis();
            z zVar2 = x.f295367a;
            String str3 = zVar == zVar2 ? (String) objArrB[1] : null;
            long jE1 = str3 == null ? 0L : x8.E1(str3);
            if (zVar != zVar2 || jE1 == 0) {
                int iNextInt = new Random().nextInt(v2helper.VOIP_ENC_HEIGHT_LV1);
                long j16 = (jCurrentTimeMillis - 21600000) + (iNextInt * 60000);
                z zVarG = eVar.g(str2, String.valueOf(j16), "String");
                m2.j("MicroMsg.MagicPkgLogic", ":%s try to update after %d minute currentTime %s lastUpdate %s,update interval time,errNo:%d,errMsg:%s", str, Integer.valueOf(iNextInt), Long.valueOf(j16), Long.valueOf(jE1), Integer.valueOf(zVarG.f295377a), zVarG.f295378b);
            } else {
                long j17 = jCurrentTimeMillis - jE1;
                if (j17 >= 21600000 || j17 < 0) {
                    int i16 = Calendar.getInstance().get(11);
                    m2.j("MicroMsg.MagicPkgLogic", "try to update pkg :%s,hour %d", str, Integer.valueOf(i16));
                    if (i16 != 7 && i16 != 8) {
                        return true;
                    }
                    int iNextInt2 = new Random().nextInt(120);
                    long j18 = (jCurrentTimeMillis - 21600000) + (iNextInt2 * 60000);
                    z zVarG2 = eVar.g(str2, String.valueOf(j18), "String");
                    m2.j("MicroMsg.MagicPkgLogic", ":%s try to update random after %d minute currentTime %s lastUpdate %s,update interval time,errNo:%d,errMsg:%s", str, Integer.valueOf(iNextInt2), Long.valueOf(j18), Long.valueOf(jE1), Integer.valueOf(zVarG2.f295377a), zVarG2.f295378b);
                } else {
                    m2.j("MicroMsg.MagicPkgLogic", "It's not time to update magic pkg:%s. please wait %d minute", str, Long.valueOf((21600000 - j17) / 60000));
                }
            }
        } else {
            m2.e("MicroMsg.MagicPkgLogic", "check interval pkg:%s,get storage fail,storage is nil", str);
        }
        return false;
    }

    public boolean d(String str, String str2, boolean z16, g0 g0Var) {
        m2.j("MicroMsg.MagicPkgLogic", "checkMagicPkg pkgId:%s,baseId:%s", str, str2);
        if (x8.K0(str)) {
            m2.j("MicroMsg.MagicPkgLogic", "checkMagicPkg invaild pkgid", null);
            return false;
        }
        e(str.toLowerCase(), str2, z16, g0Var, false);
        return true;
    }

    public final void e(String str, String str2, boolean z16, g0 g0Var, boolean z17) {
        String str3;
        String str4;
        WxaMagicPkgInfo wxaMagicPkgInfoG = g(str);
        if (wxaMagicPkgInfoG == null) {
            n(str, null, 0, IMagicBrushMonitor$MagicPkgScene.Check, 0, 0, z17);
            str4 = "default";
        } else {
            if (str2.isEmpty()) {
                str3 = x8.K0(wxaMagicPkgInfoG.f139152n) ? "default" : wxaMagicPkgInfoG.f139152n;
            } else {
                str3 = str2;
            }
            n(str, wxaMagicPkgInfoG, 1, IMagicBrushMonitor$MagicPkgScene.Check, 0, 0, z17);
            str4 = str3;
        }
        m2.j("MicroMsg.MagicPkgLogic", "realBaseId is %s", str4);
        hj1.l lVar = (hj1.l) n0.c(hj1.l.class);
        k kVar = new k(this, str, wxaMagicPkgInfoG, z17, g0Var);
        ((gj1.d) lVar).getClass();
        s sVar = (s) ((m) n0.c(m.class));
        sVar.requireAccountInitialized();
        sVar.f247311d.getClass();
        j1.d().g(new iy2.c(str, str4, "", z16, kVar));
    }

    public WxaMagicPkgInfo g(String str) {
        Bundle bundleA;
        try {
            bundleA = z33.h.a("getMagicPkgInfo", str, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.MagicPkgLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            m2.j("MicroMsg.MagicPkgLogic", "null == bundle, appId:" + str, null);
            return null;
        }
        bundleA.setClassLoader(WxaMagicPkgInfo.class.getClassLoader());
        WxaMagicPkgInfo wxaMagicPkgInfo = (WxaMagicPkgInfo) bundleA.getParcelable("MagicPkg");
        if (!l.e(wxaMagicPkgInfo)) {
            l(wxaMagicPkgInfo);
            m(wxaMagicPkgInfo);
            m2.j("MicroMsg.MagicPkgLogic", "pkg:%s,patchId:%s,file not exist", wxaMagicPkgInfo.f139145d, wxaMagicPkgInfo.f139152n);
            return null;
        }
        if (h(str) == null && !p(wxaMagicPkgInfo)) {
            l(wxaMagicPkgInfo);
            m(wxaMagicPkgInfo);
            m2.j("MicroMsg.MagicPkgLogic", "pkg:%s,patchId:%s,save to storage fail", wxaMagicPkgInfo.f139145d, wxaMagicPkgInfo.f139152n);
            return null;
        }
        if (x8.K0(wxaMagicPkgInfo.f139154p)) {
            if (x8.K0(wxaMagicPkgInfo.f139150i)) {
                wxaMagicPkgInfo.f139154p = b0.f11859a.a(wxaMagicPkgInfo.f139149h);
            } else {
                wxaMagicPkgInfo.f139154p = wxaMagicPkgInfo.f139148g;
            }
        }
        m2.j("MicroMsg.MagicPkgLogic", "getMagicPkgInfo pkg:%s,md5:%s,version:%s", wxaMagicPkgInfo.f139145d, wxaMagicPkgInfo.f139147f, wxaMagicPkgInfo.f139153o);
        return wxaMagicPkgInfo;
    }

    public WxaMagicPkgInfo h(String str) {
        p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", null);
        if (pVarAa != null) {
            Object[] objArrB = ((z33.e) pVarAa).b(str);
            z zVar = (z) objArrB[0];
            String str2 = zVar == x.f295367a ? (String) objArrB[1] : null;
            if (str2 != null) {
                WxaMagicPkgInfo wxaMagicPkgInfo = new WxaMagicPkgInfo();
                wxaMagicPkgInfo.f139145d = str;
                try {
                    String[] strArrSplit = str2.split(",");
                    HashMap map = new HashMap();
                    for (String str3 : strArrSplit) {
                        String[] strArrSplit2 = str3.split(":");
                        map.put(strArrSplit2[0], strArrSplit2[1]);
                    }
                    wxaMagicPkgInfo.f139146e = (String) map.get("url");
                    wxaMagicPkgInfo.f139147f = (String) map.get("md5");
                    wxaMagicPkgInfo.f139148g = (String) map.get("pkgpath");
                    wxaMagicPkgInfo.f139149h = (String) map.get("unzippath");
                    wxaMagicPkgInfo.f139150i = (String) map.get("originalName");
                    wxaMagicPkgInfo.f139151m = x8.O((String) map.get("pkgtype"), 3);
                    wxaMagicPkgInfo.f139152n = (String) map.get("patchId");
                    wxaMagicPkgInfo.f139153o = (String) map.get(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                    wxaMagicPkgInfo.f139154p = (String) map.get("wxapath");
                    if (!l.e(wxaMagicPkgInfo)) {
                        m(wxaMagicPkgInfo);
                        m2.j("MicroMsg.MagicPkgLogic", "pkg:%s,patchId:%s,file not exist", wxaMagicPkgInfo.f139145d, wxaMagicPkgInfo.f139152n);
                        return null;
                    }
                    if (x8.K0(wxaMagicPkgInfo.f139154p)) {
                        if (x8.K0(wxaMagicPkgInfo.f139150i)) {
                            wxaMagicPkgInfo.f139154p = b0.f11859a.a(wxaMagicPkgInfo.f139149h);
                        } else {
                            wxaMagicPkgInfo.f139154p = wxaMagicPkgInfo.f139148g;
                        }
                    }
                    m2.j("MicroMsg.MagicPkgLogic", "getMagicPkgInfoMulti pkg:%s,md5:%s,version:%s", wxaMagicPkgInfo.f139145d, wxaMagicPkgInfo.f139147f, wxaMagicPkgInfo.f139153o);
                    return wxaMagicPkgInfo;
                } catch (ArrayIndexOutOfBoundsException e16) {
                    m(wxaMagicPkgInfo);
                    m2.n("MicroMsg.MagicPkgLogic", e16, "pkg:%s,get info exception", str);
                    return null;
                }
            }
            m2.j("MicroMsg.MagicPkgLogic", "pkg:%s,file not in storage,errNo:%d,errMsg:%s", str, Integer.valueOf(zVar.f295377a), zVar.f295378b);
        } else {
            m2.e("MicroMsg.MagicPkgLogic", "pkg:%s,get storage fail,storage is nil", str);
        }
        return null;
    }

    public List i() {
        Bundle bundleA;
        try {
            bundleA = z33.h.a("getMagicPkgList", null, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.MagicPkgLogic", e16, "", new Object[0]);
            bundleA = null;
        }
        if (bundleA == null) {
            m2.j("MicroMsg.MagicPkgLogic", "getMagicPkgList bundle is null.", null);
            return null;
        }
        bundleA.setClassLoader(WxaMagicPkgInfo.class.getClassLoader());
        if (bundleA.containsKey("MagicPkgList")) {
            return bundleA.getParcelableArrayList("MagicPkgList");
        }
        return null;
    }

    public void k(String str, String str2, String str3, String str4) {
        m2.j("MicroMsg.MagicPkgLogic", "processMagicBootsCmd pkgId:%s,op:%s,url:%s", str, str4, str2);
        if (x8.K0(str) || x8.K0(str2) || x8.K0(str3) || x8.K0(str4)) {
            m2.e("MicroMsg.MagicPkgLogic", "processMagicBootsCmd invaild argc", null);
            return;
        }
        String[] strArrSplit = str4.split("#", 6);
        if (strArrSplit.length != 6 || x8.K0(strArrSplit[0]) || x8.K0(strArrSplit[1]) || x8.K0(strArrSplit[2]) || x8.K0(strArrSplit[3]) || x8.K0(strArrSplit[4]) || x8.K0(strArrSplit[5])) {
            m2.e("MicroMsg.MagicPkgLogic", "processMagicBootsCmd invaild op", null);
            return;
        }
        String lowerCase = str.toLowerCase();
        String str5 = strArrSplit[0];
        String str6 = strArrSplit[1];
        String str7 = strArrSplit[2];
        String str8 = strArrSplit[3];
        String str9 = strArrSplit[4];
        String str10 = strArrSplit[5];
        WxaMagicPkgInfo wxaMagicPkgInfoG = g(lowerCase);
        if (x8.K0(str6) || wxaMagicPkgInfoG == null || x8.K0(wxaMagicPkgInfoG.f139153o) || !str6.equalsIgnoreCase(wxaMagicPkgInfoG.f139153o)) {
            m2.j("MicroMsg.MagicPkgLogic", "processMagicBootsCmd version not match", null);
            return;
        }
        q qVar = new q();
        qVar.f262092e = str3;
        qVar.f262091d = new String(Base64.decode(str2, 0));
        qVar.f262090c = Integer.valueOf(x8.O(str8, 3));
        qVar.f262093f = str9;
        qVar.f262097j = str;
        qVar.f262098k = str9;
        qVar.f262099l = str7;
        qVar.f262100m = str10;
        i.INSTANCE.a(qVar, wxaMagicPkgInfoG, lowerCase, null);
    }

    public void l(WxaMagicPkgInfo wxaMagicPkgInfo) {
        if (wxaMagicPkgInfo == null) {
            m2.e("MicroMsg.MagicPkgLogic", "remove db fail,info is nil", null);
            return;
        }
        w6.f(wxaMagicPkgInfo.f139149h);
        w6.h(wxaMagicPkgInfo.f139148g);
        w6.h(wxaMagicPkgInfo.f139154p);
        try {
            z33.h.a("removeMagicPkgInfo", wxaMagicPkgInfo.f139145d, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.MagicPkgLogic", e16, "", new Object[0]);
        }
        m(wxaMagicPkgInfo);
    }

    public void m(WxaMagicPkgInfo wxaMagicPkgInfo) {
        if (wxaMagicPkgInfo == null) {
            m2.e("MicroMsg.MagicPkgLogic", "remove storage fail,info is nil", null);
            return;
        }
        w6.f(wxaMagicPkgInfo.f139149h);
        w6.h(wxaMagicPkgInfo.f139148g);
        w6.h(wxaMagicPkgInfo.f139154p);
        p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", null);
        if (pVarAa == null) {
            m2.e("MicroMsg.MagicPkgLogic", "pkg:%s,remove storage fail,storage is nil", wxaMagicPkgInfo.f139145d);
            return;
        }
        z zVarF = ((z33.e) pVarAa).f(wxaMagicPkgInfo.f139145d);
        if (zVarF != x.f295367a) {
            m2.j("MicroMsg.MagicPkgLogic", "remove storage fail,errNo:%d,errMsg:%s", Integer.valueOf(zVarF.f295377a), zVarF.f295378b);
        }
    }

    public final void n(String str, WxaMagicPkgInfo wxaMagicPkgInfo, int i16, IMagicBrushMonitor$MagicPkgScene scene, int i17, int i18, boolean z16) {
        int i19 = i17;
        if (z16) {
            if (i19 == 0) {
                i19 = 3;
            } else if (i19 == 1) {
                i19 = 4;
            } else if (i19 == 2) {
                i19 = 5;
            }
        }
        int i26 = i19;
        o.g(scene, "scene");
        ((y33.i) n0.c(y33.i.class)).pf(str, wxaMagicPkgInfo != null ? wxaMagicPkgInfo.f139152n : null, wxaMagicPkgInfo != null ? wxaMagicPkgInfo.f139153o : null, wxaMagicPkgInfo != null ? wxaMagicPkgInfo.f139147f : null, i16, scene, i26, i18);
    }

    public void o(final WxaMagicPkgInfo wxaMagicPkgInfo) {
        if (wxaMagicPkgInfo == null) {
            m2.e("MicroMsg.MagicPkgLogic", "app is empty.", null);
            return;
        }
        if (x8.K0(wxaMagicPkgInfo.f139148g)) {
            m2.e("MicroMsg.MagicPkgLogic", "app path is empty.", null);
            return;
        }
        z7 z7VarA = z7.a(wxaMagicPkgInfo.f139148g);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.e("MicroMsg.MagicPkgLogic", "app file isn't exist.", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("MagicPkg", wxaMagicPkgInfo);
        try {
            z33.h.a("insertMagicPkgInfo", wxaMagicPkgInfo.f139145d, bundle);
        } catch (Exception e16) {
            m2.n("MicroMsg.MagicPkgLogic", e16, "", new Object[0]);
        }
        p(wxaMagicPkgInfo);
        p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgVersionSyncSTORAGE", null);
        if (pVarAa != null) {
            z33.e eVar = (z33.e) pVarAa;
            z zVarG = eVar.g(wxaMagicPkgInfo.f139145d, wxaMagicPkgInfo.f139153o, "String");
            z zVar = x.f295367a;
            if (zVarG != zVar) {
                m2.j("MicroMsg.MagicPkgLogic", "pkg:%s,update pkg version fail,errNo:%d,errMsg:%s", wxaMagicPkgInfo.f139145d, Integer.valueOf(zVarG.f295377a), zVarG.f295378b);
            } else {
                StringBuilder sb6 = new StringBuilder();
                for (String str2 : k0.f276233h) {
                    Object[] objArrB = eVar.b(str2.toLowerCase());
                    String str3 = ((z) objArrB[0]) == zVar ? (String) objArrB[1] : null;
                    if (str3 != null) {
                        sb6.append(str2.toLowerCase());
                        sb6.append(str3);
                        sb6.append("-");
                    }
                }
                if (sb6.length() > 0) {
                    sb6.deleteCharAt(sb6.length() - 1);
                    m2.j("MicroMsg.MagicPkgLogic", "updateMagicPkgVersionStorage magicVersion:%s", sb6.toString());
                    f369578b = sb6.toString();
                } else {
                    m2.j("MicroMsg.MagicPkgLogic", "update pkg version fail,no vaild data", null);
                }
            }
        } else {
            m2.e("MicroMsg.MagicPkgLogic", "pkg:%s,update pkg version fail,storage is nil", wxaMagicPkgInfo.f139145d);
        }
        ((t0) t0.f344539d).p(new Runnable() { // from class: u33.j$$a
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                x33.i iVar = (x33.i) n0.c(x33.i.class);
                WxaMagicPkgInfo wxaMagicPkgInfo2 = wxaMagicPkgInfo;
                ((w33.e) iVar).Ra(wxaMagicPkgInfo2.f139145d, x8.O(wxaMagicPkgInfo2.f139153o, -1), wxaMagicPkgInfo2.f139154p);
            }
        });
    }

    public final boolean p(WxaMagicPkgInfo wxaMagicPkgInfo) {
        if (wxaMagicPkgInfo == null) {
            m2.e("MicroMsg.MagicPkgLogic", "update storage fail,info is nil", null);
            return false;
        }
        p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", null);
        if (pVarAa == null) {
            m2.e("MicroMsg.MagicPkgLogic", "pkg:%s,update storage fail,storage is nil", wxaMagicPkgInfo.f139145d);
            return false;
        }
        HashMap map = new HashMap();
        map.put("pkgId", wxaMagicPkgInfo.f139145d);
        map.put("url", wxaMagicPkgInfo.f139146e);
        map.put("md5", wxaMagicPkgInfo.f139147f);
        map.put("pkgpath", wxaMagicPkgInfo.f139148g);
        map.put("unzippath", wxaMagicPkgInfo.f139149h);
        map.put("originalName", wxaMagicPkgInfo.f139150i);
        map.put("pkgtype", Integer.toString(wxaMagicPkgInfo.f139151m));
        map.put("patchId", wxaMagicPkgInfo.f139152n);
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, wxaMagicPkgInfo.f139153o);
        map.put("wxapath", wxaMagicPkgInfo.f139154p);
        Set setKeySet = map.keySet();
        String[] strArr = (String[]) setKeySet.toArray(new String[setKeySet.size()]);
        Arrays.sort(strArr);
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < strArr.length; i16++) {
            if (String.valueOf(map.get(strArr[i16])).trim().length() > 0) {
                sb6.append(strArr[i16]);
                sb6.append(":");
                sb6.append(String.valueOf(map.get(strArr[i16])).trim());
            }
            if (i16 != strArr.length - 1) {
                sb6.append(",");
            }
        }
        z zVarG = ((z33.e) pVarAa).g(wxaMagicPkgInfo.f139145d, sb6.toString(), "String");
        if (zVarG == x.f295367a) {
            return true;
        }
        m2.j("MicroMsg.MagicPkgLogic", "pkg:%s,update storage fail,errNo:%d,errMsg:%s", wxaMagicPkgInfo.f139145d, Integer.valueOf(zVarG.f295377a), zVarG.f295378b);
        return false;
    }
}
