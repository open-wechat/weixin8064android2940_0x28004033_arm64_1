package q13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;
import wq4.gf5;
import wq4.hf5;

/* loaded from: classes10.dex */
public class a0 implements a, v9 {

    /* renamed from: d, reason: collision with root package name */
    public c f332248d;

    /* renamed from: f, reason: collision with root package name */
    public hf5 f332250f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f332251g;

    /* renamed from: e, reason: collision with root package name */
    public String f332249e = null;

    /* renamed from: h, reason: collision with root package name */
    public final int f332252h = hashCode() & 65535;

    public final void a(Intent intent) {
        this.f332251g = false;
        Object obj = this.f332248d;
        if (obj == null) {
            return;
        }
        WxaLuckyMoneyBaseUI wxaLuckyMoneyBaseUI = (WxaLuckyMoneyBaseUI) obj;
        wxaLuckyMoneyBaseUI.setResult(0, intent);
        wxaLuckyMoneyBaseUI.finish();
    }

    public final void b(gf5 gf5Var) {
        m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "prepareImpl ", null);
        if (this.f332251g) {
            m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "prepareImpl isRequesting", null);
        } else {
            this.f332251g = true;
            new n13.f(gf5Var).a(new y(this));
        }
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "mmOnActivityResult() called with: requestCode = [" + i16 + "], resultCode = [" + i17 + "], data = [" + intent + "]", null);
        if (i16 == this.f332252h) {
            if (i17 != -1) {
                m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "mmOnActivityResult() REQUEST_CODE_WALLET called cancel ", null);
                a(new Intent().putExtra("result_error_code", 10001).putExtra("result_error_msg", "fail:pay fail"));
            } else {
                ((WxaLuckyMoneyBaseUI) this.f332248d).K6(b.class, new Intent(), new z(this));
            }
        }
    }
}
