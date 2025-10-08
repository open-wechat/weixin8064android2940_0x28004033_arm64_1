package kl0;

import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

@cv4.b
/* loaded from: classes9.dex */
public final class q0 extends bv4.w implements vj0.g {

    /* renamed from: d, reason: collision with root package name */
    public f4.d f291282d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f291283e;

    public void aa(Throwable throwable) {
        kotlin.jvm.internal.o.g(throwable, "throwable");
        if (a3.u()) {
            return;
        }
        this.f291282d = new f4.d(Long.valueOf(System.currentTimeMillis()), throwable);
        m2.s("MicroMsg.SdcardRemountingHandler", "handleExternalCacheDirError: " + throwable.getMessage(), null);
        zn.a.a(1, "errGetExtCacheDir", throwable, null, "err", throwable.getMessage());
    }

    public void da() {
        char c16;
        if (this.f291282d != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f4.d dVar = this.f291282d;
            kotlin.jvm.internal.o.d(dVar);
            Throwable th6 = (Throwable) dVar.f225779b;
            f4.d dVar2 = this.f291282d;
            kotlin.jvm.internal.o.d(dVar2);
            Object first = dVar2.f225778a;
            kotlin.jvm.internal.o.f(first, "first");
            long jLongValue = jCurrentTimeMillis - ((Number) first).longValue();
            m2.s("MicroMsg.SdcardRemountingHandler", "handleExternalCacheDirRecover: lastErr=" + th6.getMessage() + ", durationMs=" + jLongValue, null);
            zn.a.a(1, "errGetExtCacheDir", th6, null, "recover", th6.getMessage(), String.valueOf(jLongValue));
            if (a3.q()) {
                synchronized (this) {
                    if (!this.f291283e) {
                        String strSubstring = com.tencent.mm.app.z.f51272c;
                        kotlin.jvm.internal.o.d(strSubstring);
                        if (wk5.n0.y(strSubstring, ":", false)) {
                            c16 = 0;
                            strSubstring = strSubstring.substring(wk5.n0.M(strSubstring, ":", 0, false, 6, null) + 1);
                            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                        } else {
                            c16 = 0;
                        }
                        String str = "MicroMsg.SdcardRemountingHandler." + strSubstring + ".LastRelaunchPostMs";
                        long j16 = r4.G().getLong(str, 0L);
                        if (j16 > 0) {
                            long j17 = jCurrentTimeMillis - j16;
                            if (j17 >= 0 && j17 <= 43200000) {
                                m2.s("MicroMsg.SdcardRemountingHandler", "skip, duration bounded, last was " + (j17 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) + "min ago", null);
                                return;
                            }
                        }
                        r4.G().putLong(str, jCurrentTimeMillis);
                        this.f291283e = true;
                        m2.s("MicroMsg.SdcardRemountingHandler", "post relaunch task", null);
                        String[] strArr = new String[3];
                        strArr[c16] = "relaunch";
                        strArr[1] = th6.getMessage();
                        strArr[2] = String.valueOf(jLongValue);
                        zn.a.a(1, "errGetExtCacheDir", th6, null, strArr);
                        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new p0());
                    }
                }
            }
        }
        this.f291282d = null;
    }
}
