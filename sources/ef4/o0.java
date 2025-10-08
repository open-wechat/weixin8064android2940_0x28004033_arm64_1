package ef4;

import com.tencent.mm.wallet_core.ui.formview.WalletFormView;

/* loaded from: classes10.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f221043d;

    public o0(p0 p0Var) {
        this.f221043d = p0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WalletFormView walletFormView = this.f221043d.f221055f;
        if (walletFormView != null) {
            walletFormView.p();
        } else {
            kotlin.jvm.internal.o.o("inputArea");
            throw null;
        }
    }
}
