package com.tencent.mm.plugin.fts.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class r1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final String[] f129842d;

    /* renamed from: e */
    public final /* synthetic */ FTSChattingConvUI f129843e;

    public r1(FTSChattingConvUI fTSChattingConvUI) {
        this.f129843e = fTSChattingConvUI;
        if (com.tencent.mm.storage.d3.E4(fTSChattingConvUI.f129639p)) {
            this.f129842d = new String[]{fTSChattingConvUI.getResources().getString(R.string.ich), fTSChattingConvUI.getResources().getString(R.string.icd), fTSChattingConvUI.getResources().getString(R.string.icg), fTSChattingConvUI.getResources().getString(R.string.ice), fTSChattingConvUI.getResources().getString(R.string.ick), fTSChattingConvUI.getResources().getString(R.string.ici), fTSChattingConvUI.getResources().getString(R.string.icj), fTSChattingConvUI.getResources().getString(R.string.icc)};
        } else {
            this.f129842d = new String[]{fTSChattingConvUI.getResources().getString(R.string.icd), fTSChattingConvUI.getResources().getString(R.string.icg), fTSChattingConvUI.getResources().getString(R.string.ice), fTSChattingConvUI.getResources().getString(R.string.ick), fTSChattingConvUI.getResources().getString(R.string.ici), fTSChattingConvUI.getResources().getString(R.string.icj), fTSChattingConvUI.getResources().getString(R.string.icc)};
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f129842d.length;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        s1 s1Var = (s1) h3Var;
        s1Var.f129847d.setTag(Integer.valueOf(i16));
        s1Var.f129847d.setText(this.f129842d[i16]);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        FTSChattingConvUI fTSChattingConvUI = this.f129843e;
        return new s1(fTSChattingConvUI, LayoutInflater.from(fTSChattingConvUI.getContext()).inflate(R.layout.bc9, (ViewGroup) null));
    }
}
