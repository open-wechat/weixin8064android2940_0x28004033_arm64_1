package hp1;

import android.content.Intent;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;
import wq4.vt;

/* loaded from: classes10.dex */
public class d3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f263893a;

    public d3(f3 f3Var) {
        this.f263893a = f3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "CgiF2fShortTermQrcodeMch cgiBack.errType:%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        f3 f3Var = this.f263893a;
        if (!f3Var.f263921d.isFinishing()) {
            WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI = f3Var.f263921d;
            if (!walletCollectQrCodeSettingUI.isDestroyed() && (fVar = fVar2.f66523d) != null) {
                if (fVar2.f66520a != 0 || fVar2.f66521b != 0) {
                    WalletCollectQrCodeSettingUI.M6(walletCollectQrCodeSettingUI, fVar2.f66522c);
                } else if (((vt) fVar).f412813f == 2) {
                    Intent intent = new Intent();
                    intent.putExtra("ftf_pay_url", ((vt) fVar2.f66523d).f412811d);
                    intent.putExtra("key_error_level", ((vt) fVar2.f66523d).f412812e);
                    intent.putExtra("ftf_fixed_fee", (int) ((vt) fVar2.f66523d).f412814g);
                    intent.putExtra("ftf_fixed_desc", ((vt) fVar2.f66523d).f412815h);
                    intent.putExtra("key_type", "1");
                    intent.putExtra("key_save_notify_info", new String(((vt) fVar2.f66523d).f412816i.g()));
                    walletCollectQrCodeSettingUI.setResult(-1, intent);
                    walletCollectQrCodeSettingUI.hideVKB();
                    walletCollectQrCodeSettingUI.finish();
                }
                return Boolean.TRUE;
            }
        }
        return null;
    }
}
