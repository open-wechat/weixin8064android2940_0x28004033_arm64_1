package hp1;

import android.content.res.Resources;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.c60;
import wq4.tu;

/* loaded from: classes8.dex */
public class z3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c60 f264148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f264149b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264150c;

    public z3(WalletCollectQrCodeUI walletCollectQrCodeUI, c60 c60Var, int i16) {
        this.f264150c = walletCollectQrCodeUI;
        this.f264148a = c60Var;
        this.f264149b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiSaveQrcode\uff0ccgiBack.errType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264150c;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || fVar.f66523d == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiSaveQrcode\uff0cisFinishing() || isDestroyed() || cgiBack.resp == null", null);
            return null;
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 5);
            tu tuVar = (tu) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "cgiBack.resp.url:%s cgiBack.resp.true_name:%s", tuVar.f411051d, tuVar.f411052e);
            WalletCollectQrCodeUI walletCollectQrCodeUI2 = this.f264150c;
            tu tuVar2 = (tu) fVar.f66523d;
            WalletCollectQrCodeUI.P6(walletCollectQrCodeUI2, tuVar2.f411051d, tuVar2.f411052e, tuVar2.f411053f, tuVar2.f411054g, this.f264148a, this.f264149b, null, tuVar2.f411055h);
            walletCollectQrCodeUI.b7(1);
        } else {
            WalletCollectQrCodeUI.O6(walletCollectQrCodeUI, fVar.f66522c);
        }
        return Boolean.TRUE;
    }
}
