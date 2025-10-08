package e12;

import android.text.TextUtils;
import com.google.firebase.iid.FirebaseInstanceId;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes10.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public int f217694d;

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.FCM.FcmTokenManager", "pollingTaskForNewFcmToken, loop=" + this.f217694d, null);
        int i16 = this.f217694d;
        if (i16 > 5) {
            return;
        }
        this.f217694d = i16 + 1;
        String strC = FirebaseInstanceId.b().c();
        m2.j("MicroMsg.FCM.FcmTokenManager", "tryRetrieveNewToken: " + strC, null);
        if (TextUtils.isEmpty(strC)) {
            ((t0) t0.f344539d).k(this, TimeUnit.SECONDS.toMillis(10L), "MicroMsg.FCM.FcmTokenManager");
        } else {
            oh5.g gVar = f.f217695a;
            m2.j("MicroMsg.FCM.FcmTokenManager", "registerFcmTokenToServer", null);
            b bVarB = b.b();
            o.d(bVarB);
            bVarB.c(strC);
        }
    }
}
