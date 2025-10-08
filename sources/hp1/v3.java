package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.wn6;

/* loaded from: classes3.dex */
public class v3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264111a;

    public v3(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264111a = walletCollectQrCodeUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiVoiceOperateSwitchMch\uff0ccgiBack.errType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264111a;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || (fVar = fVar2.f66523d) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiSaveQrcode\uff0cisFinishing() || isDestroyed() || cgiBack.resp == null", null);
            return null;
        }
        if (fVar2.f66520a == 0 && fVar2.f66521b == 0) {
            if (((wn6) fVar).f413574d) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_F2F_RING_TONE_MCH_STRING, "cash.caf");
            } else {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_F2F_RING_TONE_MCH_STRING, "in.caf");
            }
            int i16 = WalletCollectQrCodeUI.V;
            walletCollectQrCodeUI.z7(2);
        } else {
            WalletCollectQrCodeUI.O6(walletCollectQrCodeUI, fVar2.f66522c);
        }
        return Boolean.TRUE;
    }
}
