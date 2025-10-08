package he4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.ui.MMActivity;
import me4.f1;
import w95.b0;

/* loaded from: classes10.dex */
public class b extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f260938c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f260938c = hVar;
    }

    @Override // w95.g
    public boolean c(Object... objArr) {
        h hVar = this.f260938c;
        hVar.f200444c.putParcelable("key_history_bankcard", f1.aa().da().f345169g);
        PayInfo payInfo = (PayInfo) hVar.f200444c.get("key_pay_info");
        this.f390011b.a(new jf4.b0(payInfo == null ? null : payInfo.f181654m, 4), true);
        return false;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        h hVar = this.f260938c;
        hVar.o(this.f390010a, 0, hVar.f200444c);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
