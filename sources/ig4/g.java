package ig4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class g extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ h f270007c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f270007c = hVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        if (i16 == 0) {
            return this.f390010a.getString(R.string.kk8);
        }
        return null;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        h hVar = this.f270007c;
        hVar.f200444c.putString("key_pwd1", (String) objArr[0]);
        this.f390011b.a(new pg4.c(hVar.f200444c.getString("key_pwd1")), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = n1Var instanceof pg4.c;
        h hVar = this.f270007c;
        if (z16) {
            if (i17 == 0 && i16 == 0) {
                pg4.c cVar = (pg4.c) n1Var;
                hVar.f200444c.putString("payu_reference", cVar.f327115d);
                if (x8.K0(cVar.f327115d)) {
                    m2.s("MicroMsg.PayUUnbindProcess", "hy: check pwd failed", null);
                } else {
                    Bankcard bankcard = (Bankcard) hVar.f200444c.getParcelable("key_bankcard");
                    if (bankcard != null) {
                        this.f390011b.a(new c(bankcard.field_bindSerial, hVar.f200444c.getString("payu_reference")), true);
                    }
                }
            }
        } else if ((n1Var instanceof c) && i16 == 0 && i17 == 0) {
            hVar.f200444c.putInt("key_errcode_payu", 0);
            hVar.f(this.f390010a, hVar.f200444c);
        }
        return false;
    }
}
