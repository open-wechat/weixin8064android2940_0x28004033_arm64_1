package e12;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.c9;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.o;
import oh5.n;
import rg0.j1;
import wq4.z6;

/* loaded from: classes10.dex */
public class b implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public static b f217689e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f217690f;

    /* renamed from: d, reason: collision with root package name */
    public final Context f217691d;

    public b(Context context) {
        this.f217691d = context;
    }

    public static b b() {
        b bVar = f217689e;
        if (bVar != null) {
            return bVar;
        }
        synchronized (b.class) {
            b bVar2 = f217689e;
            if (bVar2 != null) {
                return bVar2;
            }
            Context context = a3.f181960a;
            if (context == null) {
                m2.e("MicroMsg.FCM.FcmRegister", "FCM appcontext null", null);
                return null;
            }
            b bVar3 = new b(context);
            f217689e = bVar3;
            return bVar3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e12.b.a():void");
    }

    public void c(String newToken) {
        m2.j("MicroMsg.FCM.FcmRegister", "register token to svr", null);
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(901L, 11L, 1L, false);
        if (x8.K0(newToken)) {
            fVar.idkeyStat(901L, 13L, 1L, false);
            m2.e("MicroMsg.FCM.FcmRegister", "token is null, fail reg", null);
            return;
        }
        oh5.g gVar = f.f217695a;
        o.g(newToken, "newToken");
        String strB = f.b();
        oh5.g gVar2 = f.f217695a;
        long j16 = r4.G().getLong("fcm_curr_reg_time", 0L);
        boolean z16 = !o.b(newToken, strB);
        if (j16 > 0 && !TextUtils.isEmpty(strB)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j16;
            m2.j("MicroMsg.FCM.FcmTokenManager", "onFcmTokenRefresh: " + strB + ">>" + newToken + ", durationMs=" + jCurrentTimeMillis, null);
            if (((Boolean) ((n) f.f217696b).getValue()).booleanValue()) {
                Throwable th6 = new Throwable();
                String[] strArr = new String[3];
                strArr[0] = "FcmTokenRefresh";
                strArr[1] = z16 ? "1" : "0";
                strArr[2] = String.valueOf(TimeUnit.MILLISECONDS.toMinutes(jCurrentTimeMillis));
                zn.a.a(10000, "CompatProfiler", th6, null, strArr);
            }
        }
        if (!z16) {
            fVar.idkeyStat(901L, 12L, 1L, false);
            m2.s("MicroMsg.FCM.FcmRegister", "have registered yet.", null);
            return;
        }
        g gVar3 = new g(newToken);
        j1.i();
        j1.n().f345592b.a(216, this);
        j1.i();
        j1.n().f345592b.g(gVar3);
        fVar.idkeyStat(901L, 14L, 1L, false);
    }

    public void d(String str) {
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(901L, 18L, 1L, false);
        if (x8.K0(str)) {
            fVar.idkeyStat(901L, 19L, 1L, false);
            m2.s("MicroMsg.FCM.FcmRegister", "unreg fail, token is null", null);
            return;
        }
        oh5.g gVar = f.f217695a;
        m2.j("MicroMsg.FCM.FcmTokenManager", "clearCurrRegFcmToken", null);
        r4.G().remove("fcm_curr_reg_token");
        r4.G().remove("fcm_curr_reg_time");
        h hVar = new h(str);
        j1.i();
        j1.n().f345592b.a(c9.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.g(hVar);
        fVar.idkeyStat(901L, 21L, 1L, false);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var == null) {
            return;
        }
        if (n1Var instanceof g) {
            j1.i();
            g gVar = (g) n1Var;
            j1.n().f345592b.a(216, this);
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.FCM.FcmRegister", "NetSceneFcmReg success.", null);
                ql3.f.INSTANCE.idkeyStat(901L, 16L, 1L, false);
            } else {
                m2.j("MicroMsg.FCM.FcmRegister", "NetSceneFcmReg faild.", null);
                ql3.f.INSTANCE.idkeyStat(901L, 17L, 1L, false);
            }
            f.c(((z6) gVar.f217698d.f66620a.f66594a).f415756d);
            return;
        }
        if (n1Var instanceof h) {
            j1.i();
            j1.n().f345592b.a(c9.CTRL_INDEX, this);
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.FCM.FcmRegister", "NetSceneFcmUnreg success.", null);
                ql3.f.INSTANCE.idkeyStat(901L, 23L, 1L, false);
            } else {
                m2.e("MicroMsg.FCM.FcmRegister", "NetSceneFcmUnreg faild.", null);
                ql3.f.INSTANCE.idkeyStat(901L, 24L, 1L, false);
            }
            oh5.g gVar2 = f.f217695a;
            m2.j("MicroMsg.FCM.FcmTokenManager", "clearCurrRegFcmToken", null);
            r4.G().remove("fcm_curr_reg_token");
            r4.G().remove("fcm_curr_reg_time");
        }
    }
}
