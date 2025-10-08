package rf4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes10.dex */
public class o1 implements com.tencent.mm.wallet_core.ui.n1 {

    /* renamed from: a */
    public final /* synthetic */ long f345084a;

    /* renamed from: b */
    public final /* synthetic */ long f345085b;

    /* renamed from: c */
    public final /* synthetic */ int f345086c;

    /* renamed from: d */
    public final /* synthetic */ int f345087d;

    /* renamed from: e */
    public final /* synthetic */ Map f345088e;

    public o1(p1 p1Var, long j16, long j17, int i16, int i17, Map map) {
        this.f345084a = j16;
        this.f345085b = j17;
        this.f345086c = i16;
        this.f345087d = i17;
        this.f345088e = map;
    }

    @Override // com.tencent.mm.wallet_core.ui.n1
    public void a(Map map) {
        if (map != null) {
            long jK1 = x8.k1((Long) map.get("wallet_balance_version"), -1L);
            long jK12 = x8.k1((Long) map.get("wallet_balance_last_update_time"), -1L);
            long j16 = this.f345085b;
            if (jK12 >= 0 && jK1 >= 0 && jK12 + this.f345084a <= SystemClock.elapsedRealtime() && j16 < jK1) {
                m2.s("MicroMsg.WalletPushNotifyManager", "hy: new balance comes but last msg is not timeout and balance version is smaller than before", null);
            } else {
                com.tencent.mm.wallet_core.ui.r1.c(new com.tencent.mm.wallet_core.ui.q1("wallet_balance_version", Long.valueOf(j16)), new com.tencent.mm.wallet_core.ui.q1("wallet_balance_last_update_time", Long.valueOf(SystemClock.elapsedRealtime())), new com.tencent.mm.wallet_core.ui.q1("wallet_balance", Double.valueOf(this.f345086c / 100.0d)));
                x3.h(new n1(this.f345087d, this.f345088e, null));
            }
        }
    }
}
