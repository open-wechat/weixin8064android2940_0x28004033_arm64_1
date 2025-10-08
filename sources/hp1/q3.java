package hp1;

import android.content.Intent;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class q3 implements mq4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f264055a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264056b;

    public q3(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        this.f264056b = walletCollectQrCodeUI;
        this.f264055a = i16;
    }

    @Override // mq4.i
    public void onKindaBusinessCallback(Intent intent) {
        String stringExtra = intent.getStringExtra("key_error_msg");
        boolean zK0 = x8.K0(stringExtra);
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264056b;
        if (zK0 || !stringExtra.equals("ok")) {
            walletCollectQrCodeUI.T = 2;
            return;
        }
        int i16 = WalletCollectQrCodeUI.V;
        walletCollectQrCodeUI.y7(intent);
        walletCollectQrCodeUI.t7(this.f264055a);
    }
}
