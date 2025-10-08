package com.tencent.mm.plugin.webview.permission;

import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes6.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final JsapiPermissionWrapper f173402a;

    /* renamed from: b, reason: collision with root package name */
    public final GeneralControlWrapper f173403b;

    public t(JsapiPermissionWrapper jsapiPermissionWrapper, GeneralControlWrapper generalControlWrapper) {
        this.f173402a = jsapiPermissionWrapper;
        this.f173403b = generalControlWrapper;
    }

    public String toString() {
        return "Permission: jsPerm = " + this.f173402a + ", genCtrl = " + this.f173403b;
    }
}
