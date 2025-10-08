package hp1;

import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class l4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f263999d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264000e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f264001f;

    public l4(WalletCollectQrCodeUI walletCollectQrCodeUI, ep1.b3 b3Var, ep1.a3 a3Var, int i16) {
        this.f263999d = b3Var;
        this.f264000e = a3Var;
        this.f264001f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ep1.x2 x2Var = this.f263999d.N;
        x2Var.f222905f.add((ep1.b0) ((LinkedList) this.f264000e.f222671w).get(this.f264001f));
    }
}
