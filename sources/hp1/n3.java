package hp1;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.io.IOException;
import wq4.pt;

/* loaded from: classes10.dex */
public class n3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264021a;

    public n3(WalletCollectQrCodeUI walletCollectQrCodeUI) {
        this.f264021a = walletCollectQrCodeUI;
    }

    @Override // a65.a
    public Object call(Object obj) throws Throwable {
        com.tencent.mm.protobuf.f fVar;
        IOException e16;
        String str;
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiGetQrcodeMch cgiBack.errType:%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264021a;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || (fVar = fVar2.f66523d) == null) {
            return null;
        }
        if (fVar2.f66520a == 0 && fVar2.f66521b == 0) {
            ep1.a3 a3Var = walletCollectQrCodeUI.f91020g;
            pt ptVar = (pt) fVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeLogic", "[setMchConfig]", null);
            try {
                str = new String(ptVar.toByteArray(), KindaConfigCacheStg.SAVE_CHARSET);
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeLogic", "setConfig success", null);
                } catch (IOException e17) {
                    e16 = e17;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCollectQrCodeLogic", "save config exp, " + e16.getLocalizedMessage(), null);
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_WX_PAY_COLLECT_QRCODE_MCH_CONFIG_STRING_SYNC, str);
                    ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().g(true);
                    ep1.c3.a(a3Var, null, ptVar);
                    walletCollectQrCodeUI.p7(0);
                    return Boolean.TRUE;
                }
            } catch (IOException e18) {
                e16 = e18;
                str = " ";
            }
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().j(com.tencent.mm.storage.y2.USERINFO_WX_PAY_COLLECT_QRCODE_MCH_CONFIG_STRING_SYNC, str);
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().g(true);
            ep1.c3.a(a3Var, null, ptVar);
            walletCollectQrCodeUI.p7(0);
        } else {
            ep1.y2.e(walletCollectQrCodeUI.f91022i, walletCollectQrCodeUI.f91020g, fVar2.f66522c, walletCollectQrCodeUI.getContext());
        }
        return Boolean.TRUE;
    }
}
