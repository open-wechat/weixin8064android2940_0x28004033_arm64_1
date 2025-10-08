package hp1;

import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class t5 implements j11.z0 {

    /* renamed from: a */
    public final /* synthetic */ int f264092a;

    /* renamed from: b */
    public final /* synthetic */ int f264093b;

    /* renamed from: c */
    public final /* synthetic */ WalletCollectQrCodeUI f264094c;

    public t5(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16, int i17) {
        this.f264094c = walletCollectQrCodeUI;
        this.f264092a = i16;
        this.f264093b = i17;
    }

    @Override // j11.z0
    public void a() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "onAppBrandProcessDied", null);
        int i16 = this.f264092a;
        int i17 = this.f264093b;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264094c;
        if (i16 == 2) {
            int i18 = WalletCollectQrCodeUI.V;
            walletCollectQrCodeUI.X6(i17);
        } else {
            int i19 = WalletCollectQrCodeUI.V;
            walletCollectQrCodeUI.W6(i17);
        }
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Na(this);
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "onAppBrandPreconditionError", null);
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Na(this);
    }

    @Override // j11.z0
    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "onTriggerHalfScreenShare", null);
    }

    @Override // j11.z0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "onAppBrandUIEnter", null);
    }

    @Override // j11.z0
    public void e(boolean z16) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCollectQrCodeUI", "onAppBrandUIExit\uff1a%s", Boolean.valueOf(z16));
        int i16 = this.f264092a;
        int i17 = this.f264093b;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264094c;
        if (i16 == 2) {
            int i18 = WalletCollectQrCodeUI.V;
            walletCollectQrCodeUI.X6(i17);
        } else {
            int i19 = WalletCollectQrCodeUI.V;
            walletCollectQrCodeUI.W6(i17);
        }
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Na(this);
    }
}
