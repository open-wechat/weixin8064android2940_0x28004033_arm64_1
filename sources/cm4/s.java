package cm4;

import android.content.SharedPreferences;
import android.net.Uri;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f25336a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f25337b = true;

    /* renamed from: c, reason: collision with root package name */
    public static int f25338c = 0;

    public static int a(String str) {
        if (!f25337b) {
            return 12;
        }
        if (com.tencent.mm.plugin.game.commlib.i.a()) {
            m2.j("MicroMsg.WePkgLoader", "config wepkg disable", null);
            f25337b = false;
            return 12;
        }
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("we_pkg_sp", 4);
        if (sharedPreferences == null || !sharedPreferences.getBoolean("disable_we_pkg", false)) {
            return 0;
        }
        m2.j("MicroMsg.WePkgLoader", "white screen, disable wepkg", null);
        f25337b = false;
        return 11;
    }

    public static com.tencent.mm.plugin.wepkg.model.s b(String str, boolean z16) {
        boolean z17;
        if (com.tencent.mm.ipcinvoker.d0.g(a3.f181961b)) {
            z17 = true;
        } else {
            com.tencent.mm.plugin.wepkg.utils.n.a("", new q());
            com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", str, ec0.i.a(str), null, 0L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(10));
            z17 = false;
        }
        if (!z17) {
            m2.e("MicroMsg.WePkgLoader", "wepkg service is dead, start", null);
            g0.INSTANCE.y(859, 36);
            return new com.tencent.mm.plugin.wepkg.model.s(10, false, "");
        }
        int iA = a(str);
        if (iA != 0) {
            m2.e("MicroMsg.WePkgLoader", "load enable false", null);
            return new com.tencent.mm.plugin.wepkg.model.s(iA, false, "");
        }
        Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
        String strA = ec0.i.a(str);
        if (z16) {
            System.currentTimeMillis();
            com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new r(strA));
        }
        return x8.K0(strA) ? new com.tencent.mm.plugin.wepkg.model.s(9, false, "") : c(str);
    }

    public static com.tencent.mm.plugin.wepkg.model.s c(String str) {
        com.tencent.mm.plugin.wepkg.model.s sVar;
        boolean z16;
        WepkgVersion wepkgVersion;
        Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
        String strA = ec0.i.a(str);
        HashMap map = (HashMap) f25336a;
        if (map.containsKey(strA)) {
            com.tencent.mm.plugin.wepkg.model.s sVar2 = (com.tencent.mm.plugin.wepkg.model.s) map.get(strA);
            String host = x8.K0(str) ? "" : Uri.parse(str).getHost();
            if (sVar2 != null && (wepkgVersion = sVar2.f178246d) != null && host.equalsIgnoreCase(wepkgVersion.f178166o)) {
                WepkgVersion wepkgVersion2 = sVar2.f178246d;
                m2.j("MicroMsg.WePkgLoader", "memory has pkgid:%s record, version:%s", wepkgVersion2.f178158d, wepkgVersion2.f178160f);
                return sVar2;
            }
        }
        synchronized (com.tencent.mm.plugin.wepkg.model.z.class) {
            String strA2 = ec0.i.a(str);
            String host2 = x8.K0(str) ? "" : Uri.parse(str).getHost();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (x8.K0(strA2) || x8.K0(host2)) {
                m2.e("MicroMsg.Wepkg.WepkgManager", "pkgId = %s, domain = %s", strA2, host2);
                z16 = false;
                sVar = new com.tencent.mm.plugin.wepkg.model.s(8, false, "");
            } else {
                g0 g0Var = g0.INSTANCE;
                g0Var.idkeyStat(859L, 6L, 1L, false);
                WepkgVersion wepkgVersionE = o0.e(strA2);
                if (wepkgVersionE == null) {
                    m2.j("MicroMsg.Wepkg.WepkgManager", "DB dont have valid record, pkgid:%s, domain:%s, version:%s:", strA2, "", "");
                    com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", str, strA2, null, 0L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(14));
                    g0Var.idkeyStat(859L, 7L, 1L, false);
                    sVar = new com.tencent.mm.plugin.wepkg.model.s(14, false, "");
                } else {
                    boolean z17 = wepkgVersionE.f178174w;
                    if (!z17 || (!wepkgVersionE.f178175x && wepkgVersionE.f178176y)) {
                        m2.j("MicroMsg.Wepkg.WepkgManager", "local cache disable, pkgid:%s, version:%s, bigPackageReady:%s, preloadFilesReady:%s, preloadFilesAtomic:%s", wepkgVersionE.f178158d, wepkgVersionE.f178160f, Boolean.valueOf(z17), Boolean.valueOf(wepkgVersionE.f178175x), Boolean.valueOf(wepkgVersionE.f178176y));
                        com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", str, strA2, wepkgVersionE.f178160f, 0L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(16));
                        g0Var.idkeyStat(859L, 10L, 1L, false);
                        sVar = new com.tencent.mm.plugin.wepkg.model.s(16, false, wepkgVersionE.f178160f);
                    } else if (!host2.equalsIgnoreCase(wepkgVersionE.f178166o)) {
                        m2.j("MicroMsg.Wepkg.WepkgManager", "the domain not match, pkgid:%s, version:%s, UrlDomain[%s] != DBDomain[%s]", strA2, wepkgVersionE.f178160f, host2, wepkgVersionE.f178166o);
                        com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", str, strA2, null, 0L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(13));
                        g0Var.idkeyStat(859L, 8L, 1L, false);
                        sVar = new com.tencent.mm.plugin.wepkg.model.s(13, true, wepkgVersionE.f178160f);
                    } else if (x8.K0(wepkgVersionE.f178160f)) {
                        m2.j("MicroMsg.Wepkg.WepkgManager", "this pkgid(%s) is disable form server", strA2);
                        com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", str, strA2, null, 0L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(15));
                        g0Var.idkeyStat(859L, 9L, 1L, false);
                        sVar = new com.tencent.mm.plugin.wepkg.model.s(15, true, wepkgVersionE.f178160f);
                    } else {
                        com.tencent.mm.plugin.wepkg.model.o oVarC = com.tencent.mm.plugin.wepkg.model.z.c(strA2, wepkgVersionE.f178160f, wepkgVersionE.f178161g, wepkgVersionE.f178167p, wepkgVersionE.f178169r);
                        if (oVarC != null || x8.K0(wepkgVersionE.f178161g)) {
                            Map mapD = com.tencent.mm.plugin.wepkg.model.z.d(strA2, wepkgVersionE.f178176y);
                            if (mapD == null) {
                                com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", str, strA2, wepkgVersionE.f178160f, 0L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(18));
                                g0Var.idkeyStat(859L, 11L, 1L, false);
                                sVar = new com.tencent.mm.plugin.wepkg.model.s(18, true, wepkgVersionE.f178160f);
                            } else {
                                com.tencent.mm.plugin.wepkg.model.s sVar3 = new com.tencent.mm.plugin.wepkg.model.s(wepkgVersionE, oVarC, mapD);
                                m2.j("MicroMsg.Wepkg.WepkgManager", "loadWepkg time:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                g0Var.idkeyStat(859L, 12L, 1L, false);
                                sVar = sVar3;
                            }
                        } else {
                            com.tencent.mm.plugin.wepkg.utils.a.c("EnterWeb", str, strA2, wepkgVersionE.f178160f, 0L, 0L, com.tencent.mm.plugin.wepkg.utils.a.d(17));
                            g0Var.idkeyStat(859L, 11L, 1L, false);
                            sVar = new com.tencent.mm.plugin.wepkg.model.s(17, true, wepkgVersionE.f178160f);
                        }
                    }
                    z16 = false;
                }
                z16 = false;
            }
        }
        if (sVar.f178179a == 0 ? true : z16) {
            map.put(strA, sVar);
        }
        return sVar;
    }
}
