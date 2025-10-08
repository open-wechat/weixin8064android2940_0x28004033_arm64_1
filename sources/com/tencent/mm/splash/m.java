package com.tencent.mm.splash;

import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes11.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SplashActivity f183180d;

    public m(SplashActivity splashActivity) {
        this.f183180d = splashActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        SplashActivity splashActivity = this.f183180d;
        splashActivity.finish();
        int i16 = SplashActivity.f183142h;
        splashActivity.getClass();
        if (j.f183170n == null || !oj.S()) {
            splashActivity.overridePendingTransition(R.anim.eo, R.anim.en);
        } else {
            splashActivity.overridePendingTransition(R.anim.eo, R.anim.eo);
        }
    }
}
