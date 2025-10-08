package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class bn implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hn f138119d;

    public bn(hn hnVar) {
        this.f138119d = hnVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        hn hnVar = this.f138119d;
        g4Var.d(0, hnVar.M.getResources().getColor(R.color.f35373ac), hnVar.M.getString(R.string.gmr));
    }
}
