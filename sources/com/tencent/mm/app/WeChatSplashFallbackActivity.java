package com.tencent.mm.app;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.splash.SplashFallbackActivity;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public class WeChatSplashFallbackActivity extends SplashFallbackActivity {
    @Override // com.tencent.mm.splash.SplashFallbackActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.d_7);
        if (com.tencent.mm.splash.j.b()) {
            return;
        }
        ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
        gl0.s3.a(oj.C());
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setVisible(false);
        overridePendingTransition(0, 0);
    }
}
