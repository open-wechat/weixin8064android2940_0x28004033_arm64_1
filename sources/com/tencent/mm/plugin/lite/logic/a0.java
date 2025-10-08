package com.tencent.mm.plugin.lite.logic;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f135276d;

    public a0(b0 b0Var) {
        this.f135276d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        long jA;
        Iterator it;
        this.f135276d.getClass();
        d0 d0Var = d0.f135306a;
        synchronized (z0.r().f135454a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "doCleanLiteApp start", null);
            HashSet<String> inProcessAppIds = LiteAppCenter.getInProcessAppIds();
            String str = z2.f184813c + "/pkg/";
            char c16 = 0;
            Iterable iterableT = w6.t(str, false);
            jA = 0;
            if (iterableT != null) {
                Iterator it5 = iterableT.iterator();
                while (it5.hasNext()) {
                    com.tencent.mm.vfs.x1 x1Var = (com.tencent.mm.vfs.x1) it5.next();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "find pkg " + x1Var.f199918b + "  " + x1Var.f199917a, null);
                    if (x1Var.f199918b.equals(LiteAppCenter.LITE_APP_BASE_LIB)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "wxalitebaselibrary continue", null);
                    } else if (inProcessAppIds.contains(x1Var.f199918b)) {
                        Object[] objArr = new Object[1];
                        objArr[c16] = x1Var.f199918b;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "appId: %s is in process, ignore.", objArr);
                    } else {
                        WxaLiteAppInfo wxaLiteAppInfoY = z0.r().y(x1Var.f199918b);
                        String str2 = str + x1Var.f199918b;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "absolutePath: " + str2, null);
                        if (wxaLiteAppInfoY == null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "appId: " + x1Var.f199918b + ", not in db", null);
                            jA += d0Var.a(new r6(str2));
                            w6.f(str2);
                        } else {
                            it = it5;
                            if ((System.currentTimeMillis() / 1000) - wxaLiteAppInfoY.updateTime < 86400) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "appId: " + x1Var.f199918b + ", has recently update. ignore", null);
                            } else {
                                Iterable iterableT2 = w6.t(str2, false);
                                if (iterableT2 != null) {
                                    Iterator it6 = iterableT2.iterator();
                                    while (it6.hasNext()) {
                                        String str3 = str2 + "/" + ((com.tencent.mm.vfs.x1) it6.next()).f199918b;
                                        if (str3.equals(wxaLiteAppInfoY.path)) {
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "appId: " + x1Var.f199918b + ", path: " + str3 + " not need to clear.", null);
                                        } else {
                                            long jM = w6.m(str3);
                                            boolean z16 = x8.f182599a;
                                            if (System.currentTimeMillis() - jM < 86400000) {
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "appId: " + x1Var.f199918b + ", path: " + str3 + " has recently modified.", null);
                                            } else {
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "appId: " + x1Var.f199918b + ", remove path: " + str3, null);
                                                jA += d0Var.a(new r6(z7.a(str3)));
                                                w6.f(str3);
                                            }
                                        }
                                    }
                                }
                            }
                            it5 = it;
                            c16 = 0;
                        }
                    }
                    it = it5;
                    it5 = it;
                    c16 = 0;
                }
                String strF = p2.f();
                r6 r6Var = new r6(strF);
                if (r6Var.m() && r6Var.w()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "clean tmp file.", null);
                    Iterable<com.tencent.mm.vfs.x1> iterableT3 = w6.t(strF, true);
                    if (iterableT3 != null) {
                        for (com.tencent.mm.vfs.x1 x1Var2 : iterableT3) {
                            if (!x1Var2.f199922f) {
                                long j16 = x1Var2.f199921e;
                                boolean z17 = x8.f182599a;
                                if (System.currentTimeMillis() - j16 > 259200000) {
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "remove tmp file: " + x1Var2.f199917a, null);
                                    jA += x1Var2.f199919c;
                                    x1Var2.a();
                                }
                            }
                        }
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppCleaner", "LiteApp Size: " + jA, null);
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("packageUsage", jA);
            String strReplaceAll = jSONObject.toString().replaceAll(",", ";");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(30758, "cleanLiteAppPackage," + strReplaceAll);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppLite.LiteAppCheckerListener", e16, "", new Object[0]);
        }
    }
}
