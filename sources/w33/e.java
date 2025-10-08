package w33;

import bv4.w;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appstorage.m3;
import com.tencent.mm.plugin.appbrand.appstorage.x0;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.w6;
import j23.k0;
import j23.m0;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONObject;
import ph5.c0;
import v33.h;
import v33.j;
import v33.k;
import v33.m;
import v33.p;
import wk5.n0;
import x33.i;
import ym5.l;

@cv4.b
/* loaded from: classes8.dex */
public final class e extends w implements i {

    /* renamed from: d */
    public static final List f388808d = c0.i("MagicBrandService", "MagicAdBrandService", "MagicSclPublicService", "MagicAdPublicService", "MagicEcsPublicService", "MagicLiveCard", "MagicAdPlayableBasic", "MagicFinderCard", "MagicWxGameDynamicCard", "MagicNewAdPlayableBasic", "MagicAdMiniProgram", "MagicEcsKFDynamicCard", "MagicEcsTimeline", "MagicEcsTimelineSubscribe");

    public String Ba(String bizName) throws Throwable {
        int iMa;
        String strA;
        o.g(bizName, "bizName");
        String strO0 = n0.o0(bizName, "-", bizName);
        if (o.b(strO0, "MagicNewAdPlayable")) {
            strO0 = "MagicNewAdPlayableBasic";
        }
        String str = "";
        if (cb(strO0)) {
            m2.j("MircoMsg.MagicPkgConfigFeature", "use debug appConfig.bizName: ".concat(strO0), null);
            String string = r4.H("magic_pkg_app_config_debug").getString(ya(strO0), "");
            return string == null ? "" : string;
        }
        if (Ka(strO0)) {
            iMa = Fa(strO0);
            m2.j("MircoMsg.MagicPkgConfigFeature", "getUdrPkgVersion, bizName: " + strO0 + ", udr version: " + iMa, null);
        } else {
            iMa = ma(strO0);
            m2.j("MircoMsg.MagicPkgConfigFeature", "getBootPkgVersion, bizName: " + strO0 + ", boot version: " + iMa, null);
        }
        if (iMa > fa(strO0)) {
            m2.j("MircoMsg.MagicPkgConfigFeature", "use remote pkg, bizName: ".concat(strO0), null);
            return Ka(strO0) ? Ca(strO0) : ga(strO0);
        }
        m2.j("MircoMsg.MagicPkgConfigFeature", "use asset pkg, bizName: ".concat(strO0), null);
        v33.a aVarDa = da(strO0);
        if (aVarDa != null && (strA = aVarDa.a()) != null) {
            str = strA;
        }
        return str;
    }

    public final String Ca(String str) {
        String string = r4.H("magic_pkg_app_config_udr").getString(ya(str), "");
        if (string == null) {
            string = "";
        }
        if (l.f(string)) {
            return string;
        }
        m2.j("MircoMsg.MagicPkgConfigFeature", "udr appConfig null, reset and re-try", null);
        Pa(str, -1);
        Fa(str);
        String string2 = r4.H("magic_pkg_app_config_udr").getString(ya(str), "");
        return string2 != null ? string2 : "";
    }

    public final int Fa(String str) {
        int i16 = r4.H("magic_pkg_app_config_udr_version").getInt(ya(str), -1);
        e0 e0Var = (e0) bv4.n0.c(e0.class);
        oh5.g gVar = m0.f276238a;
        String str2 = (String) k0.f276235j.get(str);
        if (str2 == null) {
            str2 = str;
        }
        WxUdrResource wxUdrResourceMa = ((r0) e0Var).ma(str2, str);
        int i17 = wxUdrResourceMa != null ? wxUdrResourceMa.version : -1;
        String path = wxUdrResourceMa != null ? wxUdrResourceMa.getPath() : "";
        if (i16 == -1 || i17 == -1 || i16 != i17) {
            m2.s("MircoMsg.MagicPkgConfigFeature", "getUdrPkgAppConfig version invalid, maybe account initialized, cachedUdrVersion:" + i16 + ",currentUdrVersion:" + i17 + ' ', null);
            Ta(str, i17, path);
        }
        return i17;
    }

    public String Ia(String bizName) throws Throwable {
        o.g(bizName, "bizName");
        String strBa = Ba(bizName);
        if (n0.K(strBa)) {
            m2.e("MircoMsg.MagicPkgConfigFeature", "pkgConfig is null", null);
            return "";
        }
        try {
            String strOptString = new JSONObject(strBa).optString(ProviderConstants.API_COLNAME_FEATURE_VERSION, "");
            o.d(strOptString);
            return strOptString;
        } catch (Throwable unused) {
            return "";
        }
    }

