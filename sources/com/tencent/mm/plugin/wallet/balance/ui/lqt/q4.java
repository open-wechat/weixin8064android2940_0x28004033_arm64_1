package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.lw4;

/* loaded from: classes8.dex */
public class q4 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanDetailUI f168320d;

    public q4(WalletLqtPlanDetailUI walletLqtPlanDetailUI, h4 h4Var) {
        this.f168320d = walletLqtPlanDetailUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f168320d.f167983h).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return (lw4) ((ArrayList) this.f168320d.f167983h).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        String strConcat;
        WalletLqtPlanDetailUI walletLqtPlanDetailUI = this.f168320d;
        if (view == null) {
            view = LayoutInflater.from(walletLqtPlanDetailUI.getContext()).inflate(R.layout.btm, viewGroup, false);
            view.setTag(new r4(walletLqtPlanDetailUI, view));
        }
        lw4 lw4Var = (lw4) ((ArrayList) walletLqtPlanDetailUI.f167983h).get(i16);
        r4 r4Var = (r4) view.getTag();
        r4Var.getClass();
        r4Var.f168336b.setText(lw4Var.f404478d);
        int i17 = lw4Var.f404480f;
        WalletLqtPlanDetailUI walletLqtPlanDetailUI2 = r4Var.f168338d;
        TextView textView = r4Var.f168337c;
        if (i17 == 2) {
            Object[] objArr = new Object[1];
            StringBuilder sb6 = new StringBuilder("");
            String str = "" + lw4Var.f404479e;
            int i18 = WalletLqtPlanDetailUI.E;
            walletLqtPlanDetailUI2.getClass();
            if (str.length() == 1) {
                strConcat = "0.0".concat(str);
            } else if (str.length() == 2) {
                strConcat = "0.".concat(str);
            } else {
                strConcat = str.substring(0, str.length() - 2) + "." + str.substring(str.length() - 2);
            }
            sb6.append(strConcat);
            objArr[0] = sb6.toString();
            textView.setText(walletLqtPlanDetailUI2.getString(R.string.kqp, objArr));
            textView.setTextColor(walletLqtPlanDetailUI2.getResources().getColor(R.color.a0c));
        } else {
            textView.setText(lw4Var.f404481g);
            textView.setTextColor(walletLqtPlanDetailUI2.getResources().getColor(R.color.a_i));
        }
        return view;
    }
}
