package p13;

import android.content.DialogInterface;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.detail.WxaLuckyMoneyDetailUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class g implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyDetailUI f323685d;

    public g(WxaLuckyMoneyDetailUI wxaLuckyMoneyDetailUI) {
        this.f323685d = wxaLuckyMoneyDetailUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WxaLuckyMoneyDetailUI wxaLuckyMoneyDetailUI = this.f323685d;
        wxaLuckyMoneyDetailUI.M6();
        if (wxaLuckyMoneyDetailUI.getContentView().getVisibility() == 8 || wxaLuckyMoneyDetailUI.getContentView().getVisibility() == 4) {
            m2.j("MicroMsg.WxaLuckyMoneyDetailUI", "user cancel & finish", null);
            wxaLuckyMoneyDetailUI.setResult(-1, null);
            wxaLuckyMoneyDetailUI.finish();
        }
    }
}
