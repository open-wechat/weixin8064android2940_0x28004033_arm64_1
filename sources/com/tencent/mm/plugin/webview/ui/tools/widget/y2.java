package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f177437d;

    /* renamed from: e */
    public final /* synthetic */ o3 f177438e;

    public y2(o3 o3Var, Bundle bundle) {
        this.f177438e = o3Var;
        this.f177437d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        o3 o3Var = this.f177438e;
        if (o3Var.f177313f.f177374g != null) {
            o3Var.f177313f.f177374g.V(this.f177437d.getString("webview_network_type"));
        }
    }
}
