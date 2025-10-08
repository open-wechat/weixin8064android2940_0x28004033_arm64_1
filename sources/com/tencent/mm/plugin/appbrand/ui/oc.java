package com.tencent.mm.plugin.appbrand.ui;

import android.view.KeyEvent;

/* loaded from: classes8.dex */
public final class oc extends com.tencent.mm.plugin.appbrand.ec {

    /* renamed from: c */
    public final /* synthetic */ sc f84676c;

    public oc(sc scVar) {
        this.f84676c = scVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ec
    public boolean a(KeyEvent keyEvent) {
        com.tencent.mm.plugin.appbrand.k6 runtime = this.f84676c.getRuntime();
        boolean z16 = false;
        if (runtime == null) {
            return false;
        }
        if (keyEvent != null && 1 == keyEvent.getAction()) {
            z16 = true;
        }
        if (z16) {
            if (runtime.o0()) {
                nc ncVar = new nc(this.f84676c);
                String str = runtime.f70470m;
                kotlin.jvm.internal.o.f(str, "getAppId(...)");
                je.k kVar = new je.k(str);
                ncVar.invoke(kVar);
                runtime.M.a(kVar);
                runtime.n();
            } else {
                runtime.O();
            }
        }
        return true;
    }
}
