package xk3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes6.dex */
public class h0 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ TextView f424478d;

    /* renamed from: e */
    public final /* synthetic */ TenpaySecureEditText f424479e;

    /* renamed from: f */
    public final /* synthetic */ k0 f424480f;

    public h0(k0 k0Var, TextView textView, TenpaySecureEditText tenpaySecureEditText) {
        this.f424480f = k0Var;
        this.f424478d = textView;
        this.f424479e = tenpaySecureEditText;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WalletFormView walletFormView = (WalletFormView) ((View) obj);
        StringBuilder sb6 = new StringBuilder();
        TextView textView = this.f424478d;
        if (textView != null) {
            sb6.append(((Object) textView.getText()) + ",");
        }
        TenpaySecureEditText tenpaySecureEditText = this.f424479e;
        if (tenpaySecureEditText != null) {
            sb6.append(((Object) tenpaySecureEditText.getText()) + ",");
        }
        k0 k0Var = this.f424480f;
        sb6.append(k0Var.getString(R.string.aeh));
        if (!walletFormView.isClickable()) {
            sb6.append(k0Var.getString(R.string.l1k));
        }
        return sb6.toString();
    }
}
