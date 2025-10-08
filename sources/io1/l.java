package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.support.CancellationSignal;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(CancellationSignal cancellationSignal) {
        super(0);
        this.f271563d = cancellationSignal;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanWildFunctions voice", null);
        String str = "lastCleanVoiceTime_" + rg0.j1.b().h();
        long j16 = r4.G().getLong(str, 0L);
        m mVar = m.f271586a;
        if (m.a(mVar, j16)) {
            mVar.g(this.f271563d, m.i(mVar, "voice2", null, 2, null), null);
            r4.G().putLong(str, System.currentTimeMillis());
        }
        return oh5.f0.f319900a;
    }
}
