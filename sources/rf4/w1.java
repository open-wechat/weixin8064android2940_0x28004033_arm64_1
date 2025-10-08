package rf4;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class w1 implements com.tencent.mm.wallet_core.ui.p1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x1 f345156a;

    public w1(x1 x1Var) {
        this.f345156a = x1Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.p1
    public void a(Object obj) {
        x1 x1Var = this.f345156a;
        if (obj == null || !(obj instanceof Double)) {
            m2.j("MicroMsg.WalletUserInfoManger", "hy: no balance info. set to negative", null);
            Bankcard bankcard = x1Var.f345170h;
            if (bankcard != null) {
                bankcard.H2 = -1.0d;
                return;
            }
            return;
        }
        Double d16 = (Double) obj;
        if (d16.doubleValue() < 0.0d) {
            boolean z16 = x8.f182599a;
            c4.b(true);
        }
        Bankcard bankcard2 = x1Var.f345170h;
        if (bankcard2 != null) {
            bankcard2.H2 = d16.doubleValue();
        }
    }
}
