package com.tencent.mm.plugin.collect.reward.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q0 extends BaseAdapter {

    /* renamed from: d */
    public final /* synthetic */ QrRewardSetMoneyUI f90911d;

    public q0(QrRewardSetMoneyUI qrRewardSetMoneyUI, l0 l0Var) {
        this.f90911d = qrRewardSetMoneyUI;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f90911d.f90863r).size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        return ((ArrayList) this.f90911d.f90863r).get(i16);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        return view == null ? (View) this.f90911d.f90861p.get(i16) : view;
    }
}
