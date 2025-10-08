package ey2;

import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.HashMap;
import rf4.a2;
import rf4.c2;
import rf4.y1;
import wq4.sv4;

/* loaded from: classes4.dex */
public class f extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(HoneyPayCardManagerUI honeyPayCardManagerUI) {
        super(false);
        this.f224532d = honeyPayCardManagerUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        HoneyPayCardManagerUI honeyPayCardManagerUI = this.f224532d;
        sv4 sv4Var = honeyPayCardManagerUI.I;
        if (sv4Var != null) {
            String str = honeyPayCardManagerUI.f133794e;
            boolean z16 = sv4Var.f410235i;
            if (!x8.K0(honeyPayCardManagerUI.M)) {
                int iHashCode = honeyPayCardManagerUI.hashCode() & 65535;
                m2.j(honeyPayCardManagerUI.f133794e, "show kinda select payment, requestCode:%d", Integer.valueOf(iHashCode));
                HashMap map = new HashMap();
                map.put("appId", honeyPayCardManagerUI.K);
                map.put("sessionId", honeyPayCardManagerUI.M);
                mq4.z.g(honeyPayCardManagerUI, "selectPayment", map, iHashCode, new i(honeyPayCardManagerUI, iHashCode));
                return;
            }
            m2.j(honeyPayCardManagerUI.f133794e, "show select payway dialog", null);
            honeyPayCardManagerUI.showLoading();
            y1 y1Var = honeyPayCardManagerUI.U;
            if (y1Var != null) {
                c2.f344987d.d(y1Var);
            }
            y1 y1Var2 = new y1(26, false, true, new k(honeyPayCardManagerUI));
            honeyPayCardManagerUI.U = y1Var2;
            c2 c2Var = c2.f344987d;
            m2.j("MicroMsg.WcPayBindQueryDataFetcher", "fetch bind query data: " + y1Var2, null);
            if (y1Var2.f345188b) {
                y1Var2.f345190d.invoke(c2Var.a(y1Var2.f345187a, null, a2.f344977d, true));
                if (y1Var2.f345189c) {
                    c2Var.b(y1Var2);
                }
            } else {
                c2Var.b(y1Var2);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15191, 0, 0, 1, 0, 0, 0);
        }
    }
}
