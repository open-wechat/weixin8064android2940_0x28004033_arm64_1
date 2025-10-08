package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class o5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f264036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264037e;

    public o5(WalletCollectQrCodeUI walletCollectQrCodeUI, int i16) {
        this.f264037e = walletCollectQrCodeUI;
        this.f264036d = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        this.f264037e.Y6(this.f264036d, true);
        return true;
    }
}
