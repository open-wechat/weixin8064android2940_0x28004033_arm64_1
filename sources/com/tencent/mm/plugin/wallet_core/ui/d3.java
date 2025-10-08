package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class d3 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletCardImportUI f170202d;

    public d3(WalletCardImportUI walletCardImportUI) {
        this.f170202d = walletCardImportUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        WalletCardImportUI walletCardImportUI = this.f170202d;
        if (walletCardImportUI.A.a() != null) {
            return walletCardImportUI.A.a().size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (Integer) this.f170202d.A.a().get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        CheckedTextView checkedTextView = (CheckedTextView) View.inflate(this.f170202d, R.layout.f45608d70, null);
        rf4.b1 b1Var = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d;
        WalletCardImportUI walletCardImportUI = this.f170202d;
        checkedTextView.setText(b1Var.b(walletCardImportUI, ((Integer) walletCardImportUI.A.a().get(i16)).intValue()));
        WalletCardImportUI walletCardImportUI2 = this.f170202d;
        if (walletCardImportUI2.K == ((Integer) walletCardImportUI2.A.a().get(i16)).intValue()) {
            checkedTextView.setChecked(true);
        } else {
            checkedTextView.setChecked(false);
        }
        checkedTextView.setBackgroundResource(R.drawable.f38111q2);
        return checkedTextView;
    }
}
