package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f154952d;

    public v1(i1 i1Var) {
        this.f154952d = i1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$6");
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        i1 i1Var = this.f154952d;
        boolean z16 = i1Var.f154490h;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LazyerImageLoader2", "[%s]already start,ignore start event2", "[image-flow]");
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$6");
            return;
        }
        if (i1.d(i1Var).size() > 0) {
            a2 a2Var = (a2) i1.d(i1Var).removeLast();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LazyerImageLoader2", "[%s][media:%s] LazyerImageLoader2 start key:%s size:%s", "[image-flow]", a2Var.g(), a2.e(a2Var), Integer.valueOf(i1.d(i1Var).size()));
            a2Var.d("");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$6");
    }
}
