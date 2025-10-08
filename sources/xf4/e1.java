package xf4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPhoneInputView f423046d;

    public e1(WalletPhoneInputView walletPhoneInputView) {
        this.f423046d = walletPhoneInputView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletPhoneInputView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletPhoneInputView walletPhoneInputView = this.f423046d;
        String string = walletPhoneInputView.f170692p;
        String string2 = walletPhoneInputView.getContext().getString(R.string.kix);
        if (x8.K0(string)) {
            string = walletPhoneInputView.getContext().getString(R.string.kiy);
        }
        tw4.e1.x(walletPhoneInputView.getContext(), string, string2, walletPhoneInputView.getContext().getString(R.string.kmf), new g1(walletPhoneInputView));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletPhoneInputView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
