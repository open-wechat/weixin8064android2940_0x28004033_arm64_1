package e12;

import android.text.TextUtils;
import com.google.firebase.iid.FirebaseInstanceId;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import rd5.t0;

/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f217695a = oh5.h.a(c.f217692d);

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f217696b = oh5.h.a(d.f217693d);

    /* renamed from: c, reason: collision with root package name */
    public static final e f217697c = new e();

    public static final boolean a() {
        try {
            m2.j("MicroMsg.FCM.FcmTokenManager", "deleteInstanceId", null);
            FirebaseInstanceId firebaseInstanceIdB = FirebaseInstanceId.b();
            o.d(firebaseInstanceIdB);
            firebaseInstanceIdB.a();
            return true;
        } catch (Exception e16) {
            m2.j("MicroMsg.FCM.FcmTokenManager", "deleteInstanceId err: " + e16, null);
            return false;
        }
    }

    public static final String b() {
        String string = r4.G().getString("fcm_curr_reg_token", "");
        o.d(string);
        return string;
    }

    public static final void c(String token) {
        o.g(token, "token");
        m2.j("MicroMsg.FCM.FcmTokenManager", "storeCurrRegFcmToken ".concat(token), null);
        if (TextUtils.isEmpty(token)) {
            m2.s("MicroMsg.FCM.FcmTokenManager", "skip: token is empty", null);
            return;
        }
        ((t0) t0.f344539d).A("MicroMsg.FCM.FcmTokenManager");
        r4.G().putString("fcm_curr_reg_token", token);
        r4.G().putLong("fcm_curr_reg_time", System.currentTimeMillis());
    }
}
