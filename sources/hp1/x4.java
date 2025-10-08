package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.util.ArrayList;
import wq4.pl3;
import wq4.w35;

/* loaded from: classes10.dex */
public class x4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pl3 f264128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletCollectQrCodeUI f264129e;

    public x4(WalletCollectQrCodeUI walletCollectQrCodeUI, pl3 pl3Var) {
        this.f264129e = walletCollectQrCodeUI;
        this.f264128d = pl3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$36", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w35 w35Var = this.f264128d.f407442g;
        int i16 = WalletCollectQrCodeUI.V;
        WalletCollectQrCodeUI walletCollectQrCodeUI = this.f264129e;
        walletCollectQrCodeUI.L6(w35Var, null);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = walletCollectQrCodeUI.L;
        if (v1Var != null && v1Var.f()) {
            walletCollectQrCodeUI.L.o();
            walletCollectQrCodeUI.L = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$36", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
