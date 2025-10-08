package dv0;

import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mmkv.MMKV;
import java.util.Arrays;
import tq4.ci;

/* loaded from: classes11.dex */
public final class d2 {
    public d2(kotlin.jvm.internal.i iVar) {
    }

    public final byte[] a() {
        boolean zQ = a3.q();
        String strC = c();
        byte[] bArr = e2.f216295e;
        if (bArr != null && zQ) {
            return bArr;
        }
        if (a3.s()) {
            return x8.h(a3.f181960a.getSharedPreferences("notify_sync_pref", 4).getString("notify_sync_key_keybuf", ""));
        }
        Object objL = rg0.j1.u().d().l(8195, "");
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.String");
        byte[] bArrH = x8.h((String) objL);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncKeyKV", "getSyncKeyBuf uin:%s buffer:%s ", strC, ci.d(bArrH));
        e2.f216295e = bArrH;
        return bArrH;
    }

    public final MMKV b() {
        StackTraceElement stackTraceElement;
        String strJ = rg0.j1.b().j();
        kotlin.jvm.internal.o.f(strJ, "getUinString(...)");
        if (e2.f216294d == null) {
            e2.f216294d = MMKV.mmkvWithID("SyncMMKV_".concat(strJ), 2);
        }
        MMKV mmkv = e2.f216294d;
        kotlin.jvm.internal.o.d(mmkv);
        if (mmkv.totalSize() > 4194304) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SyncKeyKV", "mmkvOverSize: " + (mmkv.totalSize() / 1024) + "KB", null);
            if (nl.k.j(nl.k.f312567p1, null, 1, null)) {
                synchronized (mmkv) {
                    if (!e2.f216292b) {
                        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                        kotlin.jvm.internal.o.f(stackTrace, "getStackTrace(...)");
                        int length = stackTrace.length;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= length) {
                                stackTraceElement = null;
                                break;
                            }
                            stackTraceElement = stackTrace[i16];
                            kotlin.jvm.internal.o.f(stackTraceElement.getClassName(), "getClassName(...)");
                            if (!wk5.n0.y(r8, e2.class.getName(), false)) {
                                break;
                            }
                            i16++;
                        }
                        ((rd5.t0) rd5.t0.f344539d).g(new c2(mmkv, stackTraceElement != null ? stackTraceElement.toString() : null));
                    }
                }
            }
        }
        return mmkv;
    }

    public final String c() {
        if (a3.q()) {
            String strJ = rg0.j1.b().j();
            kotlin.jvm.internal.o.d(strJ);
            return strJ;
        }
        if (a3.s()) {
            String string = new rj.v(u2.c().f67861n.f67779n).toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        throw new IllegalThreadStateException("invoke must main process current processName:" + com.tencent.mm.app.z.f51272c);
    }

    public final void d(byte[] bArr, boolean z16) {
        String strC = c();
        if (Arrays.equals(bArr, e2.f216295e)) {
            return;
        }
        String strL = x8.l(bArr);
        if (a3.q()) {
            rg0.j1.u().d().w(8195, strL);
        }
        e2.f216295e = bArr;
        a3.f181960a.getSharedPreferences("notify_sync_pref", 4).edit().putString("notify_sync_key_keybuf", strL).commit();
        if (z16) {
            rg0.j1.u().d().b(bArr == null ? 5 : 4, rg0.j1.u().d(), 8195);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SyncKeyKV", "setSyncKeyBuf uin:%s buffer:%s ", strC, ci.d(bArr));
    }
}
