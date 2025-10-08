package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public class n5 extends p {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f175177b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.stub.z0 f175178c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175179d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JsapiPermissionWrapper f175180e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175181f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175182g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f175183h;

    public n5(y0 y0Var, String str, com.tencent.mm.plugin.webview.stub.z0 z0Var, String str2, JsapiPermissionWrapper jsapiPermissionWrapper, String str3, gj4.y2 y2Var) {
        this.f175183h = y0Var;
        this.f175177b = str;
        this.f175178c = z0Var;
        this.f175179d = str2;
        this.f175180e = jsapiPermissionWrapper;
        this.f175181f = str3;
        this.f175182g = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.p, com.tencent.mm.plugin.webview.ui.tools.jsapi.n
    public void a(String str) {
        com.tencent.mm.plugin.webview.stub.z0 z0Var;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (z0Var = this.f175178c) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("key_bag_icon", str);
        try {
            z0Var.callback(72, bundle);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "withExtInfo remote ex, %s", e16.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b7  */
    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.tencent.mm.plugin.webview.ui.tools.jsapi.m r20, java.lang.String r21, java.util.LinkedList r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.n5.b(com.tencent.mm.plugin.webview.ui.tools.jsapi.m, java.lang.String, java.util.LinkedList, int, int):void");
    }
}
