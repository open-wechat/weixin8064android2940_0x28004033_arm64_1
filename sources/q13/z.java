package q13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;

/* loaded from: classes10.dex */
public class z implements o13.d {

    /* renamed from: a */
    public final /* synthetic */ a0 f332298a;

    public z(a0 a0Var) {
        this.f332298a = a0Var;
    }

    @Override // o13.d
    public void a(int i16, Intent intent) {
        Intent intent2 = new Intent();
        a0 a0Var = this.f332298a;
        Intent intentPutExtra = intent2.putExtra("sendId", a0Var.f332250f.f400767e);
        if (i16 == -1) {
            intentPutExtra.putExtra("result_share_msg", true);
        } else {
            intentPutExtra.putExtra("result_share_msg", false);
        }
        a0Var.f332251g = false;
        Object obj = a0Var.f332248d;
        if (obj == null) {
            return;
        }
        WxaLuckyMoneyBaseUI wxaLuckyMoneyBaseUI = (WxaLuckyMoneyBaseUI) obj;
        wxaLuckyMoneyBaseUI.setResult(-1, intentPutExtra);
        wxaLuckyMoneyBaseUI.finish();
    }
}
