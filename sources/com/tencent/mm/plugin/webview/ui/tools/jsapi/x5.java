package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes.dex */
public class x5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f175412d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f175413e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175414f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175415g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f175416h;

    public x5(y0 y0Var, String str, Intent intent, String str2, gj4.y2 y2Var) {
        this.f175416h = y0Var;
        this.f175412d = str;
        this.f175413e = intent;
        this.f175414f = str2;
        this.f175415g = y2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        Intent intent = this.f175413e;
        y0 y0Var = this.f175416h;
        if (itemId == 1) {
            y0Var.n5(this.f175412d, intent, 47, this.f175414f);
            return;
        }
        if (itemId != 2) {
            return;
        }
        gj4.y2 y2Var = this.f175415g;
        y0Var.K = y2Var.f247333a.containsKey("liteAppUuid");
        String str = (String) y2Var.f247333a.get("liteAppUuid");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        intent.putExtra("liteAppUuid", str);
        y0Var.m5(intent, 47);
    }
}
