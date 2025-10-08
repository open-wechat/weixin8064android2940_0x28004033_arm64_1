package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f154582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f154583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.memory.r f154584f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i1 f154585g;

    public k1(i1 i1Var, int i16, String str, com.tencent.mm.memory.r rVar) {
        this.f154585g = i1Var;
        this.f154582d = i16;
        this.f154583e = str;
        this.f154584f = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$11");
        this.f154585g.M(this.f154582d + "-" + this.f154583e, this.f154584f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$11");
    }
}
