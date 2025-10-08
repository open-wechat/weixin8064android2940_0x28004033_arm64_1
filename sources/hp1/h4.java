package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.util.ArrayList;
import wq4.v35;

/* loaded from: classes10.dex */
public class h4 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ i4 f263945d;

    public h4(i4 i4Var) {
        this.f263945d = i4Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$26$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        i4 i4Var = this.f263945d;
        ep1.a3 a3Var = i4Var.f263960d;
        a3Var.f222670v = 3;
        WalletCollectQrCodeUI walletCollectQrCodeUI = i4Var.f263963g;
        v35 v35Var = a3Var.f222654f;
        int i16 = WalletCollectQrCodeUI.V;
        walletCollectQrCodeUI.C7(v35Var);
        if (i4Var.f263960d.f222654f != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20032, "wxface2face", "LongClick", "", "", "", "", 3, Integer.valueOf(i4Var.f263960d.f222654f.f412213d), 0, i4Var.f263963g.h7(), Integer.valueOf(i4Var.f263963g.j7(0)), i4Var.f263963g.i7(0));
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 13, Integer.valueOf(i4Var.f263961e));
        ie0.a.i(true, this, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeUI$26$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
