package com.tencent.mm.plugin.webview.permission;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.webview.core.u3;
import com.tencent.mm.pluginsdk.ui.tools.c9;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.ik6;
import wq4.yy2;
import xb0.f4;
import yb0.l3;
import yy0.o1;

/* loaded from: classes6.dex */
public class v {

    /* renamed from: a */
    public Map f173404a;

    /* renamed from: c */
    public JsapiPermissionWrapper f173406c;

    /* renamed from: d */
    public GeneralControlWrapper f173407d;

    /* renamed from: e */
    public final u f173408e;

    /* renamed from: b */
    public final Map f173405b = new HashMap();

    /* renamed from: f */
    public final JsapiPermissionWrapper f173409f = new JsapiPermissionWrapper(2);

    /* renamed from: g */
    public final GeneralControlWrapper f173410g = GeneralControlWrapper.f181711f;

    public v(u uVar) {
        this.f173408e = uVar == null ? new s(this) : uVar;
        m2.j("MicroMsg.WebViewPermission", "edw <init> hardcodeJsPerm = " + this.f173406c + ", hardcodeGenCtrl = " + this.f173407d, null);
        this.f173404a = new HashMap();
    }

    public final String a(String str) {
        int iIndexOf = str.indexOf("#");
        return iIndexOf < 0 ? str : str.substring(0, iIndexOf);
    }

    public GeneralControlWrapper b() {
        t tVarD;
        if (this.f173407d != null) {
            m2.j("MicroMsg.WebViewPermission", "getGenCtrl, return hardcodeGenCtrl = " + this.f173407d, null);
            return this.f173407d;
        }
        u uVar = this.f173408e;
        if (uVar != null) {
            tVarD = d(uVar.a());
            if (tVarD == null) {
                tVarD = d(uVar.b());
            }
        } else {
            tVarD = null;
        }
        GeneralControlWrapper generalControlWrapper = tVarD != null ? tVarD.f173403b : null;
        return generalControlWrapper == null ? this.f173410g : generalControlWrapper;
    }

    public JsapiPermissionWrapper c() {
        String strB;
        t tVarD;
        if (this.f173406c != null) {
            m2.j("MicroMsg.WebViewPermission", "getJsPerm, return hardcodeJsPerm = " + this.f173406c, null);
            return this.f173406c;
        }
        boolean z16 = true;
        u uVar = this.f173408e;
        if (uVar != null) {
            tVarD = d(uVar.a());
            strB = uVar.b();
            if (!x8.K0(strB)) {
                if (tVarD == null) {
                    tVarD = d(strB);
                }
                Object[] objArr = new Object[1];
                if (strB == null) {
                    strB = "";
                }
                objArr[0] = URLEncoder.encode(c9.a(strB));
                strB = String.format("preverify://url=%s", objArr);
            }
        } else {
            strB = null;
            tVarD = null;
        }
        JsapiPermissionWrapper jsapiPermissionWrapperClone = tVarD != null ? tVarD.f173402a : null;
        if (strB != null) {
            HashMap map = (HashMap) this.f173405b;
            if (map.containsKey(strB)) {
                if (jsapiPermissionWrapperClone == null) {
                    jsapiPermissionWrapperClone = new JsapiPermissionWrapper(new byte[0]);
                    z16 = false;
                } else {
                    jsapiPermissionWrapperClone = jsapiPermissionWrapperClone.clone();
                }
                HashMap map2 = (HashMap) map.get(strB);
                for (String str : map2.keySet()) {
                    ((f4) ((l3) n0.c(l3.class))).getClass();
                    tq4.m mVarA = u3.f171966a.a(str);
                    int i16 = mVarA != null ? mVarA.f366635c : -1;
                    if (i16 > -1) {
                        int iD = z16 ? jsapiPermissionWrapperClone.d(i16) : 2;
                        int i17 = ((ik6) map2.get(str)).f401683e;
                        if (iD == 0) {
                            jsapiPermissionWrapperClone.h(i16, (byte) 0);
                        } else if (iD == 2) {
                            jsapiPermissionWrapperClone.h(i16, (byte) i17);
                        } else {
                            jsapiPermissionWrapperClone.h(i16, (byte) iD);
                        }
                    }
                }
            }
        }
        return jsapiPermissionWrapperClone == null ? this.f173409f : jsapiPermissionWrapperClone;
    }

    public final t d(String str) {
        if (x8.K0(str) || this.f173404a == null) {
            return null;
        }
        String strA = a(str);
        if (this.f173404a.containsKey(strA)) {
            return (t) this.f173404a.get(strA);
        }
        return null;
    }

