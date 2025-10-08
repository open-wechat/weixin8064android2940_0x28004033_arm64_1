package rf4;

import android.os.SystemClock;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes10.dex */
public class q1 implements com.tencent.mm.wallet_core.ui.n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f345102a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f345103b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f345104c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bankcard f345105d;

    public q1(long j16, long j17, long j18, Bankcard bankcard) {
        this.f345102a = j16;
        this.f345103b = j17;
        this.f345104c = j18;
        this.f345105d = bankcard;
    }

    @Override // com.tencent.mm.wallet_core.ui.n1
    public void a(Map map) {
        if (map != null) {
            long jK1 = x8.k1((Long) map.get("wallet_balance_version"), -1L);
            long jK12 = x8.k1((Long) map.get("wallet_balance_last_update_time"), -1L);
            long j16 = this.f345103b;
            if (jK12 >= 0 && jK1 >= 0 && jK12 + this.f345102a <= SystemClock.elapsedRealtime() && j16 < jK1) {
                m2.s("MicroMsg.WalletQueryBankcardParser", "hy: new balance comes but last msg is not timeout and balance version is smaller than before", null);
                return;
            }
            long j17 = this.f345104c;
            com.tencent.mm.wallet_core.ui.r1.c(new com.tencent.mm.wallet_core.ui.q1("wallet_balance_version", Long.valueOf(j16)), new com.tencent.mm.wallet_core.ui.q1("wallet_balance_last_update_time", Long.valueOf(SystemClock.elapsedRealtime())), new com.tencent.mm.wallet_core.ui.q1("wallet_balance", Double.valueOf(j17 / 100.0d)));
            this.f345105d.H2 = j17 / 100.0d;
        }
    }
}