    public final boolean Ka(String bizName) {
        oh5.g gVar = m0.f276238a;
        o.g(bizName, "bizName");
        return o.b((Boolean) ((HashMap) ((n) m0.f276238a).getValue()).get(bizName), Boolean.TRUE);
    }

    public final x0 Ma(String str) throws Throwable {
        h8 h8Var = new h8(str);
        if (h8Var.a()) {
            return new m3(h8Var);
        }
        m2.s("MircoMsg.MagicPkgConfigFeature", "provideWxaFileSystem readInfo error calculateMD5:" + w6.q(str), null);
        return null;
    }

    public final void Na(String str, int i16) {
        r4.H("magic_pkg_app_config_boot_version").putInt(ya(str), i16);
    }

    public final void Pa(String str, int i16) {
        r4.H("magic_pkg_app_config_udr_version").putInt(ya(str), i16);
    }

    public String Ra(String pkgIdOrBizName, int i16, String wxaPkgPath) throws Throwable {
        o.g(pkgIdOrBizName, "pkgIdOrBizName");
        o.g(wxaPkgPath, "wxaPkgPath");
        if (o.b(pkgIdOrBizName, "wxe208ce76dfa39515")) {
            pkgIdOrBizName = "MagicLiveCard";
        } else if (o.b(pkgIdOrBizName, "wx2f3fb5db9f226462")) {
            pkgIdOrBizName = "MagicSclPublicService";
        }
        if (i16 < 0) {
            r4.H("magic_pkg_app_config_boot").putString(ya(pkgIdOrBizName), "");
            Na(pkgIdOrBizName, i16);
            return "";
        }
        x0 x0VarMa = Ma(wxaPkgPath);
        if (x0VarMa != null) {
            String strD = b43.r0.d(x0VarMa, "/app-config.json");
            r4.H("magic_pkg_app_config_boot").putString(ya(pkgIdOrBizName), strD);
            Na(pkgIdOrBizName, i16);
            m2.j("MircoMsg.MagicPkgConfigFeature", "saveBootPkgAppConfig success, bizName:".concat(pkgIdOrBizName), null);
            return strD;
        }
        m2.s("MircoMsg.MagicPkgConfigFeature", "saveBootPkgAppConfig error, bizName:" + pkgIdOrBizName + ", version:" + i16 + ", path:" + wxaPkgPath, null);
        r4.H("magic_pkg_app_config_boot").putString(ya(pkgIdOrBizName), "");
        Na(pkgIdOrBizName, -1);
        return "";
    }

    public String Sa(String appId) throws Throwable {
        o.g(appId, "appId");
        if (o.b(appId, "wxe208ce76dfa39515")) {
            appId = "MagicLiveCard";
        } else if (o.b(appId, "wx2f3fb5db9f226462")) {
            appId = "MagicSclPublicService";
        }
        x0 x0VarMa = Ma(sa(appId));
        if (x0VarMa == null) {
            m2.e("MircoMsg.MagicPkgConfigFeature", "saveDebugPkgAppConfig error, bizName:".concat(appId), null);
            r4.H("magic_pkg_app_config_debug").putString(ya(appId), "");
            return "";
        }
        String strD = b43.r0.d(x0VarMa, "/app-config.json");
        r4.H("magic_pkg_app_config_debug").putString(ya(appId), strD);
        m2.j("MircoMsg.MagicPkgConfigFeature", "saveDebugPkgAppConfig success, bizName:".concat(appId), null);
        return strD;
    }

    public final String Ta(String str, int i16, String str2) {
        if (i16 < 0) {
            r4.H("magic_pkg_app_config_udr").putString(ya(str), "");
            Pa(str, i16);
            return "";
        }
        x0 x0VarMa = Ma(str2);
        if (x0VarMa != null) {
            String strD = b43.r0.d(x0VarMa, "/app-config.json");
            r4.H("magic_pkg_app_config_udr").putString(ya(str), strD);
            Pa(str, i16);
            m2.j("MircoMsg.MagicPkgConfigFeature", "saveUdrPkgAppConfig success, bizName:".concat(str), null);
            return strD;
        }
        m2.s("MircoMsg.MagicPkgConfigFeature", "saveUdrPkgAppConfig error, bizName:" + str + ", version:" + i16 + ", path:" + str2, null);
        r4.H("magic_pkg_app_config_udr").putString(ya(str), "");
        Pa(str, -1);
        return "";
    }

    public void aa(String bizName) {
        o.g(bizName, "bizName");
        if (o.b(bizName, FlattProperty.PROC_ALL)) {
            r4.H("magic_pkg_app_config_debug").d();
        } else {
            r4.H("magic_pkg_app_config_debug").remove(ya(bizName));
        }
    }