    public boolean e(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.WebViewPermission", "has fail, url is null", null);
            return false;
        }
        String strA = a(str);
        Map map = this.f173404a;
        if (map == null) {
            m2.e("MicroMsg.WebViewPermission", "has fail, permMap is null", null);
            return false;
        }
        t tVar = (t) ((HashMap) map).get(strA);
        return (tVar == null || tVar.f173402a == this.f173409f || tVar.f173403b == this.f173410g) ? false : true;
    }

    public boolean f(String str) {
        JsapiPermissionWrapper jsapiPermissionWrapper;
        if (x8.K0(str)) {
            m2.e("MicroMsg.WebViewPermission", "hasJsPerm fail, url = " + str, null);
            return false;
        }
        String strA = a(str);
        Map map = this.f173404a;
        if (map == null) {
            m2.e("MicroMsg.WebViewPermission", "hasJsPerm fail, permMap is null", null);
            return false;
        }
        t tVar = (t) ((HashMap) map).get(strA);
        StringBuilder sb6 = new StringBuilder("edw hasJsPerm, jsPerm = ");
        sb6.append(tVar == null ? null : tVar.f173402a);
        sb6.append(", url = ");
        sb6.append(strA);
        m2.j("MicroMsg.WebViewPermission", sb6.toString(), null);
        return (tVar == null || (jsapiPermissionWrapper = tVar.f173402a) == null || jsapiPermissionWrapper.equals(this.f173409f)) ? false : true;
    }

    public void g(String str, JsapiPermissionWrapper jsapiPermissionWrapper, GeneralControlWrapper generalControlWrapper) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.WebViewPermission", "update fail, url is null", null);
            return;
        }
        boolean z16 = false;
        if (generalControlWrapper != null && (generalControlWrapper.f181712d & 524288) != 0) {
            z16 = true;
        }
        if (z16) {
            if (com.tencent.mm.plugin.webview.modeltools.i.f173232a == null) {
                com.tencent.mm.plugin.webview.modeltools.i.f173232a = new ArrayList();
            }
            if (!com.tencent.mm.plugin.webview.modeltools.i.f173232a.contains(str)) {
                com.tencent.mm.plugin.webview.modeltools.i.f173232a.add(str);
            }
        }
        String strA = a(str);
        if (jsapiPermissionWrapper == null) {
            jsapiPermissionWrapper = this.f173409f;
        }
        if (generalControlWrapper == null) {
            generalControlWrapper = this.f173410g;
        }
        m2.j("MicroMsg.WebViewPermission", "edw update, jsPerm = " + jsapiPermissionWrapper + ", genCtrl = " + generalControlWrapper + ", url = " + strA, null);
        ((HashMap) this.f173404a).put(strA, new t(jsapiPermissionWrapper, generalControlWrapper));
    }

    public void h(JsapiPermissionWrapper jsapiPermissionWrapper, GeneralControlWrapper generalControlWrapper) {
        int iO;
        this.f173406c = jsapiPermissionWrapper;
        String str = o1.f440463m;
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.WebViewPermission", "setHardcodeJsPermission, Test.jsapiPermission is null", null);
        } else {
            try {
                iO = x8.O(o1.f440463m, 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.WebViewPermission", "setHardcodeJsPermission, parse jsapi fail, ex = " + e16.getMessage(), null);
                this.f173406c = null;
            }
            if (iO < 0) {
                m2.s("MicroMsg.WebViewPermission", "setHardcodeJsPermission, Test.jsapiPermission wrong", null);
            } else {
                this.f173406c = new JsapiPermissionWrapper(iO);
                m2.j("MicroMsg.WebViewPermission", "setHardcodeJsPermission, hardcodeJsPerm = " + this.f173406c, null);
            }
        }
        this.f173407d = generalControlWrapper;
        String str2 = o1.f440464n;
        if (str2 == null || str2.length() == 0) {
            m2.j("MicroMsg.WebViewPermission", "setHardcodeGeneralCtrl, Test.generalCtrl is null", null);
            return;
        }
        try {
            int iO2 = x8.O(o1.f440464n, 0);
            m2.j("MicroMsg.WebViewPermission", "setHardcodeGeneralCtrl, permission = %d", Integer.valueOf(iO2));
            yy2 yy2Var = new yy2();
            yy2Var.f415633d = iO2;
            this.f173407d = new GeneralControlWrapper(yy2Var);
        } catch (Exception e17) {
            m2.e("MicroMsg.WebViewPermission", "setHardcodeGeneralCtrl fail, ex = %s", e17.getMessage());
            this.f173407d = null;
        }
        m2.j("MicroMsg.WebViewPermission", "setHardcodeGeneralCtrl, hardcodeGenCtrl = " + this.f173407d, null);
    }

    public void i(Bundle bundle) {
        String string = bundle.getString("jsapi_preverify_commit_url");
        String string2 = bundle.getString("jsapi_preverify_current_url");
        j(bundle, string);
        if (x8.D0(string, string2)) {
            return;
        }
        j(bundle, string2);
    }

    public void j(Bundle bundle, String str) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("jsapi_preverify_fun_list");
        String strA = c9.a(str);
        Object[] objArr = new Object[1];
        boolean z16 = x8.f182599a;
        if (strA == null) {
            strA = "";
        }
        objArr[0] = URLEncoder.encode(c9.a(strA));
        String str2 = String.format("preverify://url=%s", objArr);
        HashMap map = (HashMap) this.f173405b;
        if (!map.containsKey(str2)) {
            map.put(str2, new HashMap());
        }
        HashMap map2 = (HashMap) map.get(str2);
        Iterator<String> it = stringArrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            try {
                ik6 ik6Var = new ik6();
                ik6Var.parseFrom(bundle.getByteArray(next));
                int i16 = ik6Var.f401683e;
                if (i16 == 0 || i16 == 2) {
                    m2.s("MicroMsg.WebViewPermission", "skip update control bytes by preverify, %s, %d, %d", next, Integer.valueOf(i16), Integer.valueOf(ik6Var.f401684f));
                } else {
                    map2.put(next, ik6Var);
                    m2.j("MicroMsg.WebViewPermission", "update control bytes by preverify, %s, %d, %d", next, Integer.valueOf(ik6Var.f401683e), Integer.valueOf(ik6Var.f401684f));
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WebViewPermission", e16, "parse preverify info", new Object[0]);
            }
        }
    }
}
