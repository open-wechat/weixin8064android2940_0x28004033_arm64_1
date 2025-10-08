package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes13.dex */
public class v6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankListHeaderView f94162d;

    public v6(ExdeviceRankListHeaderView exdeviceRankListHeaderView) {
        this.f94162d = exdeviceRankListHeaderView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceRankListHeaderView exdeviceRankListHeaderView = this.f94162d;
        exdeviceRankListHeaderView.f93809e.startAnimation(exdeviceRankListHeaderView.f93812h);
    }
}
