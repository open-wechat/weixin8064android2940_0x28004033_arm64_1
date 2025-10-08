package xf4;

import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletAwardShakeAnimView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;

/* loaded from: classes10.dex */
public class u extends wp4.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletAwardShakeAnimView f423180d;

    public u(WalletAwardShakeAnimView walletAwardShakeAnimView) {
        this.f423180d = walletAwardShakeAnimView;
    }

    @Override // wp4.c
    public void onRelease() {
    }

    @Override // wp4.c
    public void onShake(boolean z16) {
        m2.j("MicroMsg.WalletAwardShakeAnimView", "onShake", null);
        WalletAwardShakeAnimView walletAwardShakeAnimView = this.f423180d;
        long j16 = walletAwardShakeAnimView.f170671g;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (walletAwardShakeAnimView.f170672h) {
            if (jElapsedRealtime < 80) {
                return;
            }
        } else if (jElapsedRealtime < 1200) {
            return;
        }
        walletAwardShakeAnimView.f170671g = SystemClock.elapsedRealtime();
        walletAwardShakeAnimView.f170672h = true;
        if (walletAwardShakeAnimView.f170673i) {
            return;
        }
        walletAwardShakeAnimView.f170673i = true;
        walletAwardShakeAnimView.getClass();
        m2.j("MicroMsg.WalletAwardShakeAnimView", "onStartShakeOrClick", null);
        z5.b(walletAwardShakeAnimView.getContext(), R.string.j3j);
        walletAwardShakeAnimView.b();
        x xVar = walletAwardShakeAnimView.f170679r;
        if (xVar != null) {
            ((z1) xVar).a(true);
        }
    }
}
