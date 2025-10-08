package com.tencent.mm.plugin.collect.reward.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class k0 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ QrRewardSelectMoneyUI f90896d;

    public k0(QrRewardSelectMoneyUI qrRewardSelectMoneyUI, e0 e0Var) {
        this.f90896d = qrRewardSelectMoneyUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f90896d.f90833e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return this.f90896d.f90833e.get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        QrRewardSelectMoneyUI qrRewardSelectMoneyUI = this.f90896d;
        if (view == null) {
            view = LayoutInflater.from(qrRewardSelectMoneyUI.getContext()).inflate(R.layout.cbn, viewGroup, false);
        }
        int iIntValue = ((Integer) getItem(i16)).intValue();
        TextView textView = (TextView) view.findViewById(R.id.lgf);
        int i17 = iIntValue / 100;
        double d16 = iIntValue / 100.0d;
        if (d16 > i17) {
            textView.setText(String.format("%.2f", Double.valueOf(d16)) + qrRewardSelectMoneyUI.getString(R.string.hpk));
        } else {
            textView.setText(String.format("%d", Integer.valueOf(i17)) + qrRewardSelectMoneyUI.getString(R.string.hpk));
        }
        return view;
    }
}
