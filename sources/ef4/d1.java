package ef4;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class d1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f220950d;

    public d1(WeCoinEncashView weCoinEncashView) {
        this.f220950d = weCoinEncashView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        String string = s16.toString();
        boolean zX = wk5.i0.x(string, ".", false, 2, null);
        WeCoinEncashView weCoinEncashView = this.f220950d;
        if (zX) {
            s16.insert(0, "0");
        } else {
            WalletFormView walletFormView = weCoinEncashView.f169135g;
            if (walletFormView == null) {
                kotlin.jvm.internal.o.o("mInputMoneyText");
                throw null;
            }
            if (WalletFormView.f(string, walletFormView.getContentEt())) {
                return;
            }
        }
        String string2 = s16.toString();
        int I = wk5.n0.I(string2, ".", 0, false, 6, null);
        int length = string2.length();
        if (I >= 0 && length - I > 3) {
            WalletFormView walletFormView2 = weCoinEncashView.f169135g;
            if (walletFormView2 == null) {
                kotlin.jvm.internal.o.o("mInputMoneyText");
                throw null;
            }
            WalletFormView.g(walletFormView2.getContentEt(), string2, I + 3, length);
        } else if (I > 12) {
            WalletFormView walletFormView3 = weCoinEncashView.f169135g;
            if (walletFormView3 == null) {
                kotlin.jvm.internal.o.o("mInputMoneyText");
                throw null;
            }
            WalletFormView.g(walletFormView3.getContentEt(), string2, 12, I);
        } else if (I == -1 && length > 12) {
            WalletFormView walletFormView4 = weCoinEncashView.f169135g;
            if (walletFormView4 == null) {
                kotlin.jvm.internal.o.o("mInputMoneyText");
                throw null;
            }
            WalletFormView.g(walletFormView4.getContentEt(), string2, 12, length);
        }
        String string3 = s16.toString();
        WeakReference weakReference = WeCoinEncashView.f169132w;
        weCoinEncashView.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinEncashView", "update tips: %s", string3);
        long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(string3 + "", "100");
        int i16 = weCoinEncashView.f169141p;
        if (jL0 <= 0) {
            TextView textView = weCoinEncashView.f169136h;
            if (textView == null) {
                kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                throw null;
            }
            textView.setText(weCoinEncashView.f169139n);
            TextView textView2 = weCoinEncashView.f169136h;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                throw null;
            }
            textView2.setTextColor(i16);
            weCoinEncashView.f169140o = false;
            weCoinEncashView.M6(false);
            return;
        }
        long longExtra = weCoinEncashView.getIntent().getLongExtra("wecoin_income_balance", 0L);
        if (jL0 >= 200000000) {
            TextView textView3 = weCoinEncashView.f169136h;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                throw null;
            }
            textView3.setText(weCoinEncashView.getString(R.string.l9l));
            TextView textView4 = weCoinEncashView.f169136h;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                throw null;
            }
            textView4.setTextColor(weCoinEncashView.getResources().getColor(R.color.Red_100));
            weCoinEncashView.f169140o = false;
            weCoinEncashView.M6(false);
            return;
        }
        if (jL0 > longExtra) {
            TextView textView5 = weCoinEncashView.f169136h;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                throw null;
            }
            textView5.setText(weCoinEncashView.getString(R.string.l9k));
            TextView textView6 = weCoinEncashView.f169136h;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                throw null;
            }
            textView6.setTextColor(weCoinEncashView.getResources().getColor(R.color.Red_100));
            weCoinEncashView.f169140o = false;
            weCoinEncashView.M6(false);
            return;
        }
        if (jL0 == 1) {
            df4.n nVar = weCoinEncashView.f169138m;
            if (nVar == null) {
                kotlin.jvm.internal.o.o("mViewModel");
                throw null;
            }
            if (nVar.f211012f == 2) {
                TextView textView7 = weCoinEncashView.f169136h;
                if (textView7 == null) {
                    kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                    throw null;
                }
                textView7.setText(weCoinEncashView.getString(R.string.lpt));
                TextView textView8 = weCoinEncashView.f169136h;
                if (textView8 == null) {
                    kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
                    throw null;
                }
                textView8.setTextColor(weCoinEncashView.getResources().getColor(R.color.Red_100));
                weCoinEncashView.f169140o = false;
                weCoinEncashView.M6(false);
                return;
            }
        }
        TextView textView9 = weCoinEncashView.f169136h;
        if (textView9 == null) {
            kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
            throw null;
        }
        textView9.setText(weCoinEncashView.f169139n);
        TextView textView10 = weCoinEncashView.f169136h;
        if (textView10 == null) {
            kotlin.jvm.internal.o.o("mTotalBalanceWithdrawTip");
            throw null;
        }
        textView10.setTextColor(i16);
        weCoinEncashView.f169140o = true;
        weCoinEncashView.M6(true);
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
