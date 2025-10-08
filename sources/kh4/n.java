package kh4;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.u3;
import com.tencent.mm.plugin.appbrand.appcache.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes6.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.appcache.u3 b(kh4.n r16, kh4.j r17, di5.q r18, di5.q r19, boolean r20, int r21, java.lang.Object r22) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kh4.n.b(kh4.n, kh4.j, di5.q, di5.q, boolean, int, java.lang.Object):com.tencent.mm.plugin.appbrand.appcache.u3");
    }

    public static final u3 c(j jVar, di5.q qVar, di5.q qVar2, int i16) {
        try {
            boolean zK = w6.k(jVar.f289531c);
            String str = jVar.f289531c;
            String str2 = jVar.f289533e;
            if (zK) {
                h8 h8Var = new h8(str);
                h8Var.a();
                int iB = com.tencent.mm.plugin.webview.webcompt.a.b(h8Var);
                n nVar = w.f289556y;
                m2.j("MicroMsg.WebJsEngine", "#readPkg " + str2 + " resVersion = " + iB + " assetsVersion=" + i16, null);
                if (((Boolean) qVar.invoke(Integer.valueOf(i16), Integer.valueOf(iB), h8Var)).booleanValue()) {
                    m2.j("MicroMsg.WebJsEngine", "#readPkg " + str2 + " use res", null);
                    ah0.v.J(null, new l(jVar, iB));
                    if (qVar2 != null) {
                        qVar2.invoke(o.f289540f, Integer.valueOf(iB), "");
                    }
                    return h8Var;
                }
                Map map = v3.f71598a;
                try {
                    h8Var.close();
                } catch (IOException unused) {
                }
            } else if (!x8.K0(str)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20781, str2, 0, 0, 0, "", "", 1);
                ql3.f.INSTANCE.t(1454L, 122L, 1L);
            }
        } catch (Throwable th6) {
            n nVar2 = w.f289556y;
            m2.n("MicroMsg.WebJsEngine", th6, "readResPkg", new Object[0]);
        }
        return null;
    }

    public final j a(String file, boolean z16, String str, String appId) {
        kotlin.jvm.internal.o.g(file, "file");
        kotlin.jvm.internal.o.g(appId, "appId");
        String str2 = w.A + '/' + file;
        String strConcat = "jsapi/".concat(file);
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return (vs4.c.a() && w6.k(str2)) ? new j(true, z16, str2, strConcat, appId) : new j(false, z16, str, strConcat, appId);
    }
}
