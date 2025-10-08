package gg5;

import java.util.ArrayList;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class r0 {

    /* renamed from: a */
    public String f247066a;

    public final String a() {
        if (this.f247066a == null) {
            return "VersionMatcher";
        }
        return "VersionMatcher(" + this.f247066a + "|" + hashCode() + ")";
    }

    public o0 b(j jVar, String str, m0 m0Var) {
        o oVar;
        l lVar;
        o[] oVarArr;
        this.f247066a = m0Var.f247003a;
        o0 o0Var = new o0();
        int i16 = 0;
        if (jVar == null || (oVarArr = jVar.f246955d) == null || oVarArr.length == 0) {
            w3.f(a(), "invalid config");
        } else {
            int length = oVarArr.length;
            for (int i17 = 0; i17 < length; i17++) {
                oVar = oVarArr[i17];
                if (oVar == null) {
                    w3.f(a(), "invalid version");
                } else {
                    String strA = a();
                    StringBuilder sb6 = new StringBuilder("try match version:");
                    sb6.append(oVar.f246925a);
                    sb6.append(", filter:");
                    k kVar = oVar.f246927c;
                    sb6.append(kVar);
                    w3.f(strA, sb6.toString());
                    if (!(x3.a("XWEB_USER_INFO", false).getInt("USER_ID", 0) != 0) && oVar.f246944t) {
                        w3.f(a(), "forbid download when no uin and currently has no uin");
                    } else if (oVar.f246925a < 2000) {
                        w3.f(a(), "version is not support, below SDK_SUPPORT_MIN_APKVERSION");
                    } else {
                        int iG = XWalkEnvironment.g(kVar.E);
                        if (oVar.f246925a <= iG) {
                            w3.f(a(), "version is too old, current version:" + iG);
                        } else {
                            kVar.M = str;
                            if (kVar.a(false, true, m0Var.f247003a)) {
                                String str2 = kVar.E;
                                x3.a("XWEB_EMBED_INSTALL_" + str2, false).getInt("INSTALLED_EMBED_VERSION", -1);
                                if (!"arm64-v8a".equalsIgnoreCase(str2)) {
                                    "armeabi-v7a".equalsIgnoreCase(str2);
                                }
                                if (!(!a.b().equalsIgnoreCase(kVar.M)) || oVar.f247033w) {
                                    break;
                                }
                                w3.f(a(), "version.supportPredown is false, version:" + oVar.f246925a);
                            } else {
                                w3.f(a(), "version filter out");
                            }
                        }
                    }
                }
            }
            w3.f(a(), "getMatchedVersion, no matched version");
        }
        oVar = null;
        if (oVar == null) {
            return null;
        }
        w3.f(a(), "getMatchedSchedulerConfig, got matched version:" + oVar.f246925a);
        String str3 = jVar.f246954c;
        n0 n0Var = o0Var.f247046m;
        n0Var.f247007a = str3;
        n0Var.f247008b = oVar.f246941q;
        n0Var.f247009c = oVar.f246942r;
        n0Var.f247010d = oVar.f246943s;
        n0Var.f247011e = oVar.f246925a;
        n0Var.f247012f = oVar.f247031u.f247050a;
        n0Var.f247014h = oVar.f246928d;
        n0Var.f247015i = oVar.f246929e;
        n0Var.f247017k = oVar.f246936l;
        n0Var.f247018l = oVar.f246937m;
        n0Var.f247020n = oVar.f246939o;
        n0Var.f247022p = oVar.f246938n;
        n0Var.f247023q = oVar.f247032v;
        n0Var.f247024r = oVar.f246927c.E;
        n0Var.f247025s = oVar.f246926b;
        n0Var.f247026t = oVar.f246930f;
        n0Var.f247027u = oVar.f246931g;
        ArrayList arrayList = new ArrayList();
        l[] lVarArr = oVar.f246934j;
        if (lVarArr != null) {
            for (l lVar2 : lVarArr) {
                if (lVar2.f246989a == XWalkEnvironment.g(str)) {
                    w3.f(a(), "getMatchedPatch, got candidate matched patch to upgrade to version:" + lVar2.f246989a + ", its nPatchType is :" + lVar2.f246994f);
                    arrayList.add(lVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            w3.f(a(), "getMatchedPatch, no matched patch");
            lVar = null;
        } else {
            int i18 = ((l) arrayList.get(0)).f246994f;
            for (int i19 = 1; i19 < arrayList.size(); i19++) {
                if (((l) arrayList.get(i19)).f246994f > i18) {
                    i18 = ((l) arrayList.get(i19)).f246994f;
                    i16 = i19;
                }
            }
            w3.f(a(), "getMatchedPatch, got final matched patch to upgrade to version:" + ((l) arrayList.get(i16)).f246989a + ", its nPatchType is :" + ((l) arrayList.get(i16)).f246994f);
            lVar = (l) arrayList.get(i16);
        }
        if (lVar != null) {
            n0Var.f247013g = lVar.f246990b;
            n0Var.f247016j = lVar.f246991c;
            n0Var.f247021o = lVar.f246992d;
            n0Var.f247019m = lVar.f246993e;
            n0Var.f247028v = lVar.f246994f;
            n0Var.f247030x = lVar.f246989a;
        }
        o0Var.f247036c = m0.r(oVar, m0Var.f247003a);
        return o0Var;
    }
}
