package hp1;

import android.content.res.Resources;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.c60;
import wq4.ru;

/* loaded from: classes8.dex */
public class a4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c60 f263863a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f263864b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f263865c;

    public a4(WalletCollectQrCodeUI walletCollectQrCodeUI, c60 c60Var, int i16) {
        this.f263865c = walletCollectQrCodeUI;
        this.f263863a = c60Var;
        this.f263864b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiSaveQrcodeMch\uff0ccgiBack.errType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f263865c;
        if (walletCollectQrCodeUI.isFinishing() || walletCollectQrCodeUI.isDestroyed() || fVar.f66523d == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "CgiSaveQrcodeMch\uff0cisFinishing() || isDestroyed() || cgiBack.resp == null", null);
            return null;
        }
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 5);
            ru ruVar = (ru) fVar.f66523d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "cgiBack.resp.url:%s cgiBack.resp.true_name\uff1a%s", ruVar.f409281d, ruVar.f409282e);
            WalletCollectQrCodeUI walletCollectQrCodeUI2 = this.f263865c;
            ru ruVar2 = (ru) fVar.f66523d;
            WalletCollectQrCodeUI.P6(walletCollectQrCodeUI2, ruVar2.f409281d, ruVar2.f409282e, ruVar2.f409283f, ruVar2.f409284g, this.f263863a, this.f263864b, ruVar2.f409285h, null);
            walletCollectQrCodeUI.b7(2);
        } else {
            WalletCollectQrCodeUI.O6(walletCollectQrCodeUI, fVar.f66522c);
        }
        return Boolean.TRUE;
    }
}
