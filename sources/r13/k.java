package r13;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.gq4;

/* loaded from: classes10.dex */
public class k implements a {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f341493d;

    /* renamed from: e, reason: collision with root package name */
    public gq4 f341494e;

    /* renamed from: f, reason: collision with root package name */
    public RealnameGuideHelper f341495f;

    /* renamed from: a, reason: collision with root package name */
    public b f341490a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f341491b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f341492c = null;

    /* renamed from: g, reason: collision with root package name */
    public int f341496g = -1;

    public final void a(Intent intent) {
        b bVar = this.f341490a;
        if (bVar == null) {
            m2.e("MicroMsg.WxaReceiveLuckyMoneyLogic", "WxaGetLuckyMoneyLogic.fail ui == null", null);
            return;
        }
        ((WxaLuckyMoneyReceiveUI) bVar).R6();
        WxaLuckyMoneyBaseUI wxaLuckyMoneyBaseUI = (WxaLuckyMoneyBaseUI) this.f341490a;
        wxaLuckyMoneyBaseUI.setResult(0, intent);
        wxaLuckyMoneyBaseUI.finish();
    }

    public final void b() {
        Intent intent = new Intent();
        intent.putExtra("key_sendid", this.f341492c);
        intent.putExtra("key_appid", this.f341491b);
        if (this.f341494e != null) {
            Bundle bundle = new Bundle();
            try {
                bundle.putByteArray("key_data", this.f341494e.toByteArray());
                intent.putExtras(bundle);
                intent.putExtra("key_from", "value_open");
            } catch (IOException e16) {
                m2.n("MicroMsg.WxaReceiveLuckyMoneyLogic", e16, "goLuckyMoneyDetailUI WxaDetailResponse putByteArray error", new Object[0]);
                a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{byte detail response fail}}"));
                return;
            }
        } else {
            intent.putExtra("key_from", "value_query");
        }
        ((WxaLuckyMoneyBaseUI) this.f341490a).K6(p13.b.class, intent, new i(this));
    }
}
