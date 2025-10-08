package cm4;

import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.plugin.wepkg.model.o0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Iterator;
import java.util.LinkedList;
import rd5.t0;
import wq4.f00;
import wq4.g00;
import wq4.m10;

/* loaded from: classes6.dex */
public final class d0 {

    /* renamed from: a */
    public static final d0 f25321a = new d0();

    /* renamed from: b */
    public static final Object f25322b = new Object();

    public static final void a(d0 d0Var, WepkgVersion wepkgVersion, String str, String str2) {
        d0Var.getClass();
        if (x8.K0(wepkgVersion.f178161g)) {
            m2.e("MicroMsg.WePkgUpdateManager", "wepkg pkgPath is empty", null);
            return;
        }
        r6 r6Var = new r6(wepkgVersion.f178161g);
        if (!r6Var.m()) {
            m2.e("MicroMsg.WePkgUpdateManager", "wepkg file not exists", null);
            return;
        }
        com.tencent.mm.plugin.wepkg.model.o oVar = new com.tencent.mm.plugin.wepkg.model.o(r6Var);
        if (oVar.f178231b) {
            Iterator it = oVar.c().iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.wepkg.model.k kVar = (com.tencent.mm.plugin.wepkg.model.k) it.next();
                if (kVar.f178215a.equals(str)) {
                    if (str2 == null) {
                        m2.j("MicroMsg.WePkgUpdateManager", "patchId is null", null);
                        com.tencent.mm.plugin.wepkg.model.j.a(kVar);
                    } else if (!kotlin.jvm.internal.o.b(str2, kVar.f178217c)) {
                        m2.j("MicroMsg.WePkgUpdateManager", "patchId does not match", null);
                        com.tencent.mm.plugin.wepkg.model.j.a(kVar);
                    }
                }
            }
        }
    }

    public static final void b(String str, String str2, long j16, boolean z16, j callBack) {
        kotlin.jvm.internal.o.g(callBack, "callBack");
        if (!(str == null || str.length() == 0)) {
            if (!(str2 == null || str2.length() == 0)) {
                WepkgVersion wepkgVersionD = o0.d(str);
                m10 m10Var = new m10();
                m10Var.f404582d = str;
                String str3 = "";
                if (!z16) {
                    String str4 = wepkgVersionD != null ? wepkgVersionD.f178160f : null;
                    if (str4 != null) {
                        str3 = str4;
                    }
                }
                m10Var.f404583e = str3;
                com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
                f00 f00Var = new f00();
                LinkedList linkedList = new LinkedList();
                linkedList.add(m10Var);
                f00Var.f398682d = linkedList;
                lVar.f66574a = f00Var;
                lVar.f66575b = new g00();
                lVar.f66576c = "/cgi-bin/mmgame-bin/checkwepkgversion";
                lVar.f66577d = 1313;
                com.tencent.mm.modelbase.o oVarA = lVar.a();
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                ((t0) t0.f344539d).k(new y(c0Var, str, str2, callBack), 1000 * j16, "MicroMsg.WePkgUpdateManager");
                com.tencent.mm.plugin.wepkg.utils.k.c(oVarA, new c0(str, str2, c0Var, callBack, z16, wepkgVersionD, j16));
                return;
            }
        }
        m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg , pkgId = " + str + " appId = " + str2, null);
        callBack.a("pkgId or appId isNullOrEmpty");
    }
}
