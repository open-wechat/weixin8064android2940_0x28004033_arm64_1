package he4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import pb0.a3;
import w95.b0;

/* loaded from: classes10.dex */
public class f extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f260942c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f260942c = hVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        Orders orders;
        MMActivity mMActivity = this.f390010a;
        if (i16 == 0) {
            return mMActivity.getString(R.string.kfc);
        }
        h hVar = this.f260942c;
        if (i16 == 1) {
            Orders orders2 = (Orders) hVar.f200444c.getParcelable("key_orders");
            return (orders2 == null || x8.K0(orders2.F)) ? mMActivity.getString(R.string.kfb) : orders2.F;
        }
        if (i16 == 2 && (orders = (Orders) hVar.f200444c.getParcelable("key_orders")) != null && orders.E > 0) {
            return new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).format(new Date(orders.E));
        }
        return null;
    }

    @Override // w95.g
    public boolean c(Object... objArr) {
        h hVar = this.f260942c;
        Orders orders = (Orders) hVar.f200444c.getParcelable("key_orders");
        ((a3) n0.c(a3.class)).Ma().f345170h.H2 -= orders.f169646h;
        hVar.f200444c.putInt("key_balance_result_logo", R.raw.remittance_wait);
        return false;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
