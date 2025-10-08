package pe4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f326774d;

    public k(u uVar) {
        this.f326774d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f326774d;
        Iterator it = ((ArrayList) uVar.f326779d).iterator();
        while (it.hasNext()) {
            WalletBaseUI walletBaseUI = (WalletBaseUI) ((WeakReference) it.next()).get();
            if (walletBaseUI != null && !walletBaseUI.hasFinish()) {
                m2.j("MicroMsg.PayProcess", "do finish activity: %s", walletBaseUI);
                walletBaseUI.finish();
            }
        }
        ((ArrayList) uVar.f326779d).clear();
    }
}
