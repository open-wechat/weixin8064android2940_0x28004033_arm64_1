package jm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.ui.MMActivity;
import jf4.e0;
import w95.b0;

/* loaded from: classes10.dex */
public class g extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ h f281358c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281358c = hVar;
    }

    @Override // w95.g
    public boolean c(Object... objArr) {
        Bankcard bankcard = (Bankcard) objArr[0];
        this.f390011b.d(new km4.d(bankcard.field_bindSerial, true, bankcard.field_bankcardType), true);
        return true;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        Bankcard bankcard = (Bankcard) this.f281358c.f200444c.getParcelable("key_bankcard");
        this.f390011b.d(new km4.f(bankcard.field_bankcardType, bankcard.field_bindSerial, (String) objArr[0]), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        if (n1Var instanceof km4.f) {
            this.f390011b.a(new e0(null, 0), true);
        } else if (n1Var instanceof e0) {
            h hVar = this.f281358c;
            hVar.f(this.f390010a, hVar.f200444c);
        }
        return true;
    }
}
