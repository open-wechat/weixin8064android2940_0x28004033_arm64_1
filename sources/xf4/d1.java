package xf4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPhoneInputView f423035d;

    public d1(WalletPhoneInputView walletPhoneInputView) {
        this.f423035d = walletPhoneInputView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/WalletPhoneInputView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        WalletPhoneInputView walletPhoneInputView = this.f423035d;
        intent.setClassName(walletPhoneInputView.getContext(), "com.tencent.mm.ui.tools.CountryCodeUI");
        ((MMActivity) walletPhoneInputView.getContext()).startActivityForResult(intent, ShareElfFile.SectionHeader.SHN_ABS);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/WalletPhoneInputView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
