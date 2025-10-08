package com.tencent.mm.plugin.webview.luggage;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes6.dex */
public class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f172130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e3 f172131e;

    public d3(e3 e3Var, Bundle bundle) {
        this.f172131e = e3Var;
        this.f172130d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        vz1.n3 n3Var = (vz1.n3) bv4.n0.c(vz1.n3.class);
        int i16 = this.f172130d.getInt("fav_simple_img_result");
        w3 w3Var = this.f172131e.f172173d.f172178a;
        Activity activity = (Activity) w3Var.f172637j.f443406d;
        com.tencent.mm.ui.widget.snackbar.g gVar = w3Var.f172639l;
        ((com.tencent.mm.pluginsdk.model.q1) n3Var).getClass();
        com.tencent.mm.plugin.fav.ui.o1.g(i16, 34, activity, gVar);
    }
}
