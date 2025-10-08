package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.os.Handler;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.p5;

/* loaded from: classes6.dex */
public class k implements ba1.b {
    @Override // ba1.b
    public void a(final Context context, p5 p5Var, String str) {
        final com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        co.a.makeText(context, R.string.f46195oc, 0).show();
        final com.tencent.mm.plugin.appbrand.performance.a aVar = (com.tencent.mm.plugin.appbrand.performance.a) bVar.b(com.tencent.mm.plugin.appbrand.performance.a.class);
        new Handler(com.tencent.mm.plugin.appbrand.performance.i.INST.h().getLooper()).post(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.k$$a
            @Override // java.lang.Runnable
            public final void run() {
                final boolean zB = com.tencent.mm.plugin.appbrand.performance.h.b(bVar.T1(), aVar);
                final Context context2 = context;
                zc1.k0.b(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.k$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        co.a.makeText(context2, zB ? R.string.f46196od : R.string.f46194ob, 0).show();
                    }
                });
            }
        });
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return context.getString(R.string.f46193oa);
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        return com.tencent.mm.plugin.appbrand.performance.h.f(((com.tencent.luggage.sdk.jsapi.component.b) p5Var).T1());
    }
}
