package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class p5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f264051e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264052f;

    public p5(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.a3 a3Var, ep1.b3 b3Var) {
        this.f264052f = walletCollectQrCodeUI;
        this.f264050d = a3Var;
        this.f264051e = b3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ep1.a3 a3Var = this.f264050d;
        if (a3Var.C) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "has show error, do not show timer error", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "has not back resp", null);
            a3Var.C = true;
            ep1.y2.e(this.f264051e, a3Var, "", this.f264052f.getContext());
        }
        return true;
    }
}
