package com.tencent.mm.plugin.wallet_core.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.List;

/* loaded from: classes10.dex */
public class t8 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletSelectBankcardUI f170595d;

    public t8(WalletSelectBankcardUI walletSelectBankcardUI, o8 o8Var) {
        this.f170595d = walletSelectBankcardUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        WalletSelectBankcardUI walletSelectBankcardUI = this.f170595d;
        if (walletSelectBankcardUI.f170061m) {
            List list = walletSelectBankcardUI.f170063o;
            if (list == null) {
                return 1;
            }
            return 1 + list.size();
        }
        List list2 = walletSelectBankcardUI.f170063o;
        if (list2 == null) {
            return 0;
        }
        return list2.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        WalletSelectBankcardUI walletSelectBankcardUI = this.f170595d;
        List list = walletSelectBankcardUI.f170063o;
        if (list == null || list.size() <= i16) {
            return null;
        }
        return walletSelectBankcardUI.f170063o.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        s8 s8Var;
        Bankcard bankcard = (Bankcard) getItem(i16);
        if (view == null) {
            view = LayoutInflater.from(this.f170595d).inflate(R.layout.d8_, viewGroup, false);
            s8Var = new s8(this);
            s8Var.f170584a = (TextView) view.findViewById(R.id.ae_);
            view.setTag(s8Var);
        } else {
            s8Var = (s8) view.getTag();
        }
        if (bankcard != null) {
            s8Var.f170584a.setText(bankcard.field_desc);
        } else {
            s8Var.f170584a.setText(R.string.kz6);
        }
        return view;
    }
}
