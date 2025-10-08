package com.tencent.mm.app;

import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.splash.SplashActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.y9;

/* loaded from: classes11.dex */
public class WeChatSplashActivity extends SplashActivity {
    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return super.getResources();
    }

    @Override // com.tencent.mm.splash.SplashActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MMActivity.initLanguage(getBaseContext());
        if (com.tencent.mm.splash.j.b()) {
            if (Build.VERSION.SDK_INT < 26 || y9.q()) {
                return;
            }
            getWindow().setNavigationBarColor(getResources().getColor(R.color.f35360a1));
            return;
        }
        ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
        gl0.s3.a(oj.C());
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setVisible(false);
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.splash.SplashActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        qo4.l2.f338537c = true;
        super.onPause();
    }
}
