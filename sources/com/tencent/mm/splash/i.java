package com.tencent.mm.splash;

import android.content.pm.PackageManager;

/* loaded from: classes11.dex */
public class i implements v {
    @Override // com.tencent.mm.splash.v
    public void a() throws PackageManager.NameNotFoundException {
        j.d("WxSplash.Splash", "told me done.", new Object[0]);
        j.a();
    }

    @Override // com.tencent.mm.splash.v
    public void b() {
        j.f183166j = true;
        if (j.f183166j) {
            j.d("WxSplash.Splash", "pending early replay %s", Boolean.valueOf(j.f183166j));
            j.g();
        }
    }
}
