package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f154554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f154555e;

    public j1(i1 i1Var, q84 q84Var) {
        this.f154555e = i1Var;
        this.f154554d = q84Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$10");
        i1.c(this.f154555e, 1, this.f154554d, false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$10");
    }
}
