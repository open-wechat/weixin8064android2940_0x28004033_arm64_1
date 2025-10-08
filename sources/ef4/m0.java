package ef4;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import com.tenpay.android.wechat.PayuSecureEncrypt;

/* loaded from: classes10.dex */
public final class m0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ p0 f221034d;

    public m0(p0 p0Var) {
        this.f221034d = p0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        String string = s16.toString();
        p0 p0Var = this.f221034d;
        p0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("WeCoinCustomAmountInputDialog", "update tips: %s", string);
        long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(string + "", "100");
        long jL02 = com.tencent.mm.wallet_core.ui.r1.l0(string + "", PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT);
        WalletTextView walletTextView = p0Var.f221054e;
        if (walletTextView == null) {
            kotlin.jvm.internal.o.o("coinAmount");
            throw null;
        }
        walletTextView.setText(String.valueOf(jL02));
        if (jL0 == 0) {
            Button button = p0Var.f221053d;
            if (button == null) {
                kotlin.jvm.internal.o.o("confirmButton");
                throw null;
            }
            button.setEnabled(false);
            TextView textView = p0Var.f221056g;
            if (textView != null) {
                textView.setVisibility(4);
                return;
            } else {
                kotlin.jvm.internal.o.o("inputTips");
                throw null;
            }
        }
        r0 r0Var = p0Var.f221051b;
        if (jL0 <= r0Var.f221072a) {
            Button button2 = p0Var.f221053d;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("confirmButton");
                throw null;
            }
            button2.setEnabled(true);
            TextView textView2 = p0Var.f221056g;
            if (textView2 != null) {
                textView2.setVisibility(4);
                return;
            } else {
                kotlin.jvm.internal.o.o("inputTips");
                throw null;
            }
        }
        Button button3 = p0Var.f221053d;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("confirmButton");
            throw null;
        }
        button3.setEnabled(false);
        TextView textView3 = p0Var.f221056g;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("inputTips");
            throw null;
        }
        textView3.setVisibility(0);
        long j16 = r0Var.f221072a / 100;
        TextView textView4 = p0Var.f221056g;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("inputTips");
            throw null;
        }
        textView4.setText(p0Var.f221050a.getString(R.string.l9c, String.valueOf(j16)));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
