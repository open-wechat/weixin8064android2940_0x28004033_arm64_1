package com.tencent.mm.plugin.wallet_core.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletVerifyCodeUI f170558d;

    public q9(WalletVerifyCodeUI walletVerifyCodeUI) {
        this.f170558d = walletVerifyCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WalletVerifyCodeUI walletVerifyCodeUI = this.f170558d;
        if (walletVerifyCodeUI.f170085o == null) {
            walletVerifyCodeUI.f170085o = "";
        }
        String str = String.format(nt0.w1.J() ? walletVerifyCodeUI.getString(R.string.l0r) : walletVerifyCodeUI.getString(R.string.l0q), walletVerifyCodeUI.f170085o);
        LayoutInflater layoutInflater = (LayoutInflater) walletVerifyCodeUI.getContext().getSystemService("layout_inflater");
        TextView textView = (TextView) layoutInflater.inflate(R.layout.bk3, (ViewGroup) null);
        int dimensionPixelSize = layoutInflater.getContext().getResources().getDimensionPixelSize(R.dimen.hf);
        textView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        textView.setText(str);
        tw4.e1.v(walletVerifyCodeUI.getContext(), walletVerifyCodeUI.getString(R.string.l0s), walletVerifyCodeUI.getString(R.string.kmf), textView, new j9(walletVerifyCodeUI));
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletVerifyCodeUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
