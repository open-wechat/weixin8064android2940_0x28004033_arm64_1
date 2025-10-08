package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f155025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.w6 f155026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f155027f;

    public y1(i1 i1Var, q84 q84Var, com.tencent.mm.storage.w6 w6Var, String str) {
        this.f155025d = q84Var;
        this.f155026e = w6Var;
        this.f155027f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$9");
        l4.Zb().e(this.f155025d, 4, null, this.f155026e, this.f155027f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$9");
    }
}
