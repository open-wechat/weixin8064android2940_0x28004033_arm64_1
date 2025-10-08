package com.tencent.mm.plugin.game.commlib;

import bv4.n0;
import com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import i90.w0;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import vv2.a4;
import vv2.b4;
import vv2.c4;
import vv2.d6;
import vv2.e1;
import vv2.e6;
import vv2.i0;
import vv2.i5;
import vv2.l1;
import vv2.q0;
import vv2.r0;
import vv2.v0;
import vv2.v3;

/* loaded from: classes8.dex */
public abstract class i {

    /* renamed from: a */
    public static GetGameCenterGlobalSettingResponse f130976a;

    /* renamed from: b */
    public static boolean f130977b;

    public static boolean a() {
        if (e() == null) {
            s();
            return false;
        }
        e6 e6Var = f130976a.WepkgControl;
        if (e6Var != null) {
            return e6Var.f386374d;
        }
        return false;
    }

    public static vv2.t b() {
        if (e() == null) {
            s();
            return null;
        }
        l1 l1Var = f130976a.GameLifeSetting;
        if (l1Var != null) {
            return l1Var.f386579n;
        }
        return null;
    }

    public static String c() {
        return com.tencent.mm.plugin.game.commlib.util.m.d() + "globalconfig";
    }

    public static JSONArray d() throws JSONException {
        r0 r0Var;
        LinkedList linkedList;
        JSONArray jSONArray = new JSONArray();
        if (e() != null) {
            r0Var = f130976a.GameCommunityInfo;
        } else {
            s();
            r0Var = null;
        }
        if (r0Var != null && (linkedList = r0Var.f386712d) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                vv2.e eVar = (vv2.e) it.next();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("appId", eVar.f386350d);
                    jSONObject.put("gameName", eVar.f386351e);
                    jSONObject.put("albumName", eVar.f386352f);
                    jSONObject.put("defaultTitle", eVar.f386353g);
                } catch (JSONException unused) {
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static GetGameCenterGlobalSettingResponse e() {
        if (!f130977b) {
            s();
        }
        return f130976a;
    }

    public static v0 f() {
        e();
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = f130976a;
        if (getGameCenterGlobalSettingResponse == null) {
            s();
            return null;
        }
        v0 v0Var = getGameCenterGlobalSettingResponse.GameDetailSetting;
        if (v0Var == null) {
            return v0Var;
        }
        m2.j("MicroMsg.GameConfigManager", "getGameDetailSettingControl jumpType:%d, jumpUrl:%s", Integer.valueOf(v0Var.f386829d), v0Var.f386830e);
        return v0Var;
    }

    public static e1 g() {
        e();
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = f130976a;
        if (getGameCenterGlobalSettingResponse == null) {
            s();
            return null;
        }
        e1 e1Var = getGameCenterGlobalSettingResponse.GameIndexSetting;
        if (e1Var == null) {
            return e1Var;
        }
        m2.j("MicroMsg.GameConfigManager", "getGameIndexSettingControl jumpType:%d, jumpUrl:%s", Integer.valueOf(e1Var.f386355d), e1Var.f386356e);
        return e1Var;
    }

    public static vv2.m h() {
        if (e() == null) {
            s();
            return null;
        }
        l1 l1Var = f130976a.GameLifeSetting;
        if (l1Var != null) {
            return l1Var.f386577i;
        }
        return null;
    }

    public static l1 i() {
        if (e() == null) {
            s();
            return null;
        }
        l1 l1Var = f130976a.GameLifeSetting;
        if (l1Var != null) {
            return l1Var;
        }
        return null;
    }

    public static a4 j() {
        if (e() != null) {
            a4 a4Var = f130976a.MessageExposureStrategy;
            if (a4Var != null) {
                return a4Var;
            }
        } else {
            s();
        }
        a4 a4Var2 = new a4();
        a4Var2.f386273d = 12;
        a4Var2.f386275f = 7200;
        a4Var2.f386277h = 0;
        a4Var2.f386274e = 300;
        a4Var2.f386276g = null;
        return a4Var2;
    }

    public static q0 k() {
        e();
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = f130976a;
        if (getGameCenterGlobalSettingResponse == null) {
            s();
            return null;
        }
        q0 q0Var = getGameCenterGlobalSettingResponse.GameCenterTabSetting;
        if (q0Var != null) {
            return q0Var;
        }
        return null;
    }

    public static v3 l() {
        if (e() != null) {
            return f130976a.LiteApp;
        }
        s();
        return null;
    }

    public static b4 m() {
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = f130976a;
        if (getGameCenterGlobalSettingResponse != null) {
            b4 b4Var = getGameCenterGlobalSettingResponse.MessagePullStrategy;
            if (b4Var != null) {
                return b4Var;
            }
        } else {
            s();
        }
        return null;
    }

    public static c4 n() {
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = f130976a;
        if (getGameCenterGlobalSettingResponse != null) {
            c4 c4Var = getGameCenterGlobalSettingResponse.MessageVerifyStrategy;
            if (c4Var != null) {
                return c4Var;
            }
        } else {
            s();
        }
        return null;
    }

    public static boolean o() {
        boolean zEqualsIgnoreCase;
        e();
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = f130976a;
        if (getGameCenterGlobalSettingResponse != null) {
            zEqualsIgnoreCase = getGameCenterGlobalSettingResponse.ShowEntrance;
        } else {
            s();
            String strN = k2.n(a3.f181960a.getSharedPreferences(a3.e(), 0), a3.f181960a);
            m2.j("MicroMsg.GameConfigManager", "getShowEntrance, lang = %s", strN);
            String str = "zh_CN".equals(strN) ? "0" : "1";
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("HideGameCenter");
            if (strD != null) {
                str = strD;
            }
            m2.j("MicroMsg.GameConfigManager", "hide game center:[%s]", str);
            zEqualsIgnoreCase = str.equalsIgnoreCase("0");
        }
        m2.j("MicroMsg.GameConfigManager", "getShowEntrance : " + zEqualsIgnoreCase, null);
        return zEqualsIgnoreCase;
    }

    public static i5 p() {
        if (e() == null) {
            s();
            return null;
        }
        i5 i5Var = f130976a.StatusBarStyle;
        if (i5Var != null) {
            m2.j("MicroMsg.GameConfigManager", "getStatusBarStyle color:%s, darkModeColor:%s, style:%s", i5Var.f386508d, i5Var.f386510f, i5Var.f386509e);
        }
        return f130976a.StatusBarStyle;
    }

    public static int q() {
        if (e() == null) {
            s();
            return 3600;
        }
        d6 d6Var = f130976a.WebViewControl;
        if (d6Var != null) {
            return d6Var.f386349d;
        }
        return 3600;
    }

    public static Boolean r() {
        ((h90.e1) ((w0) n0.c(w0.class))).getClass();
        if (!((w1.i() & 2048) != 2048)) {
            m2.j("MicroMsg.GameConfigManager", "GameReddot dont show reddot! ReddotService interrupt", null);
            return Boolean.TRUE;
        }
        a4 a4VarJ = j();
        if (a4VarJ != null && a4VarJ.f386276g != null) {
            long jI1 = x8.i1();
            i0 i0Var = a4VarJ.f386276g;
            if (jI1 >= i0Var.f386487d && jI1 <= i0Var.f386488e) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0062 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void s() {
        /*
            java.lang.String r0 = "parseConfigFile, cost: "
            java.lang.String r1 = "parseGlobalConfig: gameConfigResp.parseFrom"
            java.lang.String r2 = "parseGlobalConfig: "
            java.lang.String r3 = "parseGlobalConfig: "
            java.lang.Class<com.tencent.mm.plugin.game.commlib.i> r4 = com.tencent.mm.plugin.game.commlib.i.class
            monitor-enter(r4)
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r5 = com.tencent.mm.plugin.game.commlib.i.f130976a     // Catch: java.lang.Throwable -> Lc2
            if (r5 == 0) goto L11
            monitor-exit(r4)
            return
        L11:
            r5 = 1
            com.tencent.mm.plugin.game.commlib.i.f130977b = r5     // Catch: java.lang.Throwable -> Lc2
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc2
            com.tencent.mm.vfs.r6 r7 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r8 = c()     // Catch: java.lang.Throwable -> Lc2
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Lc2
            boolean r8 = r7.m()     // Catch: java.lang.Throwable -> Lc2
            if (r8 != 0) goto L29
            monitor-exit(r4)
            return
        L29:
            r8 = 0
            com.tencent.mm.vfs.u6 r9 = new com.tencent.mm.vfs.u6     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L45
            long r10 = r7.z()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> Lba
            int r10 = (int) r10     // Catch: java.io.IOException -> L3f java.lang.Throwable -> Lba
            byte[] r10 = new byte[r10]     // Catch: java.io.IOException -> L3f java.lang.Throwable -> Lba
            r9.read(r10)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> Lba
        L39:
            r9.close()     // Catch: java.io.IOException -> L60 java.lang.Throwable -> Lc2
            goto L60
        L3d:
            r11 = move-exception
            goto L48
        L3f:
            r11 = move-exception
            r10 = r8
            goto L48
        L42:
            r0 = move-exception
            goto Lbc
        L45:
            r11 = move-exception
            r9 = r8
            r10 = r9
        L48:
            java.lang.String r12 = "MicroMsg.GameConfigManager"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lba
            r13.<init>(r3)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r3 = r11.getMessage()     // Catch: java.lang.Throwable -> Lba
            r13.append(r3)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r3 = r13.toString()     // Catch: java.lang.Throwable -> Lba
            com.tencent.mm.sdk.platformtools.m2.e(r12, r3, r8)     // Catch: java.lang.Throwable -> Lba
            if (r9 == 0) goto L60
            goto L39
        L60:
            if (r10 != 0) goto L64
            monitor-exit(r4)
            return
        L64:
            com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse r3 = new com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse     // Catch: java.lang.Exception -> L6f java.lang.OutOfMemoryError -> L89 java.lang.Throwable -> Lc2
            r3.<init>()     // Catch: java.lang.Exception -> L6f java.lang.OutOfMemoryError -> L89 java.lang.Throwable -> Lc2
            com.tencent.mm.plugin.game.commlib.i.f130976a = r3     // Catch: java.lang.Exception -> L6f java.lang.OutOfMemoryError -> L89 java.lang.Throwable -> Lc2
            r3.parseFrom(r10)     // Catch: java.lang.Exception -> L6f java.lang.OutOfMemoryError -> L89 java.lang.Throwable -> Lc2
            goto La2
        L6f:
            r2 = move-exception
            java.lang.String r3 = "MicroMsg.GameConfigManager"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc2
            r9.<init>(r1)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r1 = r2.getMessage()     // Catch: java.lang.Throwable -> Lc2
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r1 = r9.toString()     // Catch: java.lang.Throwable -> Lc2
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r8)     // Catch: java.lang.Throwable -> Lc2
            r7.l()     // Catch: java.lang.Throwable -> Lc2
            goto La2
        L89:
            r1 = move-exception
            java.lang.String r3 = "MicroMsg.GameConfigManager"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc2
            r9.<init>(r2)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> Lc2
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r1 = r9.toString()     // Catch: java.lang.Throwable -> Lc2
            com.tencent.mm.sdk.platformtools.m2.e(r3, r1, r8)     // Catch: java.lang.Throwable -> Lc2
            r7.l()     // Catch: java.lang.Throwable -> Lc2
        La2:
            java.lang.String r1 = "MicroMsg.GameConfigManager"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc2
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lc2
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc2
            long r9 = r9 - r5
            r2.append(r9)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> Lc2
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r8)     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r4)
            return
        Lba:
            r0 = move-exception
            r8 = r9
        Lbc:
            if (r8 == 0) goto Lc1
            r8.close()     // Catch: java.io.IOException -> Lc1 java.lang.Throwable -> Lc2
        Lc1:
            throw r0     // Catch: java.lang.Throwable -> Lc2
        Lc2:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.commlib.i.s():void");
    }
}
