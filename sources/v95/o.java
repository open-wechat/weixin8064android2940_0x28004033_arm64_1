package v95;

import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f380508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380509e;

    public o(WcPayKeyboard wcPayKeyboard, int i16) {
        this.f380509e = wcPayKeyboard;
        this.f380508d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = WcPayKeyboard.S;
        this.f380509e.l(this.f380508d);
    }
}
