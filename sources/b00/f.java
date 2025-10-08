package b00;

import android.content.Context;
import android.text.TextUtils;
import bv4.w;
import com.tencent.mm.plugin.fcm.WCFirebaseMessagingService;
import com.tencent.mm.sdk.platformtools.m2;
import e12.b$$a;
import java.util.LinkedList;
import java.util.concurrent.Future;
import rd5.t0;
import rd5.u0;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public class f extends w {

    /* renamed from: d */
    public final Future[] f10517d = {null};

    /* renamed from: e */
    public boolean f10518e = false;

    public final boolean aa() {
        if (!j1.a()) {
            m2.s("MicroMsg.FCM.FCMFeatureService", "accout not ready", null);
            return false;
        }
        synchronized (this.f10517d) {
            if (this.f10518e) {
                m2.s("MicroMsg.FCM.FCMFeatureService", "handleLogin skip, already load fcm", null);
            } else {
                e12.b bVarB = e12.b.b();
                m2.j("MicroMsg.FCM.FCMFeatureService", "handleLogin, fcmRegister=".concat(bVarB == null ? "null" : "not null"), null);
                if (bVarB != null) {
                    bVarB.a();
                    this.f10518e = true;
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean da() {
        e12.b bVarB = e12.b.b();
        if (bVarB == null) {
            return false;
        }
        boolean z16 = !TextUtils.isEmpty(e12.f.b());
        m2.j("MicroMsg.FCM.FcmRegister", "FCM onLogout. isRegToSvr:" + z16, null);
        ((LinkedList) WCFirebaseMessagingService.f95982n).clear();
        ((t0) t0.f344539d).g(new b$$a());
        if (z16) {
            bVarB.d(e12.f.b());
        } else {
            ql3.f.INSTANCE.idkeyStat(901L, 20L, 1L, false);
        }
        return true;
    }

    public final boolean fa() {
        synchronized (this.f10517d) {
            Future future = this.f10517d[0];
            if (future == null) {
                m2.e("MicroMsg.FCM.FCMFeatureService", "[-] loadFCMRes is null.", null);
                return false;
            }
            try {
                return ((Boolean) future.get()).booleanValue();
            } catch (Throwable th6) {
                m2.n("MicroMsg.FCM.FCMFeatureService", th6, "[-] Fail to get loadFCM flag.", new Object[0]);
                return false;
            }
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        if (fa()) {
            aa();
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        if (fa()) {
            da();
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        synchronized (this.f10517d) {
            Future[] futureArr = this.f10517d;
            if (futureArr[0] == null) {
                u0 u0Var = t0.f344539d;
                e eVar = new e(this);
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                futureArr[0] = t0Var.l(eVar, 0L);
            }
        }
    }
}
