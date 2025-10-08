package v95;

import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380510d;

    public p(WcPayKeyboard wcPayKeyboard) {
        this.f380510d = wcPayKeyboard;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f380510d.v();
    }
}
