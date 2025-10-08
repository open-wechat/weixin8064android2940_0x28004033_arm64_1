package v95;

import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380512d;

    public r(WcPayKeyboard wcPayKeyboard) {
        this.f380512d = wcPayKeyboard;
    }

    @Override // java.lang.Runnable
    public void run() {
        WcPayKeyboard wcPayKeyboard = this.f380512d;
        if (wcPayKeyboard.C) {
            wcPayKeyboard.setWindowViewBottomMargin(wcPayKeyboard.f200462w.getHeight());
        }
    }
}
