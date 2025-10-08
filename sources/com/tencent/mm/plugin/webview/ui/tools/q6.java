package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ui.widget.MMWebView;
import java.io.IOException;

/* loaded from: classes6.dex */
public class q6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f176619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f176620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f176621f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f176622g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.d f176623h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a6 f176624i;

    public q6(a6 a6Var, Intent intent, boolean z16, String str, String str2, com.tencent.mm.plugin.webview.permission.d dVar) {
        this.f176624i = a6Var;
        this.f176619d = intent;
        this.f176620e = z16;
        this.f176621f = str;
        this.f176622g = str2;
        this.f176623h = dVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a6 a6Var = this.f176624i;
        try {
            com.tencent.mm.vfs.r6 r6VarJ = com.tencent.mm.vfs.r6.j(a6Var.c().getDir("expose", 0));
            r6VarJ.H();
            MMWebView mMWebView = a6Var.c().f173760g;
            Bitmap bitmapA = (mMWebView == null || !mMWebView.isXWalkKernel()) ? com.tencent.mm.sdk.platformtools.o7.a(a6Var.c()) : mMWebView.g();
            String str = r6VarJ.o() + "/screenshot.jpg";
            Intent intent = this.f176619d;
            if (bitmapA != null) {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapA, 75, Bitmap.CompressFormat.JPEG, str, true);
                intent.putExtra("k_webview_img", str);
            }
            if (!this.f176620e) {
                oq4.l.j(a6Var.c(), "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            }
            if (!qy1.d.g().l("clicfg_webview_expose_config_switch_android", false, false, true)) {
                oq4.l.j(a6Var.c(), "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
            bundle.putString("query", "{\"scene\":34}");
            Bundle bundle2 = new Bundle();
            bundle2.putString("k_expose_url", this.f176621f);
            bundle2.putString("k_expose_raw_url", a6Var.c().t7());
            bundle2.putInt("k_expose_web_scene", a6Var.c().C1.k0(this.f176622g));
            bundle2.putString("k_webview_img", str);
            bundle2.putInt("lastGetA8KeyRequestId", this.f176623h.f173336j);
            bundle.putBundle(WxaLiteAppInfo.KEY_EXTRA_DATA, bundle2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewMenuHelper", "open liteapp:wxalited4df4810a40b1d9ddc0cbea44d263fd9,page:", null);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(a6Var.c(), bundle, true, false, new p6(this));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewMenuHelper", "[oneliang]save screen shot to file error, ex = " + e16.getMessage(), null);
        }
    }
}
