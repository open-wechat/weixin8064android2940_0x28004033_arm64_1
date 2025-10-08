package u33;

import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.magicbrush.api.WxaMagicPkgInfo;
import com.tencent.mm.plugin.magicbrush.f4;
import com.tencent.mm.plugin.magicbrush.g6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import j23.p;
import java.util.List;
import kotlin.jvm.internal.o;
import l23.x;
import l23.z;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f369562a = new d();

    static {
        m2.j("MicroMsg.MagicPkgCleaner", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    public final void a(String pkgId, WxaMagicPkgInfo wxaMagicPkgInfo) {
        o.g(pkgId, "pkgId");
        m2.j("MicroMsg.MagicPkgCleaner", "doCleanBizMagicPkg start pkgId:%s", pkgId);
        WxaMagicPkgInfo wxaMagicPkgInfoG = j.f().g(pkgId);
        if (wxaMagicPkgInfoG == null || x8.K0(wxaMagicPkgInfoG.f139145d) || wxaMagicPkgInfo == null || x8.K0(wxaMagicPkgInfo.f139145d)) {
            m2.e("MicroMsg.MagicPkgCleaner", "doCleanBizMagicPkg invaild pkgInfo", null);
            return;
        }
        String strC = l.c(wxaMagicPkgInfoG.f139145d);
        if (strC == null) {
            return;
        }
        String strI = w6.i(strC, true);
        o.d(strI);
        r6 r6Var = new r6(z7.a(strI));
        if (r6Var.m()) {
            m2.j("MicroMsg.MagicPkgCleaner", "pkg patchId:%s,lastpkg patchId:%s", wxaMagicPkgInfoG.f139152n, wxaMagicPkgInfo.f139152n);
            r6[] r6VarArrE = r6Var.E();
            if (r6VarArrE != null) {
                for (r6 r6Var2 : r6VarArrE) {
                    m2.j("MicroMsg.MagicPkgCleaner", "local path:%s", r6Var2.t());
                    if (!o.b(r6Var2.t(), w6.i(wxaMagicPkgInfoG.f139148g, true)) && !o.b(r6Var2.t(), w6.i(wxaMagicPkgInfoG.f139149h, true)) && !o.b(r6Var2.t(), w6.i(wxaMagicPkgInfo.f139148g, true)) && !o.b(r6Var2.t(), w6.i(wxaMagicPkgInfo.f139149h, true))) {
                        m2.j("MicroMsg.MagicPkgCleaner", "delete old version folder.", null);
                        w6.f(r6Var2.t());
                        w6.h(r6Var2.t());
                    }
                }
            } else {
                m2.j("MicroMsg.MagicPkgCleaner", "files is empty", null);
            }
        } else {
            m2.j("MicroMsg.MagicPkgCleaner", "pkgId %s dir not exist", wxaMagicPkgInfoG.f139145d);
        }
        m2.j("MicroMsg.MagicPkgCleaner", "doCleanBizMagicPkg end", null);
    }

    public final void b() {
        char c16;
        int i16;
        boolean z16;
        String str;
        String str2 = null;
        m2.j("MicroMsg.MagicPkgCleaner", "doCleanMagicPkg start", null);
        List<WxaMagicPkgInfo> listI = j.f().i();
        if (listI != null) {
            char c17 = 1;
            if (!listI.isEmpty()) {
                for (WxaMagicPkgInfo wxaMagicPkgInfo : listI) {
                    if (x8.K0(wxaMagicPkgInfo.f139145d)) {
                        c16 = c17;
                    } else {
                        String pkgId = wxaMagicPkgInfo.f139145d;
                        o.f(pkgId, "pkgId");
                        synchronized (this) {
                            p pVarAa = ((g6) ((f4) n0.c(f4.class))).aa("MagicPkgSyncSTORAGE", str2);
                            if (pVarAa != null) {
                                Object[] objArrB = ((z33.e) pVarAa).b("MagicPkgClean" + pkgId);
                                Object obj = objArrB[0];
                                o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.base.MBErrorInfo");
                                z zVar = (z) obj;
                                if (zVar == x.f295367a) {
                                    Object obj2 = objArrB[c17];
                                    o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                                    str = (String) obj2;
                                } else {
                                    str = str2;
                                }
                                long j16 = str != null ? Long.parseLong(str) : 0L;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                long j17 = jCurrentTimeMillis - j16;
                                Object[] objArr = new Object[6];
                                objArr[0] = pkgId;
                                objArr[c17] = Long.valueOf(jCurrentTimeMillis);
                                objArr[2] = Long.valueOf(j16);
                                objArr[3] = Long.valueOf(j17);
                                objArr[4] = Integer.valueOf(zVar.f295377a);
                                objArr[5] = zVar.f295378b;
                                m2.j("MicroMsg.MagicPkgCleaner", "bizStillValid:%s,currentTime:%d,lastTime:%d,duration:%d,errNo:%d,errMsg:%s", objArr);
                                if (j17 < 1209600000) {
                                    m2.j("MicroMsg.MagicPkgCleaner", "bizStillValid %s It's not time to clean,currentTime:%d,lastTime:%d,duration:%d,errNo:%d,errMsg:%s", pkgId, Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(zVar.f295377a), zVar.f295378b);
                                    z16 = true;
                                } else {
                                    m2.j("MicroMsg.MagicPkgCleaner", "bizStillValid %s could clean,currentTime:%d,lastTime:%d,duration:%d,errNo:%d,errMsg:%s", pkgId, Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(zVar.f295377a), zVar.f295378b);
                                    z16 = false;
                                }
                            } else {
                                z16 = false;
                            }
                        }
                        if (z16) {
                            c16 = 1;
                        } else {
                            String strC = l.c(wxaMagicPkgInfo.f139145d);
                            if (strC != null) {
                                String strI = w6.i(strC, true);
                                o.d(strI);
                                r6 r6Var = new r6(z7.a(strI));
                                if (r6Var.m()) {
                                    r6[] r6VarArrE = r6Var.E();
                                    if (r6VarArrE != null) {
                                        for (r6 r6Var2 : r6VarArrE) {
                                            m2.j("MicroMsg.MagicPkgCleaner", "local path:%s,pkg patchId:%s", r6Var2.t(), wxaMagicPkgInfo.f139152n);
                                            if (!o.b(r6Var2.t(), w6.i(wxaMagicPkgInfo.f139148g, true)) && !o.b(r6Var2.t(), w6.i(wxaMagicPkgInfo.f139149h, true))) {
                                                m2.j("MicroMsg.MagicPkgCleaner", "delete old version folder.", null);
                                                w6.f(r6Var2.t());
                                                w6.h(r6Var2.t());
                                            }
                                        }
                                    } else {
                                        c16 = 1;
                                        m2.j("MicroMsg.MagicPkgCleaner", "files is empty", null);
                                    }
                                } else {
                                    c16 = 1;
                                    m2.j("MicroMsg.MagicPkgCleaner", "pkgId %s dir not exist", wxaMagicPkgInfo.f139145d);
                                }
                                c17 = c16;
                                str2 = null;
                            }
                            str2 = null;
                            c17 = 1;
                        }
                    }
                    m2.j("MicroMsg.MagicPkgCleaner", "pkgId %s is busy now", wxaMagicPkgInfo.f139145d);
                    c17 = c16;
                    str2 = null;
                }
            }
        }
        m2.j("MicroMsg.MagicPkgCleaner", "doCleanMagicPkg end", null);
    }
}
