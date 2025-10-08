package xf4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletAwardShakeAnimView;
import com.tencent.mm.sdk.platformtools.z5;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletAwardShakeAnimView f423188d;

    public v(WalletAwardShakeAnimView walletAwardShakeAnimView) {
        this.f423188d = walletAwardShakeAnimView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletAwardShakeAnimView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletAwardShakeAnimView walletAwardShakeAnimView = this.f423188d;
        if (!walletAwardShakeAnimView.f170673i) {
            walletAwardShakeAnimView.f170673i = true;
            z5.b(walletAwardShakeAnimView.getContext(), R.string.j3j);
            walletAwardShakeAnimView.b();
            x xVar = walletAwardShakeAnimView.f170679r;
            if (xVar != null) {
                ((z1) xVar).a(false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletAwardShakeAnimView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
