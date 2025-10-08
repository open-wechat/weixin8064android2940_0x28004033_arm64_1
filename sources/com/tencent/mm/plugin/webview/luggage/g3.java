package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public class g3 implements vk4.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w3 f172182a;

    public g3(w3 w3Var) {
        this.f172182a = w3Var;
    }

    @Override // vk4.r
    public void a(String str) {
        w3 w3Var = this.f172182a;
        w3Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        bundle.putString("img_path", str);
        bundle.putInt("x_down", w3Var.f172637j.f172162x0);
        bundle.putInt("y_down", w3Var.f172637j.f172164y0);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, LuggageWebViewLongClickHelper$QBarLogicTask.class, new h3(w3Var, str));
    }
}
