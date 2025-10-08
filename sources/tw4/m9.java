package tw4;

import android.content.Intent;
import android.os.Process;

/* loaded from: classes9.dex */
public abstract class m9 {

    /* renamed from: a, reason: collision with root package name */
    public static int f367730a = -1;

    public static void a(boolean z16, Intent intent) {
        boolean z17 = f367730a != z16;
        f367730a = z16 ? 1 : 0;
        if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UIStatusUtil", "isRealSend = false,just return!", null);
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        intent.setAction(z16 ? "com.tencent.mm.ui.ACTION_ACTIVE" : "com.tencent.mm.ui.ACTION_DEACTIVE");
        intent.putExtra("_application_context_process_", com.tencent.mm.app.z.f51272c);
        intent.putExtra("process_id", Process.myPid());
        intent.putExtra("process_is_mm", com.tencent.mm.sdk.platformtools.a3.q());
        intent.setPackage(com.tencent.mm.sdk.platformtools.a3.f181961b);
        com.tencent.mm.sdk.platformtools.a3.f181960a.sendBroadcast(intent, com.tencent.mm.sdk.platformtools.y9.a());
    }
}
