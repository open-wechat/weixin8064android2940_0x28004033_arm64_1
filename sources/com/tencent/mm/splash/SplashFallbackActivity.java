package com.tencent.mm.splash;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.hellhoundlib.activities.HellActivity;

/* loaded from: classes10.dex */
public class SplashFallbackActivity extends HellActivity {

    /* renamed from: f */
    public static final /* synthetic */ int f183147f = 0;

    /* renamed from: d */
    public Handler f183148d;

    /* renamed from: e */
    public final Runnable f183149e = new o(this);

    @Override // android.app.Activity
    public void onBackPressed() {
        j.d("MicroMsg.FallbackSplash", "block onBackPressed", new Object[0]);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j.d("MicroMsg.FallbackSplash", "onCreate", new Object[0]);
        HandlerThread handlerThread = new HandlerThread("splash-activity");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f183148d = handler;
        handler.postDelayed(this.f183149e, 100L);
    }
}
