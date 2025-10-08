package hp1;

import android.content.Intent;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeSettingUI;
import wq4.xt;

/* loaded from: classes10.dex */
public class e3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f3 f263913a;

    public e3(f3 f3Var) {
        this.f263913a = f3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeSettingUI", "CgiF2fShortTermQrcode cgiBack.errType:%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        f3 f3Var = this.f263913a;
        if (!f3Var.f263921d.isFinishing()) {
            WalletCollectQrCodeSettingUI walletCollectQrCodeSettingUI = f3Var.f263921d;
            if (!walletCollectQrCodeSettingUI.isDestroyed() && (fVar = fVar2.f66523d) != null) {
                if (fVar2.f66520a != 0 || fVar2.f66521b != 0) {
                    WalletCollectQrCodeSettingUI.M6(walletCollectQrCodeSettingUI, fVar2.f66522c);
                } else if (((xt) fVar).f414626f == 2) {
                    Intent intent = new Intent();
                    intent.putExtra("ftf_pay_url", ((xt) fVar2.f66523d).f414624d);
                    intent.putExtra("key_error_level", ((xt) fVar2.f66523d).f414625e);
                    intent.putExtra("ftf_fixed_fee", (int) ((xt) fVar2.f66523d).f414627g);
                    intent.putExtra("ftf_fixed_fee_type", "1");
                    intent.putExtra("ftf_fixed_desc", ((xt) fVar2.f66523d).f414628h);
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
