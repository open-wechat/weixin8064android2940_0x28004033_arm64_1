package com.tencent.mm.plugin.game.luggage.page;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f131475e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f131476f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f131477g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f131478h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f131479i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ x0 f131480m;

    public g0(x0 x0Var, String str, String str2, int i16, int i17, int i18, int i19) {
        this.f131480m = x0Var;
        this.f131474d = str;
        this.f131475e = str2;
        this.f131476f = i16;
        this.f131477g = i17;
        this.f131478h = i18;
        this.f131479i = i19;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f131480m;
        x0Var.M.post(new com.tencent.mm.plugin.webview.luggage.w0(x0Var));
        x0Var.w();
        Bundle bundle = new Bundle();
        bundle.putAll(x0Var.f443453n);
        String str = this.f131474d;
        bundle.putString("rawUrl", str);
        b bVar = new b(x0Var.f443408f, null, bundle);
        ((HashMap) x0Var.K1).put(this.f131475e, bVar);
        FrameLayout frameLayout = x0Var.A;
        View view = bVar.f443450h;
        frameLayout.addView(view, new FrameLayout.LayoutParams(this.f131476f, this.f131477g));
        view.setX(this.f131478h + x0Var.A.getX());
        view.setY(this.f131479i + x0Var.A.getY());
        bVar.f172155t.setVisibility(8);
        bVar.M.post(new com.tencent.mm.plugin.webview.luggage.w0(bVar));
        bVar.b(str, bundle);
    }
}
