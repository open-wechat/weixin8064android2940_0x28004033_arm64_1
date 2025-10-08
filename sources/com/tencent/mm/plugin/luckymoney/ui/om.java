package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public class om implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hn f138649d;

    public om(hn hnVar) {
        this.f138649d = hnVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        hn hnVar = this.f138649d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) hnVar.f138378q.getLayoutParams();
        layoutParams.width = hnVar.f138370f.getWidth();
        layoutParams.height = hnVar.f138370f.getHeight();
        hnVar.f138378q.setLayoutParams(layoutParams);
    }
}
