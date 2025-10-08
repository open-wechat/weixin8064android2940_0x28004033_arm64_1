package pe4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import rf4.z0;
import w95.b0;

/* loaded from: classes10.dex */
public class e extends t {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f326762c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(u uVar, WalletBaseUI walletBaseUI, b0 b0Var) {
        super(uVar, walletBaseUI, b0Var);
        this.f326762c = uVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        if (objArr.length > 0) {
            this.f390011b.d(qe4.a.d((z0) objArr[0], (Orders) this.f326762c.f200444c.getParcelable("key_orders")), true);
        }
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof ue4.g) {
            ue4.g gVar = (ue4.g) n1Var;
            if (i16 == 0 && i17 == 0) {
                boolean z16 = gVar.isPaySuccess;
                u uVar = this.f326762c;
                if (z16) {
                    uVar.f200444c.putParcelable("key_orders", gVar.f372596x);
                }
                RealnameGuideHelper realnameGuideHelper = gVar.f200704s;
                if (realnameGuideHelper != null) {
                    uVar.f200444c.putParcelable("key_realname_guide_helper", realnameGuideHelper);
                }
                Bundle bundle = uVar.f200444c;
                MMActivity mMActivity = this.f390010a;
                uVar.o(mMActivity, 0, bundle);
                mMActivity.finish();
                return true;
            }
        }
        return false;
    }
}
