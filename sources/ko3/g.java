package ko3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class g implements lo3.f {

    /* renamed from: a, reason: collision with root package name */
    public long f292735a = System.currentTimeMillis();

    @Override // lo3.f
    public void a(String sessionId, long j16, long j17) {
        o.g(sessionId, "sessionId");
        long j18 = j17 - this.f292735a;
        this.f292735a = j17;
        m2.j("MicroMsg.MTimer", "sessionID: %s, interval:%d date:%s, distanceTime:%d", sessionId, Long.valueOf(j18 / 3600000), Long.valueOf(j17), Long.valueOf(j17 - j16));
    }
}
