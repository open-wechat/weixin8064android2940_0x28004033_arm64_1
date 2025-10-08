package qb2;

import android.content.Intent;

/* loaded from: classes6.dex */
public final class ud implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f335003d;

    public ud(Intent intent) {
        this.f335003d = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Intent intent = this.f335003d;
        if (intent != null) {
            com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("live_exception_monitor");
            if (kotlin.jvm.internal.o.b("android.intent.action.SCREEN_ON", intent.getAction())) {
                r4VarM.putBoolean("PARAM_IS_SCREEN_OFF", false);
            } else if (kotlin.jvm.internal.o.b("android.intent.action.SCREEN_OFF", intent.getAction())) {
                r4VarM.putBoolean("PARAM_IS_SCREEN_OFF", true);
            }
        }
    }
}
