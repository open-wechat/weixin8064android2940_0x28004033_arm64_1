package com.tencent.mm.plugin.webview.permission;

import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import wq4.yy2;
import yy0.o1;

/* loaded from: classes6.dex */
public class j {

    /* renamed from: b, reason: collision with root package name */
    public JsapiPermissionWrapper f173369b;

    /* renamed from: c, reason: collision with root package name */
    public GeneralControlWrapper f173370c;

    /* renamed from: a, reason: collision with root package name */
    public final Map f173368a = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final JsapiPermissionWrapper f173371d = new JsapiPermissionWrapper(2);

    /* renamed from: e, reason: collision with root package name */
    public final GeneralControlWrapper f173372e = GeneralControlWrapper.f181711f;

    public j(JsapiPermissionWrapper jsapiPermissionWrapper, GeneralControlWrapper generalControlWrapper) {
        int iO;
        this.f173369b = jsapiPermissionWrapper;
        String str = o1.f440463m;
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeJsPermission, Test.jsapiPermission is null", null);
        } else {
            try {
                iO = x8.O(o1.f440463m, 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeJsPermission, parse jsapi fail, ex = " + e16.getMessage(), null);
                this.f173369b = null;
            }
            if (iO < 0) {
                m2.s("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeJsPermission, Test.jsapiPermission wrong", null);
            } else {
                this.f173369b = new JsapiPermissionWrapper(iO);
                m2.j("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeJsPermission, hardcodeJsPerm = " + this.f173369b, null);
            }
        }
        this.f173370c = generalControlWrapper;
        String str2 = o1.f440464n;
        if (str2 == null || str2.length() == 0) {
            m2.j("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeGeneralCtrl, Test.generalCtrl is null", null);
        } else {
            try {
                int iO2 = x8.O(o1.f440464n, 0);
                m2.j("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeGeneralCtrl, permission = %d", Integer.valueOf(iO2));
                yy2 yy2Var = new yy2();
                yy2Var.f415633d = iO2;
                this.f173370c = new GeneralControlWrapper(yy2Var);
            } catch (Exception e17) {
                m2.e("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeGeneralCtrl fail, ex = %s", e17.getMessage());
                this.f173370c = null;
            }
            m2.j("MicroMsg.LuggageGetA8KeyPermission", "setHardcodeGeneralCtrl, hardcodeGenCtrl = " + this.f173370c, null);
        }
        m2.j("MicroMsg.LuggageGetA8KeyPermission", "hardcodeJsPerm = " + jsapiPermissionWrapper + ", hardcodeGenCtrl = " + generalControlWrapper, null);
    }

    public final String a(String str) {
        int iIndexOf = str.indexOf("#");
        return iIndexOf < 0 ? str : str.substring(0, iIndexOf);
    }

    public boolean b(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.LuggageGetA8KeyPermission", "has fail, url is null", null);
            return false;
        }
        i iVar = (i) ((HashMap) this.f173368a).get(a(str));
        return (iVar == null || iVar.f173366a == this.f173371d || iVar.f173367b == this.f173372e) ? false : true;
    }

    public void c(String str, JsapiPermissionWrapper jsapiPermissionWrapper, GeneralControlWrapper generalControlWrapper) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.LuggageGetA8KeyPermission", "update fail, url is null", null);
            return;
        }
        String strA = a(str);
        if (jsapiPermissionWrapper == null) {
            jsapiPermissionWrapper = this.f173371d;
        }
        if (generalControlWrapper == null) {
            generalControlWrapper = this.f173372e;
        }
        m2.j("MicroMsg.LuggageGetA8KeyPermission", "edw update, jsPerm = " + jsapiPermissionWrapper + ", genCtrl = " + generalControlWrapper + ", url = " + strA, null);
        ((HashMap) this.f173368a).put(strA, new i(jsapiPermissionWrapper, generalControlWrapper));
    }
}
