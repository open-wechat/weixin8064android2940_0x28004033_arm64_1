package he4;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONArray;
import w95.b0;

/* loaded from: classes10.dex */
public class c extends w95.g {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f260939c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, MMActivity mMActivity, b0 b0Var) {
        super(mMActivity, b0Var);
        this.f260939c = hVar;
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        h hVar = this.f260939c;
        Bankcard bankcard = (Bankcard) hVar.f200444c.getParcelable("key_bankcard");
        hVar.f200444c.putString("key_pwd1", (String) objArr[0]);
        hVar.f200444c.putString("key_mobile", bankcard.field_mobile);
        Authen authen = new Authen();
        authen.f169523d = 3;
        authen.f169525f = (String) objArr[0];
        authen.f169527h = bankcard.field_bindSerial;
        authen.f169526g = bankcard.field_bankcardType;
        authen.f169538v = (PayInfo) hVar.f200444c.getParcelable("key_pay_info");
        authen.f169537u = bankcard.field_arrive_type;
        this.f390011b.d(new re4.b(authen, (Orders) hVar.f200444c.getParcelable("key_orders"), false), true);
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof re4.b)) {
            return false;
        }
        re4.b bVar = (re4.b) n1Var;
        h hVar = this.f260939c;
        hVar.f200444c.putString("kreq_token", bVar.C);
        hVar.f200444c.putParcelable("key_authen", bVar.B);
        hVar.f200444c.putBoolean("key_need_verify_sms", !bVar.f344672z);
        RealnameGuideHelper realnameGuideHelper = bVar.f200704s;
        if (realnameGuideHelper != null) {
            hVar.f200444c.putParcelable("key_realname_guide_helper", realnameGuideHelper);
        }
        JSONArray jSONArray = bVar.I;
        if (jSONArray != null) {
            hVar.f200444c.putString("key_fetch_result_show_info", jSONArray.toString());
        }
        Bundle bundle = hVar.f200444c;
        MMActivity mMActivity = this.f390010a;
        com.tencent.mm.wallet_core.a.d(mMActivity, bundle);
        mMActivity.finish();
        return true;
    }
}
