package u33;

import b43.b0;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public abstract class l {
    public static String a() {
        String strI = w6.i(q7.b("magicPath"), true);
        if (x8.K0(strI)) {
            return null;
        }
        String str = strI + "/biz";
        m2.j("MicroMsg.MagicPkgPath", "getMagicBizRoot path:%s", str);
        return str;
    }

    public static String b() {
        String strD = d();
        if (x8.K0(strD)) {
            return null;
        }
        return strD + "/network/temp/";
    }

    public static String c(String str) {
        String strD = d();
        if (x8.K0(strD)) {
            return null;
        }
        String str2 = strD + "/pkg/" + str;
        m2.j("MicroMsg.MagicPkgPath", "getMagicPkgRoot path:%s", str2);
        return str2;
    }

    public static String d() {
        String strI = w6.i(q7.b("magicPath"), true);
        if (x8.K0(strI)) {
            return null;
        }
        String str = strI + "/magicpkg";
        m2.j("MicroMsg.MagicPkgPath", "getMagicRoot path:%s", str);
        return str;
    }

    public static boolean e(WxaMagicPkgInfo wxaMagicPkgInfo) {
        if (wxaMagicPkgInfo != null) {
            try {
                String str = wxaMagicPkgInfo.f139148g;
                String strA = x8.K0(wxaMagicPkgInfo.f139150i) ? b0.f11859a.a(wxaMagicPkgInfo.f139149h) : wxaMagicPkgInfo.f139148g;
                m2.j("MicroMsg.MagicPkgPath", "pkgFileExist pkgId:%s,pid:%s,md5:%s,wxaPkgPath:%s", wxaMagicPkgInfo.f139145d, wxaMagicPkgInfo.f139152n, wxaMagicPkgInfo.f139147f, strA);
                if (w6.k(strA) && w6.k(str)) {
                    m2.j("MicroMsg.MagicPkgPath", "wxapkg exist", null);
                    return true;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.MagicPkgPath", e16, "pkgFileExist", new Object[0]);
            }
        }
        m2.j("MicroMsg.MagicPkgPath", "pkg not exist", null);
        return false;
    }
}
