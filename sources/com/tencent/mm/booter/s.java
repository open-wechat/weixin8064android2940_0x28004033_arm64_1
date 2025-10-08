package com.tencent.mm.booter;

import android.content.Context;
import com.tencent.mars.xlog.Xlog;
import com.tencent.mm.repairer.config.debugger.RepairerConfigNetworkProxy;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.xlog.app.XLogSetup;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Future;

/* loaded from: classes11.dex */
public final class s {

    /* renamed from: g */
    public static s f60651g;

    /* renamed from: a */
    public int f60652a = -1;

    /* renamed from: b */
    public final String[] f60653b = {"_id", "key", "type", "value"};

    /* renamed from: c */
    public volatile Future f60654c;

    /* renamed from: d */
    public volatile Future f60655d;

    /* renamed from: e */
    public final Context f60656e;

    /* renamed from: f */
    public String f60657f;

    public s(Context context) {
        this.f60654c = null;
        this.f60655d = null;
        this.f60656e = context;
        rd5.u0 u0Var = rd5.t0.f344539d;
        p pVar = new p(this, context);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        this.f60654c = t0Var.x(pVar, 0L, "DebuggerInit");
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        q qVar = new q(this);
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        this.f60655d = t0Var2.x(qVar, 0L, "DebuggerInit");
        vs4.c.f385912h = new r(this);
    }

    public static s b(Context context) {
        if (f60651g == null) {
            f60651g = new s(context);
        }
        return f60651g;
    }

