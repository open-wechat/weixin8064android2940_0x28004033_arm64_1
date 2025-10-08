package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public class vm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hn f138929d;

    public vm(hn hnVar) {
        this.f138929d = hnVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        hn hnVar = this.f138929d;
        float width = hnVar.f138370f.getWidth() * 1.0993f;
        int iRound = Math.round(width);
        int iRound2 = Math.round(width * 1.72f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) hnVar.f138372h.getLayoutParams();
        layoutParams.width = iRound;
        layoutParams.height = iRound2;
        hnVar.f138372h.setLayoutParams(layoutParams);
    }
}
