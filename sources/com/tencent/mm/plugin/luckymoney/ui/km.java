package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public class km implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hn f138494d;

    public km(hn hnVar) {
        this.f138494d = hnVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        hn hnVar = this.f138494d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) hnVar.f138373i.getLayoutParams();
        layoutParams.width = hnVar.f138387z.getWidth();
        hnVar.f138373i.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) hnVar.f138374m.getLayoutParams();
        layoutParams2.width = hnVar.f138372h.getWidth();
        layoutParams2.height = hnVar.f138372h.getHeight();
        hnVar.f138374m.setLayoutParams(layoutParams2);
    }
}
