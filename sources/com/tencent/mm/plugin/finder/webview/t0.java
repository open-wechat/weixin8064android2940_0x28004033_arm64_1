package com.tencent.mm.plugin.finder.webview;

import android.app.Activity;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.pluginsdk.model.q1;
import com.tencent.mm.pluginsdk.ui.tools.b9;
import com.tencent.mm.sdk.platformtools.m2;
import vz1.n3;

/* loaded from: classes6.dex */
public class t0 implements b9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f128731a;

    public t0(n1 n1Var) {
        this.f128731a = n1Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.b9
    public void a(String str) {
        n1 n1Var = this.f128731a;
        if (n1Var.h()) {
            return;
        }
        try {
            n3 n3Var = (n3) bv4.n0.c(n3.class);
            int iRf = n1Var.f().getInvoke().rf(str);
            Activity activity = (Activity) n1Var.c();
            v0 v0Var = new v0(n1Var);
            ((q1) n3Var).getClass();
            o1.g(iRf, 34, activity, v0Var);
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewLongClickHelper", "favoriteUrl fail, ex = " + e16.getMessage(), null);
        }
    }
}
