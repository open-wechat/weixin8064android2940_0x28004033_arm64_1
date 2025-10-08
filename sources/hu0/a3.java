package hu0;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class a3 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f264859a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(c3 c3Var, Looper looper) {
        super(looper);
        this.f264859a = c3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        c3 c3Var = this.f264859a;
        if (c3Var.f264882r == 0) {
            return;
        }
        int i16 = message.arg1;
        Integer numValueOf = Integer.valueOf(i16);
        Long lValueOf = Long.valueOf(c3Var.f264882r);
        long j16 = c3Var.f264882r;
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreCdnTransport", "try get dns again scene[%d] lastGetDnsErrorTime[%d]  diff[%d]", numValueOf, lValueOf, Long.valueOf(System.currentTimeMillis() - j16));
        rg0.j1.d().g(new j2(i16));
    }
}