    public boolean cb(String bizName) {
        o.g(bizName, "bizName");
        String str = z.f182616a;
        return (vs4.c.a() || v9.f182561c) && w6.k(sa(bizName));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final v33.a da(String str) {
        switch (str.hashCode()) {
            case -1856181282:
                if (str.equals("MagicAdBrandService")) {
                    return v33.b.f378026a;
                }
                break;
            case -1458983536:
                if (str.equals("MagicAdPlayableBasic")) {
                    return v33.d.f378028a;
                }
                break;
            case -1080459429:
                if (str.equals("MagicBrandService")) {
                    return v33.f.f378030a;
                }
                break;
            case -758174339:
                if (str.equals("MagicAdMiniProgram")) {
                    return v33.c.f378027a;
                }
                break;
            case -358306365:
                if (str.equals("MagicFinderCard")) {
                    return k.f378035a;
                }
                break;
            case -135437446:
                if (str.equals("MagicNativeFinderCard")) {
                    return v33.l.f378036a;
                }
                break;
            case -39249060:
                if (str.equals("MagicAdPublicService")) {
                    return v33.e.f378029a;
                }
                break;
            case 327252516:
                if (str.equals("MagicEcsPublicService")) {
                    return h.f378032a;
                }
                break;
            case 531775882:
                if (str.equals("MagicNewAdPlayableBasic")) {
                    return m.f378037a;
                }
                break;
            case 1013651709:
                if (str.equals("MagicSclPublicService")) {
                    return v33.o.f378039a;
                }
                break;
            case 1334558505:
                if (str.equals("MagicEcsTimeline")) {
                    return v33.i.f378033a;
                }
                break;
            case 1600980335:
                if (str.equals("MagicWxGameDynamicCard")) {
                    return v33.n.f378038a;
                }
                break;
            case 1889897161:
                if (str.equals("MagicLiveCard")) {
                    return p.f378040a;
                }
                break;
            case 1898010060:
                if (str.equals("MagicEcsKFDynamicCard")) {
                    return v33.g.f378031a;
                }
                break;
            case 2116041761:
                if (str.equals("MagicEcsTimelineSubscribe")) {
                    return j.f378034a;
                }
                break;
        }
        m2.e("MircoMsg.MagicPkgConfigFeature", "getAssetObject error, bizName invalid :".concat(str), null);
        return null;
    }

    public final int fa(String str) {
        long jB;
        if (Ka(str)) {
            v33.a aVarDa = da(str);
            if (aVarDa == null) {
                return -1;
            }
            jB = aVarDa.c();
        } else {
            v33.a aVarDa2 = da(str);
            if (aVarDa2 == null) {
                return -1;
            }
            jB = aVarDa2.b();
        }
        return (int) jB;
    }

    public final String ga(String str) throws Throwable {
        String string = r4.H("magic_pkg_app_config_boot").getString(ya(str), "");
        if (string == null) {
            string = "";
        }
        if (l.f(string)) {
            return string;
        }
        m2.j("MircoMsg.MagicPkgConfigFeature", "boot appConfig null, reset and re-try", null);
        Na(str, -1);
        ma(str);
        String string2 = r4.H("magic_pkg_app_config_boot").getString(ya(str), "");
        return string2 != null ? string2 : "";
    }

    public final int ma(String str) throws Throwable {
        String str2;
        int i16 = r4.H("magic_pkg_app_config_boot_version").getInt(ya(str), -1);
        WxaMagicPkgInfo wxaMagicPkgInfoMa = ((t6) ((j4) bv4.n0.c(j4.class))).ma(n0.o0(str, "-", str));
        int i17 = (wxaMagicPkgInfoMa == null || (str2 = wxaMagicPkgInfoMa.f139153o) == null) ? -1 : Integer.parseInt(str2);
        String str3 = wxaMagicPkgInfoMa != null ? wxaMagicPkgInfoMa.f139154p : null;
        if (str3 == null) {
            str3 = "";
        }
        if (i16 == -1 || i17 == -1 || i16 != i17) {
            m2.s("MircoMsg.MagicPkgConfigFeature", "getBootPkgAppConfig version invalid, maybe account initialized, cachedBootVersion:" + i16 + ", currentBootVersion:" + i17, null);
            Ra(str, i17, str3);
        }
        return i17;
    }

    public final String sa(String bizName) {
        o.g(bizName, "bizName");
        String strO0 = n0.o0(bizName, "-", bizName);
        if (o.b(strO0, "MagicLiveCard")) {
            strO0 = "wxe208ce76dfa39515";
        } else if (o.b(strO0, "MagicSclPublicService")) {
            strO0 = "wx2f3fb5db9f226462";
        }
        return ((t6) ((j4) bv4.n0.c(j4.class))).ga() + "mbpkgs/" + strO0 + ".wspkg";
    }

    public final String ya(String instanceName) {
        o.g(instanceName, "instanceName");
        String lowerCase = n0.o0(instanceName, "-", instanceName).toLowerCase(Locale.ROOT);
        o.f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
