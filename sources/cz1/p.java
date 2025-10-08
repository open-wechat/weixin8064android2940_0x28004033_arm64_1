package cz1;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class p {

    /* renamed from: b, reason: collision with root package name */
    public static p f207022b;

    /* renamed from: a, reason: collision with root package name */
    public Context f207023a = null;

    public static void a(String str, int i16, int i17) {
        g0.INSTANCE.c(14869, str, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public static p b() {
        p pVar;
        p pVar2 = f207022b;
        if (pVar2 != null) {
            return pVar2;
        }
        synchronized (p.class) {
            if (f207022b == null) {
                f207022b = new p();
            }
            pVar = f207022b;
        }
        return pVar;
    }

    public static void c(String str, int i16, int i17) {
        g0.INSTANCE.c(14868, str, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public final o d(i iVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        o oVar = (o) new l(this, 5000L, new o(true), true, iVar).a(new q3(Looper.getMainLooper()));
        Object[] objArr = new Object[2];
        objArr[0] = oVar != null ? oVar.toString() : "null";
        objArr[1] = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        m2.j("MicroMsg.ExtQrCodeHandler", "hy: resolved qrcode: %s, using: %d ms", objArr);
        return oVar;
    }
}
