package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.support.CancellationSignal;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(CancellationSignal cancellationSignal) {
        super(0);
        this.f271542d = cancellationSignal;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanWildFunctions attachment", null);
        String str = "lastCleanAttachmentTime_" + rg0.j1.b().h();
        long j16 = r4.G().getLong(str, 0L);
        m mVar = m.f271586a;
        if (m.a(mVar, j16)) {
            mVar.c(this.f271542d, m.i(mVar, "attachment", null, 2, null), null);
            r4.G().putLong(str, System.currentTimeMillis());
        }
        return oh5.f0.f319900a;
    }
}
