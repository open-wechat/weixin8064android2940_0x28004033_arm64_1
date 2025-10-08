package com.tencent.mm.plugin.webview.permission;

import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes6.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public final JsapiPermissionWrapper f173366a;

    /* renamed from: b, reason: collision with root package name */
    public final GeneralControlWrapper f173367b;

    public i(JsapiPermissionWrapper jsapiPermissionWrapper, GeneralControlWrapper generalControlWrapper) {
        this.f173366a = jsapiPermissionWrapper;
        this.f173367b = generalControlWrapper;
    }

    public String toString() {
        return "Permission: jsPerm = " + this.f173366a + ", genCtrl = " + this.f173367b;
    }
}
