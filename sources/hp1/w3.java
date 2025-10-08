package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes3.dex */
public class w3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264119a;

    public w3(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264119a = walletCollectQrCodeUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiVoiceOperateSwitchMch\uff0ccgiBack.errType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264119a;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || fVar.f66523d == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "isFinishing() || isDestroyed() || cgiBack.resp == null", null);
            return null;
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            WalletCollectQrCodeUI.O6(walletCollectQrCodeUI, fVar.f66522c);
        }
        return Boolean.TRUE;
    }
}
