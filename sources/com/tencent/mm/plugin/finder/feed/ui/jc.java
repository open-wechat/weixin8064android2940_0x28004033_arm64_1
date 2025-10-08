package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class jc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveRemindConsumeWecoinUI f104449d;

    public jc(FinderLiveRemindConsumeWecoinUI finderLiveRemindConsumeWecoinUI) {
        this.f104449d = finderLiveRemindConsumeWecoinUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f104449d.onBackPressed();
    }
}
