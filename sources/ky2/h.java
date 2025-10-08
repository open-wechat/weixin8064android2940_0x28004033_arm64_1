package ky2;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;

/* loaded from: classes11.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f294563a = new Handler(Looper.getMainLooper());

    public h(Context context, g gVar, long j16) {
        Boolean bool;
        try {
            bool = (Boolean) PowerManager.class.getMethod("isScreenOn", new Class[0]).invoke((PowerManager) context.getSystemService("power"), new Object[0]);
        } catch (Exception unused) {
            bool = null;
        }
        ShareTinkerLog.v("Tinker.ScreenOffRetryPatch", "try post ScreenOffRetryPatch delay time: %d, screen: %b", Long.valueOf(j16), bool);
        IntentFilter intentFilter = new IntentFilter();
        e eVar = new e(this, gVar);
        if (bool == null || bool.booleanValue()) {
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
        } else {
            ShareTinkerLog.v("Tinker.ScreenOffRetryPatch", "screen is just off now, we can send message directly", new Object[0]);
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            this.f294563a.postDelayed(eVar, j16);
        }
        context.registerReceiver(new f(this, eVar, j16), intentFilter);
    }
}
