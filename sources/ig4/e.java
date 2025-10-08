package ig4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_payu.bind.model.NetScenePayUElementQuery$PayUBankcardElement;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import w95.b0;

/* loaded from: classes10.dex */
public class e extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ f f270006c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f270006c = fVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        f fVar = this.f270006c;
        NetScenePayUElementQuery$PayUBankcardElement netScenePayUElementQuery$PayUBankcardElement = (NetScenePayUElementQuery$PayUBankcardElement) fVar.f200444c.getParcelable("key_card_element");
        this.f390011b.a(new a(netScenePayUElementQuery$PayUBankcardElement.f171196e, netScenePayUElementQuery$PayUBankcardElement.f171197f, fVar.f200444c.getString("key_bank_username"), fVar.f200444c.getString("key_card_id"), fVar.f200444c.getString("key_expire_data"), netScenePayUElementQuery$PayUBankcardElement.f171198g, fVar.f200444c.getString("key_cvv"), fVar.f200444c.getString("key_pwd1")), true);
        return false;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        boolean z16 = n1Var instanceof a;
        f fVar = this.f270006c;
        if (z16 && i16 == 0 && i17 == 0) {
            fVar.f200444c.putInt("key_errcode_payu", 0);
            fVar.f(this.f390010a, fVar.f200444c);
        }
        if (n1Var instanceof b) {
            if (i16 == 0 && i17 == 0) {
                b bVar = (b) n1Var;
                NetScenePayUElementQuery$PayUBankcardElement netScenePayUElementQuery$PayUBankcardElement = bVar.f270005e;
                if (x8.K0(netScenePayUElementQuery$PayUBankcardElement.f171195d)) {
                    netScenePayUElementQuery$PayUBankcardElement.f171197f = a3.f181960a.getString(R.string.kw2);
                }
                fVar.f200444c.putParcelable("key_card_element", bVar.f270005e);
            } else {
                NetScenePayUElementQuery$PayUBankcardElement netScenePayUElementQuery$PayUBankcardElement2 = new NetScenePayUElementQuery$PayUBankcardElement();
                if (x8.K0(str)) {
                    str = "err card element";
                }
                netScenePayUElementQuery$PayUBankcardElement2.f171197f = str;
                fVar.f200444c.putParcelable("key_card_element", netScenePayUElementQuery$PayUBankcardElement2);
            }
        }
        return false;
    }
}
