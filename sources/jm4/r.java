package jm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class r extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ s f281367c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281367c = sVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        s sVar = this.f281367c;
        if (sVar.f200444c.getBoolean("key_is_show_detail", true)) {
            return false;
        }
        Bankcard bankcard = (Bankcard) sVar.f200444c.getParcelable("key_bankcard");
        this.f390011b.d(new km4.f(bankcard.field_bankcardType, bankcard.field_bindSerial, sVar.f200444c.getString("key_pwd1")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof km4.f)) {
            return false;
        }
        s sVar = this.f281367c;
        sVar.o(this.f390010a, 0, sVar.f200444c);
        return true;
    }
}
