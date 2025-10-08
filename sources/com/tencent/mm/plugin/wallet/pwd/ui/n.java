package com.tencent.mm.plugin.wallet.pwd.ui;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class n extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ WalletDelayTransferSettingUI f169022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(WalletDelayTransferSettingUI walletDelayTransferSettingUI) {
        super(false);
        this.f169022d = walletDelayTransferSettingUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = WalletDelayTransferSettingUI.f168824v;
        WalletDelayTransferSettingUI walletDelayTransferSettingUI = this.f169022d;
        String string = walletDelayTransferSettingUI.M6(16) ? walletDelayTransferSettingUI.getString(R.string.kku) : walletDelayTransferSettingUI.M6(32) ? walletDelayTransferSettingUI.getString(R.string.kks) : walletDelayTransferSettingUI.getString(R.string.kkz);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(walletDelayTransferSettingUI.getContext(), 1, 2);
        View viewInflate = View.inflate(walletDelayTransferSettingUI.getContext(), R.layout.bj2, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.odb);
        textView.setText(string);
        oj.o0(textView.getPaint(), 0.8f);
        o3Var.r(viewInflate);
        String string2 = walletDelayTransferSettingUI.f168833p;
        if (TextUtils.isEmpty(string2)) {
            string2 = walletDelayTransferSettingUI.getString(R.string.kky);
        }
        LinearLayout linearLayout = new LinearLayout(walletDelayTransferSettingUI.getContext());
        linearLayout.setOrientation(1);
        TextView textView2 = new TextView(walletDelayTransferSettingUI.getContext());
        linearLayout.addView(textView2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(textView2.getLayoutParams());
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.topMargin = is4.a.f(walletDelayTransferSettingUI.getContext(), R.dimen.bl);
        layoutParams.bottomMargin = is4.a.f(walletDelayTransferSettingUI.getContext(), R.dimen.cn);
        textView2.setTextColor(walletDelayTransferSettingUI.getResources().getColor(R.color.fa));
        textView2.setTextSize(1, 15.0f);
        textView2.setText(string2);
        textView2.setLayoutParams(layoutParams);
        o3Var.j(linearLayout);
        o3Var.m(walletDelayTransferSettingUI.getResources().getString(R.string.sg), walletDelayTransferSettingUI.getResources().getString(R.string.x1));
        o3Var.o(0);
        o oVar = new o(walletDelayTransferSettingUI, o3Var);
        p pVar = new p(walletDelayTransferSettingUI, o3Var);
        o3Var.D = oVar;
        o3Var.E = pVar;
        o3Var.A();
    }
}
