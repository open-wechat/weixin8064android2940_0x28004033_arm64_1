package hp1;

import android.widget.Toast;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import wq4.c60;

/* loaded from: classes10.dex */
public class l5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toast f264002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c60 f264003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264004f;

    public l5(WalletCollectQrCodeUI walletCollectQrCodeUI, Toast toast, c60 c60Var) {
        this.f264004f = walletCollectQrCodeUI;
        this.f264002d = toast;
        this.f264003e = c60Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f264002d.cancel();
        c60 c60Var = this.f264003e;
        if (c60Var != null) {
            int i16 = WalletCollectQrCodeUI.V;
            this.f264004f.D7(c60Var, 0, false, null);
        }
    }
}
