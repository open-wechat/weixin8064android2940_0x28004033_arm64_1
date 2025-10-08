package ky2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;

/* loaded from: classes11.dex */
public class f extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ Runnable f294560a;

    /* renamed from: b */
    public final /* synthetic */ long f294561b;

    /* renamed from: c */
    public final /* synthetic */ h f294562c;

    public f(h hVar, Runnable runnable, long j16) {
        this.f294562c = hVar;
        this.f294560a = runnable;
        this.f294561b = j16;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zEquals = "android.intent.action.SCREEN_OFF".equals(intent == null ? "" : intent.getAction());
        Runnable runnable = this.f294560a;
        h hVar = this.f294562c;
        if (zEquals) {
            ShareTinkerLog.v("Tinker.ScreenOffRetryPatch", "ScreenOffRetryPatch screen off now, send message now", new Object[0]);
            hVar.f294563a.postDelayed(runnable, this.f294561b);
        } else {
            ShareTinkerLog.v("Tinker.ScreenOffRetryPatch", "ScreenOffRetryPatch screen on, remove pending runnable and receive", new Object[0]);
            hVar.f294563a.removeCallbacks(runnable);
            try {
                context.unregisterReceiver(this);
            } catch (Throwable unused) {
            }
        }
    }
}
