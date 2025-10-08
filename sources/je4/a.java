package je4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import jf4.e0;
import ke4.d;
import w95.b0;
import w95.g;

/* loaded from: classes10.dex */
public class a extends g {

    /* renamed from: c, reason: collision with root package name */
    public String f279584c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f279585d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f279585d = bVar;
        this.f279584c = null;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        if (i16 != 1) {
            return null;
        }
        return this.f390010a.getString(R.string.f49283kn3);
    }

    @Override // w95.g
    public boolean c(Object... objArr) {
        b bVar = this.f279585d;
        Bankcard bankcard = (Bankcard) bVar.f200444c.getParcelable("key_bankcard");
        if (bankcard == null || bankcard.field_bankcardState != 1) {
            bVar.f200444c.putInt("key_process_result_code", 1);
            return false;
        }
        bVar.f279586d = bankcard.field_bindSerial;
        this.f390011b.d(new d(bankcard.field_bankcardType, bankcard.field_bindSerial, bVar.f200444c.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1) == 2), true);
        bVar.f200444c.putBoolean("key_is_expired_bankcard", true);
        return true;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        b bVar = this.f279585d;
        Bankcard bankcard = (Bankcard) bVar.f200444c.getParcelable("key_bankcard");
        String str = (String) objArr[0];
        this.f279584c = (String) objArr[1];
        String string = bVar.f200444c.getString("key_support_quick_bind");
        if (bankcard == null) {
            bVar.f200444c.putInt("key_process_result_code", 1);
            return false;
        }
        bVar.f279586d = bankcard.field_bindSerial;
        this.f390011b.d(new d(bankcard.field_bankcardType, bankcard.field_bindSerial, str, bVar.f200444c.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1) == 2, string), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof d) {
            b bVar = this.f279585d;
            if (i16 == 0 && i17 == 0) {
                bVar.f200444c.putInt("key_process_result_code", -1);
                MMActivity mMActivity = this.f390010a;
                if (bVar.t(mMActivity, null)) {
                    this.f390011b.d(new e0(this.f279584c, 14), true);
                } else {
                    bVar.o(mMActivity, 0, null);
                    if (mMActivity instanceof WalletBaseUI) {
                        ((WalletBaseUI) mMActivity).cleanUiData(0);
                    }
                    mMActivity.finish();
                }
                return true;
            }
            bVar.f200444c.putInt("key_process_result_code", 1);
        }
        return false;
    }
}
