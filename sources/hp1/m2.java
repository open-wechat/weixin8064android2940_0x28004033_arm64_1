package hp1;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n2 f264011d;

    /* renamed from: e */
    public final /* synthetic */ ep1.a3 f264012e;

    /* renamed from: f */
    public final /* synthetic */ ep1.b3 f264013f;

    public m2(n2 n2Var, ep1.a3 a3Var, ep1.b3 b3Var) {
        this.f264011d = n2Var;
        this.f264012e = a3Var;
        this.f264013f = b3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ep1.b3 b3Var;
        RelativeLayout relativeLayout;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeGiftEntranceUIC$setGiftEntranceBtnStyle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Activity context = this.f264011d.getContext();
        ep1.a3 a3Var = this.f264012e;
        com.tencent.mm.plugin.wallet_core.utils.y1.c(context, a3Var.H.f409906g, null);
        if (a3Var.G && (relativeLayout = (b3Var = this.f264013f).f222711y) != null) {
            relativeLayout.postDelayed(new l2(b3Var), 1000L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/collect/ui/WalletCollectQrCodeGiftEntranceUIC$setGiftEntranceBtnStyle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
