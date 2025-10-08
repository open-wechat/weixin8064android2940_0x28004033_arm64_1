package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f176976d;

    public c3(o3 o3Var, Bundle bundle) {
        this.f176976d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = this.f176976d;
        int i16 = bundle != null ? bundle.getInt("key_image_pos", -1) : -1;
        int i17 = bundle != null ? bundle.getInt("key_webview_id", -1) : -1;
        ((xb0.d4) ((yb0.k3) bv4.n0.c(yb0.k3.class))).getClass();
        hk4.a.f262448a.a(i17, i16);
    }
}
