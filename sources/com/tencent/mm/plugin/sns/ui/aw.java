package com.tencent.mm.plugin.sns.ui;

import android.widget.ListView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class aw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bw f158038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ListView f158039e;

    public aw(bw bwVar, ListView listView) {
        this.f158038d = bwVar;
        this.f158039e = listView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager$startAutoPlayWithDelay$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsWsFoldAutoPlayManager", "startAutoPlayWithDelay", null);
        this.f158038d.a(this.f158039e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsWsFoldAutoPlayManager$startAutoPlayWithDelay$1");
    }
}
