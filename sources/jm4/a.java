package jm4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class a extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ c f281355c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f281355c = cVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        this.f390011b.d(new km4.e(((Bankcard) this.f281355c.f200444c.getParcelable("key_bankcard")).field_bindSerial), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof km4.e;
            c cVar = this.f281355c;
            if (z16) {
                cVar.f200444c.putString("kreq_token", ((km4.e) n1Var).f291533e);
                return false;
            }
            if (n1Var instanceof km4.c) {
                cVar.f200444c.putDouble("key_credit_amount", ((km4.c) n1Var).f291530d);
                cVar.o(this.f390010a, 0, cVar.f200444c);
                return true;
            }
        }
        return false;
    }
}
