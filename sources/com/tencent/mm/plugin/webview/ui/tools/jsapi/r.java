package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.stub.WebViewStubTempUI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import tq4.kf;
import wq4.cr3;
import wq4.dr3;
import wq4.er3;
import wq4.fr3;
import wq4.ik6;
import wq4.ms3;
import wq4.tr3;
import wq4.ur3;
import wq4.wr3;
import wq4.xr3;

/* loaded from: classes8.dex */
public class r implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final HashMap f175234d = new HashMap();

    /* renamed from: e */
    public final HashMap f175235e = new HashMap();

    /* renamed from: f */
    public final HashMap f175236f = new HashMap();

    /* renamed from: g */
    public final int f175237g;

    /* renamed from: h */
    public Context f175238h;

    /* renamed from: i */
    public com.tencent.mm.plugin.webview.stub.z0 f175239i;

    public r(int i16) {
        this.f175237g = i16;
    }

    public final void a(com.tencent.mm.plugin.webview.model.d1 d1Var, int i16, cr3 cr3Var) {
        com.tencent.mm.modelbase.o oVar = d1Var.f172787d;
        dr3 dr3Var = oVar == null ? null : (dr3) oVar.f66620a.f66594a;
        er3 er3VarK = d1Var.K();
        m mVar = m.RET_FAIL;
        if (dr3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "authReq is null", null);
            d1Var.f172789f.b(mVar, null, null, i16, d1Var.K().f398439d.f399330d);
            return;
        }
        if (er3VarK == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "authResp is null", null);
            d1Var.f172789f.b(mVar, null, null, i16, d1Var.K().f398439d.f399330d);
            return;
        }
        rg0.j1.d().a(1096, this);
        LinkedList linkedList = er3VarK.f398442g;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ms3 ms3Var = (ms3) it.next();
                if (ms3Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "apiname = %s, scope = %s, scope desc = %s, status = %d, now jsapi name = %s", ms3Var.f405125g, ms3Var.f405122d, ms3Var.f405124f, Integer.valueOf(ms3Var.f405123e), dr3Var.f397544f);
                    ms3Var.f405123e = 1;
                }
            }
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ms3 ms3Var2 = (ms3) it5.next();
                if (ms3Var2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "apiname = %s, scope = %s, scope desc = %s, status = %d, now jsapi name = %s", ms3Var2.f405125g, ms3Var2.f405122d, ms3Var2.f405124f, Integer.valueOf(ms3Var2.f405123e), dr3Var.f397544f);
                }
            }
        }
        rg0.j1.d().g(new com.tencent.mm.plugin.webview.model.g1(cr3Var, dr3Var.f397542d, dr3Var.f397552q, dr3Var.f397543e, dr3Var.f397544f, dr3Var.f397545g, dr3Var.f397546h, dr3Var.f397547i, dr3Var.f397548m, dr3Var.f397549n, dr3Var.f397550o, linkedList, this.f175237g, ((dr3) ((com.tencent.mm.modelbase.o) d1Var.getReqResp()).f66620a.f66594a).f397553r));
        d1Var.f172789f.b(m.RET_OK, null, null, i16, d1Var.K().f398439d.f399330d);
    }

    public final String b(String str) {
        int iIndexOf = str.indexOf("#");
        return iIndexOf < 0 ? str : str.substring(0, iIndexOf);
    }

    public String c(String str) {
        if (str == null) {
            return null;
        }
        HashMap map = this.f175235e;
        String str2 = (String) map.get(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return str2;
        }
        String strB = b(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "appid = %s, url = %s, drophash url = %s", str2, str, strB);
        return !com.tencent.mm.sdk.platformtools.x8.K0(strB) ? (String) map.get(strB) : str2;
    }

    public q d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = this.f175236f;
        q qVar = (q) map.get(str);
        return qVar == null ? (q) map.get(b(str)) : qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(com.tencent.mm.protocal.JsapiPermissionWrapper r22, java.lang.String r23, java.lang.String r24, int r25, gj4.y2 r26, int r27, com.tencent.mm.plugin.webview.ui.tools.jsapi.n r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.r.e(com.tencent.mm.protocal.JsapiPermissionWrapper, java.lang.String, java.lang.String, int, gj4.y2, int, com.tencent.mm.plugin.webview.ui.tools.jsapi.n):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        fr3 fr3Var;
        fr3 fr3Var2;
        int i18;
        Iterator it;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "JSVerifyHelper onSceneEnd: type[%d], errType[%s], errCode[%s], errMsg[%s]", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
        Object[] objArr = null;
        if (!(n1Var instanceof o)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "JSVerifyHelper onSceneEnd: net scene type mismatched, return", null);
            return;
        }
        o oVar = (o) n1Var;
        int iU = oVar.u();
        int i19 = this.f175237g;
        if (iU != i19) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "JSVerifyHelper onSceneEnd: this.binderId = %d, incoming binderId = %d, not equal, return", Integer.valueOf(i19), Integer.valueOf(oVar.u()));
            return;
        }
        int type = n1Var.getType();
        m mVar = m.RET_OK;
        m mVar2 = m.RET_FAIL;
        if (type == 1093) {
            rg0.j1.d().s(x31.g.CTRL_INDEX, this);
            com.tencent.mm.plugin.webview.model.e1 e1Var = (com.tencent.mm.plugin.webview.model.e1) n1Var;
            n nVar = e1Var.f172810f;
            if (nVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "dealJSAPIPreVerify, VerifyCallback is null", null);
                return;
            }
            int i26 = (e1Var.K() == null || e1Var.K().f411896d == null) ? 0 : e1Var.K().f411896d.f399330d;
            if (i16 != 0 || i17 != 0) {
                if (i16 != 4) {
                    e1Var.f172810f.b(mVar2, null, null, i17, i26);
                    return;
                }
                e1Var.f172810f.b(mVar2, i17 + "_" + str, null, i17, i26);
                return;
            }
            ur3 ur3VarK = e1Var.K();
            com.tencent.mm.modelbase.o oVar2 = e1Var.f172808d;
            tr3 tr3Var = oVar2 == null ? null : (tr3) oVar2.f66620a.f66594a;
            String str2 = e1Var.f172811g;
            if (ur3VarK == null || com.tencent.mm.sdk.platformtools.x8.K0(str2) || tr3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(tr3Var.f410975e)) {
                Object[] objArr2 = new Object[3];
                objArr2[0] = Boolean.valueOf(ur3VarK == null);
                objArr2[1] = Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(str2));
                objArr2[2] = Boolean.valueOf(tr3Var == null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "something null %b, %b, %b", objArr2);
                e1Var.f172810f.b(mVar2, null, null, i17, i26);
                return;
            }
            fr3 fr3Var3 = ur3VarK.f411896d;
            if (fr3Var3 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "jsapi_baseresponse null", null);
                e1Var.f172810f.b(mVar2, null, null, i17, i26);
                return;
            }
            int i27 = fr3Var3.f399330d;
            if (i27 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "jsapi baseresponse errcode fail : %d, errmsg = %s", Integer.valueOf(i27), ur3VarK.f411896d.f399331e);
                e1Var.f172810f.b(mVar2, ur3VarK.f411896d.f399331e, null, i17, i26);
                return;
            }
            nVar.a(ur3VarK.f411899g);
            this.f175235e.put(b(tr3Var.f410974d), tr3Var.f410975e);
            q qVar = new q(tr3Var.f410975e, ur3VarK);
            HashMap map = this.f175236f;
            map.put(b(tr3Var.f410974d), qVar);
            map.put(b(tr3Var.f410984q), qVar);
            e1Var.f172810f.b(mVar, null, ur3VarK.f411897e, i17, i26);
            return;
        }
        HashMap map2 = this.f175234d;
        if (type != 1095) {
            if (type != 1094) {
                if (type == 1096) {
                    rg0.j1.d().s(1096, this);
                    com.tencent.mm.plugin.webview.model.g1 g1Var = (com.tencent.mm.plugin.webview.model.g1) n1Var;
                    com.tencent.mm.modelbase.o oVar3 = g1Var.f172849d;
                    xr3 xr3Var = oVar3 == null ? null : (xr3) oVar3.f66620a.f66594a;
                    if (xr3Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "JSAPISetOAuth, setAuthReq is null", null);
                        return;
                    }
                    if (i16 != 0 || i17 != 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "JSAPISetOAuth, errType[%s], errCode[%s], %s", Integer.valueOf(i16), Integer.valueOf(i17), xr3Var.f414581f);
                        return;
                    }
                    String str3 = xr3Var.f414581f;
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (kf.b(str3 != null ? str3 : "") == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "JSAPISetOAuth, errType[%s], errCode[%s]", Integer.valueOf(i16), Integer.valueOf(i17));
                        return;
                    }
                    cr3 cr3Var = g1Var.f172851f;
                    cr3Var.f396708e = 1;
                    map2.put(xr3Var.f414581f + xr3Var.f414579d, cr3Var);
                    return;
                }
                return;
            }
            rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.bluetooth.v.CTRL_INDEX, this);
            com.tencent.mm.plugin.webview.model.f1 f1Var = (com.tencent.mm.plugin.webview.model.f1) n1Var;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(157L, 24L, 1L, false);
            int i28 = (f1Var.K() == null || f1Var.K().f413657d == null) ? 0 : f1Var.K().f413657d.f399330d;
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "dealJSAPIRealtimeVerify netscene error", Integer.valueOf(i16), Integer.valueOf(i17));
                g0Var.idkeyStat(157L, 25L, 1L, false);
                if (i16 != 4) {
                    f1Var.f172828f.b(mVar2, null, null, i17, i28);
                    return;
                }
                f1Var.f172828f.b(mVar2, i17 + "_" + str, null, i17, i28);
                return;
            }
            wr3 wr3VarK = f1Var.K();
            if (wr3VarK == null || (fr3Var = wr3VarK.f413657d) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "dealJSAPIRealtimeVerify resp is null", null);
                f1Var.f172828f.b(mVar2, null, null, i17, i28);
                return;
            }
            int i29 = fr3Var.f399330d;
            if (i29 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "realtime jsapi_baseresponse %s, %s", Integer.valueOf(i29), wr3VarK.f413657d.f399331e);
                f1Var.f172828f.b(mVar2, wr3VarK.f413657d.f399331e, null, i17, i28);
                return;
            }
            ik6 ik6Var = wr3VarK.f413658e;
            if (ik6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "realtime not ok, vInfo is null", null);
                f1Var.f172828f.b(mVar2, "verifyFail", null, i17, i28);
                return;
            }
            int i36 = ik6Var.f401684f;
            if (i36 == 1) {
                f1Var.f172828f.b(mVar, null, null, i17, i28);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "realtime not ok, %s", Integer.valueOf(i36));
                f1Var.f172828f.b(mVar2, "verifyFail", null, i17, i28);
                return;
            }
        }
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.channels.j.CTRL_INDEX, this);
        com.tencent.mm.plugin.webview.model.d1 d1Var = (com.tencent.mm.plugin.webview.model.d1) n1Var;
        int i37 = (d1Var.K() == null || d1Var.K().f398439d == null) ? 0 : d1Var.K().f398439d.f399330d;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "dealJSAPIAuth netscene error, %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 == 4) {
                d1Var.f172789f.b(mVar2, str, null, i17, i37);
                return;
            } else {
                d1Var.f172789f.b(mVar2, null, null, i17, i37);
                return;
            }
        }
        String str4 = d1Var.f172790g;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "scene.jsapi is null or nil.", null);
            d1Var.f172789f.b(mVar2, null, null, i17, i37);
            return;
        }
        er3 er3VarK = d1Var.K();
        if (er3VarK == null || (fr3Var2 = er3VarK.f398439d) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "dealJSAPIAuth resp is null", null);
            d1Var.f172789f.b(mVar2, null, null, i17, i37);
            return;
        }
        int i38 = fr3Var2.f399330d;
        if (i38 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "auth jsapi_baseresponse %s, %s", Integer.valueOf(i38), er3VarK.f398439d.f399331e);
            d1Var.f172789f.b(mVar2, er3VarK.f398439d.f399331e, null, i17, i37);
            return;
        }
        com.tencent.mm.modelbase.o oVar4 = d1Var.f172787d;
        if ((oVar4 == null ? null : (dr3) oVar4.f66620a.f66594a) == null) {
            i18 = 0;
        } else {
            i18 = (oVar4 == null ? null : (dr3) oVar4.f66620a.f66594a).f397550o;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "signature flag : %d.", Integer.valueOf(i18));
        String str5 = d1Var.f172791h;
        if (i18 == 1) {
            LinkedList linkedList = er3VarK.f398442g;
            if (linkedList == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "dealJSAPI scope_auth_info is null.", null);
                d1Var.f172789f.b(mVar2, null, null, i17, i37);
                return;
            }
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ms3 ms3Var = (ms3) it5.next();
                LinkedList linkedList2 = ms3Var.f405125g;
                if (linkedList2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "authInfo.apiname is null.", objArr);
                } else {
                    Iterator it6 = linkedList2.iterator();
                    while (it6.hasNext()) {
                        String str6 = (String) it6.next();
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                            it = it5;
                        } else {
                            cr3 cr3Var2 = new cr3();
                            cr3Var2.f396707d = str6;
                            cr3Var2.f396708e = ms3Var.f405123e;
                            cr3Var2.f396709f = ms3Var.f405124f;
                            StringBuilder sb6 = new StringBuilder();
                            it = it5;
                            sb6.append(cr3Var2.f396707d);
                            sb6.append(str5);
                            map2.put(sb6.toString(), cr3Var2);
                        }
                        it5 = it;
                        objArr = null;
                    }
                }
            }
        } else {
            LinkedList linkedList3 = er3VarK.f398440e;
            if (linkedList3 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "dealJSAPIAuth auth_info is null", null);
                d1Var.f172789f.b(mVar2, "nullAuthInfo", null, i17, i37);
                return;
            }
            Iterator it7 = linkedList3.iterator();
            while (it7.hasNext()) {
                cr3 cr3Var3 = (cr3) it7.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(cr3Var3.f396707d)) {
                    map2.put(cr3Var3.f396707d + str5, cr3Var3);
                }
            }
        }
        cr3 cr3Var4 = (cr3) map2.get(str4 + str5);
        if (cr3Var4 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "The JSAPIAuthInfo is null. (jsapi : %s , url : %s)", str4, str5);
            d1Var.f172789f.b(mVar2, null, null, i17, i37);
            return;
        }
        if (cr3Var4.f396708e == 1) {
            d1Var.f172789f.b(mVar, null, null, i17, i37);
            return;
        }
        Context context = this.f175238h;
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.webview.JSVerifyHelper", "JSVerify context not activity", null);
            a(d1Var, i17, cr3Var4);
            return;
        }
        com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f175239i;
        String str7 = cr3Var4.f396710g;
        if (str7 == null) {
            str7 = "";
        }
        String str8 = cr3Var4.f396709f;
        WebViewStubTempUI.L6(context, z0Var, false, str7, str8 == null ? "" : str8, context.getString(R.string.g6u), this.f175238h.getString(R.string.g6t), new k(this, d1Var, i17, cr3Var4), new l(this, d1Var, i17));
    }
}
