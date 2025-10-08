package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes.dex */
public class q5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f175226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f175228f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f175229g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f175230h;

    public q5(y0 y0Var, Boolean bool, String str, Intent intent, int i16) {
        this.f175230h = y0Var;
        this.f175226d = bool;
        this.f175227e = str;
        this.f175228f = intent;
        this.f175229g = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        Boolean bool = this.f175226d;
        j jVar = j.f175074a;
        Intent intent = this.f175228f;
        y0 y0Var = this.f175230h;
        if (itemId == 1) {
            if (rg0.j1.a()) {
                y0Var.n5(this.f175227e, intent, 14, "image");
                return;
            } else {
                jVar.b(this.f175230h, 14, false, true, bool.booleanValue());
                return;
            }
        }
        if (itemId != 2) {
            return;
        }
        if (rg0.j1.a()) {
            y0Var.m5(intent, 14);
        } else {
            jVar.a(this.f175230h, 14, false, true, this.f175229g, bool.booleanValue());
        }
    }
}