    public Boolean a(String str) {
        Object obj;
        try {
            if (this.f60654c.get() != null && (obj = ((Map) this.f60655d.get()).get(str)) != null && (obj instanceof Boolean)) {
                obj.toString();
                return (Boolean) obj;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public Integer c(String str) {
        if (this.f60654c.get() == null) {
            return null;
        }
        Object obj = ((Map) this.f60655d.get()).get(str);
        if (obj instanceof Integer) {
            Objects.toString(obj);
            return (Integer) obj;
        }
        return null;
    }

    public String d(String str) {
        if (this.f60654c.get() == null) {
            return null;
        }
        Object obj = ((Map) this.f60655d.get()).get(str);
        if (obj instanceof String) {
            Objects.toString(obj);
            return (String) obj;
        }
        return null;
    }

    public void e(String str) {
        String strD;
        int iC = c(".com.tencent.mm.debug.log.level");
        boolean z16 = true;
        boolean z17 = (this.f60656e.getApplicationInfo().flags & 2) != 0;
        if (iC == null && z17) {
            iC = 1;
        }
        Integer num = iC;
        boolean zM1 = x8.m1(a(".com.tencent.mm.debug.log.append_mode"), true);
        boolean zM12 = x8.m1(a(".com.tencent.mm.debug.test.uploadLog"), z17);
        if (zM12 && (strD = d(".com.tencent.mm.debug.log.tag.skey")) != null && strD.length() > 0) {
            Xlog.logDecryptor = new com.tencent.mm.sdk.platformtools.s2(strD);
        }
        boolean zO = "MM".equalsIgnoreCase(str) ? com.tencent.mm.sdk.platformtools.a3.o() : false;
        String.format("toolsLevel:%s appendIsSync:%s isLogcatOpen:%s isDebug:%s", num, Boolean.valueOf(zM1), Boolean.valueOf(zM12), Boolean.valueOf(z17));
        XLogSetup.keep_setupXLog(!zO, com.tencent.mm.storage.b3.f183249a, vj0.b.h0(), num, Boolean.valueOf(zM1), Boolean.valueOf(zM12), str);
        com.tencent.mm.sdk.platformtools.m2.f182328a = com.tencent.mm.sdk.platformtools.m2.g();
        String strD2 = d(".com.tencent.mm.debug.monkeyEnv");
        if (strD2 == null) {
            strD2 = "0";
        }
        v9.f182560b = x8.O(strD2, 0) == 1;
        v9.f182561c = c(".com.tencent.mm.debug.log.level") != null;
        if (!v9.f182560b && !x8.m1(a(".com.tencent.mm.debug.blockReleasedPatch"), false)) {
            z16 = false;
        }
        vs4.c.f385909e = z16;
        v9.f182562d = x8.m1(a(".com.tencent.mm.debug.server.993_wxpay.used"), false);
    }

    public void f(String str) {
        String str2;
        String str3;
        String str4;
        String strD;
        String str5;
        String str6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Debugger", "setupDebugIp IDC:%s", str);
        try {
            StringBuilder sb6 = new StringBuilder(".com.tencent.mm.debug.server.host.http");
            String str7 = "";
            sb6.append(x8.K0(str) ? "" : "." + str);
            String strD2 = d(sb6.toString());
            if (x8.K0(strD2)) {
                strD2 = d(".com.tencent.mm.debug.server.host.http");
            }
            StringBuilder sb7 = new StringBuilder(".com.tencent.mm.debug.server.ports.http");
            sb7.append(x8.K0(str) ? "" : "." + str);
            String strD3 = d(sb7.toString());
            if (x8.K0(strD3)) {
                strD3 = d(".com.tencent.mm.debug.server.ports.http");
            }
            StringBuilder sb8 = new StringBuilder(".com.tencent.mm.debug.server.host.socket");
            sb8.append(x8.K0(str) ? "" : "." + str);
            String strD4 = d(sb8.toString());
            if (x8.K0(strD4)) {
                strD4 = d(".com.tencent.mm.debug.server.host.socket");
            }
            StringBuilder sb9 = new StringBuilder(".com.tencent.mm.debug.server.ports.socket");
            sb9.append(x8.K0(str) ? "" : "." + str);
            String strD5 = d(sb9.toString());
            if (x8.K0(strD5)) {
                strD5 = d(".com.tencent.mm.debug.server.ports.socket");
            }
            v55.c1 c1Var = v55.c1.f378898a;
            String str8 = null;
            if (c1Var.a()) {
                int iG = c1Var.g(new RepairerConfigNetworkProxy());
                if (iG == 1) {
                    str5 = "";
                } else {
                    if (iG == 2) {
                        str5 = "101.226.142.26";
                        str6 = "101.91.33.171";
                    } else if (iG == 3) {
                        str5 = "109.244.191.10";
                        str6 = "109.244.191.149";
                    } else {
                        if (iG == 4) {
                            str5 = "175.24.218.198";
                            str6 = "175.24.218.169";
                        }
                        str2 = strD5;
                    }
                    str7 = str6;
                }
                strD2 = str5;
                strD4 = str7;
                str2 = null;
                strD3 = null;
            } else {
                str2 = strD5;
            }
            String strD6 = d(".com.tencent.mm.debug.server.host.mini_program");
            Integer numC = c(".com.tencent.mm.debug.server.ports.mini_program");
            int iIntValue = numC != null ? numC.intValue() : 0;
            String strD7 = d(".com.tencent.mm.debug.server.host.h5");
            Integer numC2 = c(".com.tencent.mm.debug.server.ports.h5");
            int iIntValue2 = numC2 != null ? numC2.intValue() : 0;
            try {
                r4 r4VarI = r4.I("weixin_mini_program_debug_info", 2, null);
                if (r4VarI != null) {
                    r4VarI.putString("weixin_mini_program_debug_host", strD6);
                    r4VarI.putInt("weixin_mini_program_debug_port", iIntValue);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Debugger", "save mini program debug info", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Debugger", "mmkv is null,mmkvName:%s", "weixin_mini_program_debug_info");
                }
                r4 r4VarI2 = r4.I("weixin_h5_debug_info", 2, null);
                if (r4VarI2 != null) {
                    r4VarI2.putString("weixin_h5_debug_host", strD7);
                    r4VarI2.putInt("weixin_h5_debug_port", iIntValue2);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Debugger", "mmkv is null,mmkvName:%s", "weixin_h5_debug_info");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Debugger", e16, "get mmkv fail Exception", new Object[0]);
            }
            com.tencent.mm.network.u2.c().g0(strD2, strD3, strD4, str2);
            String strD8 = d(".com.tencent.mm.debug.server.wallet.host");
            String strD9 = d(".com.tencent.mm.debug.server.wallet.host.multi");
            String strD10 = d(".com.tencent.mm.debug.server.wallet.ip");
            if (x8.K0(strD9) || !strD9.contains("|")) {
                com.tencent.mm.network.u2.c().d0(strD8, strD10);
            } else {
                String[] strArrSplit = strD9.split("\\|");
                if (!x8.N0(strArrSplit) && strArrSplit.length > 0) {
                    for (String str9 : strArrSplit) {
                        com.tencent.mm.network.u2.c().d0(str9, strD10);
                    }
                }
            }
            String strD11 = d(".com.tencent.mm.debug.server.host.newdns");
            if (strD11 == null || !strD11.contains("@")) {
                if (strD11 != null && strD11.contains(":")) {
                    String[] strArrSplit2 = strD11.split(":");
                    str3 = strArrSplit2[0];
                    str4 = strArrSplit2[1];
                }
                com.tencent.mm.network.u2.c().j0(strD11, str8);
                strD = d(".com.tencent.mm.debug.server.host.pay_newdns");
                if (strD == null && strD.contains("@")) {
                    String[] strArrSplit3 = strD.split("@");
                    if (strArrSplit3.length == 3) {
                        HashMap map = new HashMap();
                        map.put("general", strArrSplit3[0]);
                        map.put("domestic", strArrSplit3[1]);
                        map.put("oversea", strArrSplit3[2]);
                        com.tencent.mm.network.g1 g1VarC = com.tencent.mm.network.u2.c();
                        g1VarC.getClass();
                        if (map.size() == 0) {
                            return;
                        }
                        new com.tencent.mm.network.o1(g1VarC, 1000L, null, map, false).a(g1VarC.f67867t);
                        return;
                    }
                    return;
                }
            }
            String[] strArrSplit4 = strD11.split("@");
            str3 = strArrSplit4[0];
            str4 = strArrSplit4[1];
            str8 = str4;
            strD11 = str3;
            com.tencent.mm.network.u2.c().j0(strD11, str8);
            strD = d(".com.tencent.mm.debug.server.host.pay_newdns");
            if (strD == null) {
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Debugger", e17, "setupDebugIp fail. %s", e17.toString());
        }
    }
}
