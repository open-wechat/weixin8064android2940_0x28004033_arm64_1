package dv0;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f216324a;

    public g1(Context context, f1 f1Var, boolean z16) {
        Boolean bool = null;
        this.f216324a = null;
        try {
            Boolean bool2 = (Boolean) PowerManager.class.getMethod("isScreenOn", new Class[0]).invoke((PowerManager) context.getSystemService("power"), new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenState", "reflectScreenOn: byReflect:%s isScreenOn:%s", bool2, this.f216324a);
            bool = bool2;
        } catch (Exception e16) {
            ql3.f.INSTANCE.idkeyStat(99, 154L, 1L, false);
            Boolean bool3 = this.f216324a;
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ScreenState", "reflectScreenOn invoke ERROR use isScreenOn:%s e:%s", bool3, c4.c(e16));
        }
        this.f216324a = bool;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.registerReceiver(new e1(this, f1Var, z16), intentFilter);
    }
}
