package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;

/* loaded from: classes10.dex */
public class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f264022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f264023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264024f;

    public n4(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.b3 b3Var, int i16) {
        this.f264024f = walletCollectQrCodeUI;
        this.f264022d = b3Var;
        this.f264023e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        ep1.x2 x2Var = this.f264022d.N;
        int i16 = this.f264023e;
        x2Var.a(i16);
        this.f264024f.q7(i16);
    }
}
