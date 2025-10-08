package em4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wepkg.downloader.WePkgDownloader$IWepkgUpdateCallback$RetCode;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class i {

    /* renamed from: c */
    public static volatile i f222142c;

    /* renamed from: a */
    public final Map f222143a;

    /* renamed from: b */
    public final a f222144b = new f(this);

    public i() {
        if (this.f222143a == null) {
            this.f222143a = new ConcurrentHashMap();
        }
    }

    public static i a() {
        if (f222142c == null) {
            synchronized (i.class) {
                if (f222142c == null) {
                    f222142c = new i();
                }
            }
        }
        return f222142c;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(em4.i r23, em4.l r24) throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: em4.i.b(em4.i, em4.l):void");
    }

    public synchronized void c(String str, h hVar) {
        boolean z16;
        WepkgVersion wepkgVersionD = o0.d(str);
        if (wepkgVersionD == null) {
            m2.e("MicroMsg.Wepkg.WepkgDownloader", "downloadWepkg, wepkgVersion is null", null);
            return;
        }
        String strB = com.tencent.mm.plugin.wepkg.model.l.b(str, wepkgVersionD.f178160f);
        com.tencent.mm.plugin.wepkg.utils.n.b(strB);
        String str2 = strB + "/package";
        if (w6.k(str2)) {
            String strQ = w6.q(str2);
            if (strQ == null) {
                strQ = "";
            }
            if (strQ.equals(wepkgVersionD.f178167p)) {
                m2.j("MicroMsg.Wepkg.WepkgDownloader", "file exist in current %s version, pkgPath:%s", wepkgVersionD.f178160f, str2);
                gm4.b.f254580a.a(str, wepkgVersionD.f178168q, 0L);
                if (hVar != null) {
                    hVar.a(str, str2, WePkgDownloader$IWepkgUpdateCallback$RetCode.OK);
                }
                return;
            }
        }
        dm4.a aVarX0 = dm4.b.G0().x0(str);
        if (aVarX0 != null) {
            m2.j("MicroMsg.Wepkg.WepkgDownloader", "diff is not null, pkgId: %s", str);
            String str3 = aVarX0.field_version;
            if (str3 == null) {
                str3 = "";
            }
            if (!str3.equals(wepkgVersionD.f178160f)) {
                m2.j("MicroMsg.Wepkg.WepkgDownloader", "diff version is not equal to package version, pkgId: %s, diffVersion: %s, packageVersion: %s", str, aVarX0.field_version, wepkgVersionD.f178160f);
                dm4.b.G0().e(str);
            } else if (x8.K0(aVarX0.field_downloadUrl)) {
                m2.j("MicroMsg.Wepkg.WepkgDownloader", "diff downloadurl is null, pkgId: %s, diffVersion: %s", str, aVarX0.field_version);
                dm4.b.G0().e(str);
            } else if (w6.k(aVarX0.field_oldPath)) {
                z16 = true;
            } else {
                m2.j("MicroMsg.Wepkg.WepkgDownloader", "old package is not exists, pkgId: %s, oldPath: %s", str, aVarX0.field_oldPath);
                dm4.b.G0().e(str);
            }
            z16 = false;
        } else {
            z16 = false;
        }
        m2.j("MicroMsg.Wepkg.WepkgDownloader", "downloadBigPackage, downloadDiff = %b", Boolean.valueOf(z16));
        if (z16) {
            g0.INSTANCE.y(859, 22);
            d(aVarX0, new e(this, wepkgVersionD, aVarX0, hVar));
        } else {
            f(1, wepkgVersionD.f178158d, str2, "", wepkgVersionD.f178168q, wepkgVersionD.f178169r, wepkgVersionD.f178160f, "", wepkgVersionD.f178167p, wepkgVersionD.f178170s, hVar);
        }
    }

    public final void d(dm4.a aVar, h hVar) {
        String strB = com.tencent.mm.plugin.wepkg.model.l.b(aVar.field_pkgId, aVar.field_version);
        com.tencent.mm.plugin.wepkg.utils.n.b(strB);
        f(3, aVar.field_pkgId, strB + "/diff", "", aVar.field_downloadUrl, aVar.field_pkgSize, aVar.field_version, aVar.field_oldVersion, aVar.field_md5, aVar.field_downloadNetType, hVar);
    }

    public final void e(r6 r6Var, String str, List list) {
        r6[] r6VarArrE;
        if (r6Var == null || !r6Var.m()) {
            return;
        }
        if (r6Var.x() && r6Var.getName().equals(str)) {
            if (list == null) {
                list = new ArrayList();
            }
            list.add(r6Var.o());
        } else {
            if (!r6Var.w() || (r6VarArrE = r6Var.E()) == null) {
                return;
            }
            for (r6 r6Var2 : r6VarArrE) {
                e(r6Var2, str, list);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(int r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, long r30, java.lang.String r32, java.lang.String r33, java.lang.String r34, int r35, em4.h r36) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: em4.i.f(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, int, em4.h):void");
    }
}
