package r13;

import android.content.DialogInterface;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyReceiveUI f341485d;

    public f(WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI) {
        this.f341485d = wxaLuckyMoneyReceiveUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI = this.f341485d;
        wxaLuckyMoneyReceiveUI.R6();
        if (wxaLuckyMoneyReceiveUI.getContentView().getVisibility() == 8 || wxaLuckyMoneyReceiveUI.getContentView().getVisibility() == 4) {
            m2.j("MicroMsg.WxaLuckyMoneyReceiveUI", "user cancel & finish", null);
            wxaLuckyMoneyReceiveUI.M6(4, -1);
            wxaLuckyMoneyReceiveUI.finish();
        }
    }
}
