package com.tencent.mm.plugin.fts.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class w2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final String[] f129871d;

    /* renamed from: e */
    public final /* synthetic */ FTSServiceNotifyUI f129872e;

    public w2(FTSServiceNotifyUI fTSServiceNotifyUI) {
        this.f129872e = fTSServiceNotifyUI;
        this.f129871d = new String[]{fTSServiceNotifyUI.getResources().getString(R.string.idx), fTSServiceNotifyUI.getResources().getString(R.string.icd)};
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f129871d.length;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        x2 x2Var = (x2) h3Var;
        x2Var.f129999d.setTag(Integer.valueOf(i16));
        x2Var.f129999d.setText(this.f129871d[i16]);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        FTSServiceNotifyUI fTSServiceNotifyUI = this.f129872e;
        return new x2(fTSServiceNotifyUI, LayoutInflater.from(fTSServiceNotifyUI.getContext()).inflate(R.layout.bc9, (ViewGroup) null));
    }
}
