package com.tencent.mm.plugin.wallet.balance.ui;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class i2 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectBankcardModeUI f167875d;

    public i2(WalletSelectBankcardModeUI walletSelectBankcardModeUI) {
        this.f167875d = walletSelectBankcardModeUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f167875d.f167828i.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (h2) this.f167875d.f167828i.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        WalletSelectBankcardModeUI walletSelectBankcardModeUI = this.f167875d;
        View viewInflate = View.inflate(walletSelectBankcardModeUI, R.layout.d89, null);
        h2 h2Var = (h2) walletSelectBankcardModeUI.f167828i.get(i16);
        TextView textView = (TextView) viewInflate.findViewById(R.id.aev);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.aeu);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.mki);
        textView.setText(h2Var.f167870a);
        if (TextUtils.isEmpty(h2Var.f167871b)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(h2Var.f167871b);
        }
        if (walletSelectBankcardModeUI.f167829m == i16) {
            imageView.setImageResource(R.raw.radio_on);
        } else {
            imageView.setImageResource(R.raw.radio_off);
        }
        return viewInflate;
    }
}
