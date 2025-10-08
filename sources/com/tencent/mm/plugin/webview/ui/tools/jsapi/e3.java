package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import android.graphics.Color;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class e3 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f174965a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174966b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f174967c;

    public e3(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f174967c = y0Var;
        this.f174965a = str;
        this.f174966b = y2Var;
    }

    @Override // i40.f0
    public void fail() {
        int color;
        y0 y0Var = this.f174967c;
        y0Var.getClass();
        String str = this.f174965a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenGameUrlWithExtraWebView, url is null", null);
            y0Var.j5(y0Var.f175433e, "openGameUrlWithExtraWebView:fail", null);
            return;
        }
        String str2 = (String) y0Var.f175433e.f247333a.get("statusBarColor");
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            color = 0;
        } else {
            try {
                color = Color.parseColor(str2);
            } catch (IllegalArgumentException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "doOpenGameUrlWithExtraWebView: " + e16.getMessage(), null);
                y0Var.j5(y0Var.f175433e, "openGameUrlWithExtraWebView:fail_invalid_color", null);
                return;
            }
        }
        String str3 = (String) y0Var.f175433e.f247333a.get("statusBarStyle");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("customize_status_bar_color", color);
        intent.putExtra("status_bar_style", str3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenGameUrlWithExtraWebView, time: " + System.currentTimeMillis(), null);
        intent.putExtra("start_time", System.currentTimeMillis());
        intent.putExtra("start_activity_time", System.currentTimeMillis());
        com.tencent.mm.plugin.webview.ui.tools.z0.e(intent.getExtras(), "webview", ".ui.tools.WebViewUI", y0Var.f175455x, new f3(y0Var, intent));
        y0Var.j5(y0Var.f175433e, "openGameUrlWithExtraWebView:ok", null);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doOpenGameUrlWithExtraWebView openInLiteApp success.", null);
        Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
        String strA = ec0.i.a(this.f174965a);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(strA);
            com.tencent.mm.plugin.wepkg.version.f.a(linkedList, 4);
        }
        this.f174967c.j5(this.f174966b, "openGameUrlWithExtraWebView:ok", null);
    }
}
