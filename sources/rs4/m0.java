package rs4;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.MultiProcessSharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y9;

/* loaded from: classes11.dex */
public class m0 {

    /* renamed from: h, reason: collision with root package name */
    public static long f349305h = 125829120;

    /* renamed from: f, reason: collision with root package name */
    public final x0 f349311f;

    /* renamed from: a, reason: collision with root package name */
    public final e4 f349306a = new e4(new j0(this), true);

    /* renamed from: b, reason: collision with root package name */
    public long f349307b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f349308c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f349309d = null;

    /* renamed from: e, reason: collision with root package name */
    public boolean f349310e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f349312g = false;

    public m0(x0 x0Var) {
        this.f349311f = x0Var;
    }

    public final void a(boolean z16) {
        if (z16 || this.f349307b + this.f349308c >= 524288) {
            long j16 = this.f349307b + this.f349308c;
            long j17 = 0;
            x0 x0Var = this.f349311f;
            if (j16 > 0) {
                Intent intent = new Intent();
                intent.setAction("com.tencent.mm.sandbox.updater.intent.ACTION_UPDATE");
                intent.putExtra("intent_extra_flow_stat_upstream", this.f349307b);
                intent.putExtra("intent_extra_flow_stat_downstream", this.f349308c);
                Context context = x0Var.A;
                if (context != null) {
                    this.f349312g = w4.y(context);
                }
                intent.putExtra("intent_extra_flow_stat_is_wifi", this.f349312g);
                intent.setPackage(a3.f181961b);
                Context context2 = x0Var.A;
                if (context2 != null) {
                    context2.sendBroadcast(intent, y9.a());
                }
            }
            if (x8.K0(this.f349309d)) {
                m2.e("MicroMsg.TrafficStatistic", "traffic is null!", null);
            } else {
                String str = this.f349309d;
                long j18 = this.f349307b;
                long j19 = this.f349308c;
                r4 r4Var = (r4) MultiProcessSharedPreferences.b(a3.f181960a, "update_flowstat_prefs", 4);
                long j26 = r4Var.getLong(str, 0L);
                m2.j("MicroMsg.UpdateUtil", "putPackFlowStat pack %s, flowUp %s, flowDown %s", str, Long.valueOf(j18), Long.valueOf(j19));
                m2.j("MicroMsg.UpdateUtil", "putPackFlowStat pack %s, flow %s", str, Long.valueOf(j26));
                long j27 = j26 + j18 + j19;
                r4Var.putLong(str, j27);
                this.f349307b = 0L;
                this.f349308c = 0L;
                j17 = j27;
            }
            if (j17 < f349305h || x0Var.f349356r != 2) {
                return;
            }
            m2.e("MicroMsg.TrafficStatistic", "checkIfTrafficAlert reach traffic alert line!", null);
            x0Var.k();
        }
    }

    public void b() {
        a(true);
        this.f349306a.d();
        this.f349310e = false;
    }
}
