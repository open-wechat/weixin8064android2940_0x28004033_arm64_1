package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes3.dex */
public class a5 implements a65.a {
    public a5(WalletCollectQrCodeUI walletCollectQrCodeUI) {
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiSaveQrcodeNotifyMch\uff0ccgiBack.errType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        return Boolean.TRUE;
    }
}
