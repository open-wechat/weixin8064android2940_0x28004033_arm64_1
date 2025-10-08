package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PInt;
import wq4.q84;

/* loaded from: classes4.dex */
public class jl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f159593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f159594e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f159595f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f159596g;

    public jl(SnsOnlineVideoActivity snsOnlineVideoActivity, String str, int i16, int i17) {
        this.f159596g = snsOnlineVideoActivity;
        this.f159593d = str;
        this.f159594e = i16;
        this.f159595f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$12");
        PInt pInt = new PInt();
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f159596g;
        aw0.b3.j(com.tencent.mm.plugin.sns.model.d7.i(SnsOnlineVideoActivity.O6(snsOnlineVideoActivity), (q84) SnsOnlineVideoActivity.M6(snsOnlineVideoActivity).getTimeLine().ContentObj.f408750h.get(0)), pInt, new PInt());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15534, this.f159593d, SnsOnlineVideoActivity.M6(snsOnlineVideoActivity).getTimeLine().Id, Integer.valueOf(this.f159594e), Integer.valueOf(pInt.value * 1000), Integer.valueOf(this.f159595f * 1000));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$12");
    }
}
