package rs4;

import android.app.NotificationManager;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.y9;

/* loaded from: classes11.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f349333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f349334e;

    public u0(x0 x0Var, int i16) {
        this.f349334e = x0Var;
        this.f349333d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f349334e;
        ((NotificationManager) x0Var.A.getSystemService("notification")).cancel(99);
        if (this.f349333d == 2 && x0Var.f349342d == 1) {
            Intent intent = new Intent();
            intent.setAction("com.tencent.mm.sandbox.updater.intent.ACTION_EXIT_APP");
            intent.setPackage(a3.f181961b);
            x0Var.A.sendBroadcast(intent, y9.a());
        }
    }
}
