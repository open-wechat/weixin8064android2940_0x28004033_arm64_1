package v95;

import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380511d;

    public q(WcPayKeyboard wcPayKeyboard) {
        this.f380511d = wcPayKeyboard;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f380511d.u();
    }
}
