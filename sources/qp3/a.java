package qp3;

import android.content.Intent;
import com.tencent.mm.app.p7;
import com.tencent.mm.plugin.setting.ui.qrcode.GetQRCodeInfoUI;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.y9;
import p53.q1;
import rg0.j1;
import v80.y1;

/* loaded from: classes9.dex */
public class a implements y9 {

    /* renamed from: a */
    public final /* synthetic */ GetQRCodeInfoUI f338779a;

    public a(GetQRCodeInfoUI getQRCodeInfoUI) {
        this.f338779a = getQRCodeInfoUI;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        String str;
        GetQRCodeInfoUI getQRCodeInfoUI = this.f338779a;
        if (sVar == null) {
            getQRCodeInfoUI.finish();
            return;
        }
        if (!j1.a() || rg0.m.s()) {
            ((p7) hp3.g.b()).r(new Intent(), getQRCodeInfoUI);
            getQRCodeInfoUI.finish();
            return;
        }
        String dataString = getQRCodeInfoUI.getIntent().getDataString();
        int i16 = GetQRCodeInfoUI.f150722h;
        getQRCodeInfoUI.getClass();
        if (x8.K0(dataString)) {
            return;
        }
        if (dataString.startsWith("weixin://qr/")) {
            str = dataString.substring(12) + "@qr";
        } else {
            String str2 = y1.f380193b;
            if (dataString.startsWith(str2)) {
                str = dataString.substring(str2.length()) + "@qr";
            } else {
                String str3 = y1.f380192a;
                if (dataString.startsWith(str3)) {
                    str = dataString.substring(str3.length()) + "@qr";
                } else {
                    str = "";
                }
            }
        }
        j1.d().a(106, getQRCodeInfoUI);
        getQRCodeInfoUI.f150724g = new q1(str, 5);
        j1.d().g(getQRCodeInfoUI.f150724g);
    }
}
